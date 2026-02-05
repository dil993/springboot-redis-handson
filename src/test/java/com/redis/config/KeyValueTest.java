package com.redis.config;

import org.junit.jupiter.api.Test;
import org.redisson.api.RBucket;
import org.redisson.client.codec.StringCodec;

public class KeyValueTest extends BaseTest {

    @Test
    public  void keyValueTest() {
    RBucket<String> bucket =   this.redissonClient.getBucket("student:1:name", StringCodec.INSTANCE);
    bucket.set("dileep");
    String name = bucket.get();
    System.out.println(name);
    }
}
