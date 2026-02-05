package com.redis.config;

import org.junit.jupiter.api.Test;
import org.redisson.api.RAtomicLong;

public class NumberTest extends BaseTest {

    @Test
    public void numberTest() {
        for(int i = 30; i < 40; i++) {
            RAtomicLong atomicLong = this.redissonClient.getAtomicLong("show:"+i+":seats");
            Long value = atomicLong.addAndGet(10 + i);

            System.out.println(" value: " + value);
        }
        //Long updatedValue =atomicLong.addAndGet(-5);
       // System.out.println(" updatedValue: " + updatedValue);
    }
}
