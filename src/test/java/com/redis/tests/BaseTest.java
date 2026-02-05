package com.redis.tests;

import com.redis.config.RedissonConfig;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.redisson.api.RedissonClient;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {

    private RedissonConfig redissonConfig = new RedissonConfig();

    public RedissonClient redissonClient;

    @BeforeAll
    public void setup() {
      redissonClient =  redissonConfig.getRedissonClient();
    }
}
