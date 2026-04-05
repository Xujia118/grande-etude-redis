-- KEYS[1]: The rate limit key (e.g., "rate_limit:global")
-- ARGV[1]: Capacity (2)
-- ARGV[2]: Leak rate (requests per second, e.g., 0.4 for 2 req/5s)
-- ARGV[3]: Current timestamp (milliseconds)

local limit = tonumber(ARGV[1])
local rate = tonumber(ARGV[2])
local now = tonumber(ARGV[3])

-- Get time from Redis: returns {seconds, microseconds}
local redis_time = redis.call('TIME')
local now = (tonumber(redis_time[1]) * 1000) + (math.floor(tonumber(redis_time[2]) / 1000))

-- Get current bucket state
local bucket = redis.call('HMGET', KEYS[1], 'level', 'last_ts')
local level = tonumber(bucket[1]) or 0
local last_ts = tonumber(bucket[2]) or now

-- 1. Calculate how much leaked since last time
local delta = math.max(0, (now - last_ts) * rate / 1000)
level = math.max(0, level - delta)

-- 2. Try to add 1 request (water) to the bucket
if level + 1 <= limit then
    level = level + 1
    redis.call('HMSET', KEYS[1], 'level', level, 'last_ts', now)
    redis.call('EXPIRE', KEYS[1], 10) -- cleanup if inactive
    return 1 -- Allowed
else
    return 0 -- Rate Limited
end