package com.redis.tests;

import org.junit.jupiter.api.Test;
import org.redisson.api.RKeys;
import org.redisson.api.options.KeysScanParams;

public class AllKeysTest extends  BaseTest{

    @Test
    public void allKeysTest() {
        Iterable<String> keys = this.redissonClient.getKeys().getKeys();

        for(String key : keys) {
            System.out.println(key);
        }
    }

    @Test
    public void allKeysWithPatternAndCountTest(){
        RKeys keys = this.redissonClient.getKeys();
        System.out.println("keys count: " + keys.count());
       Iterable<String> showKeys= keys.getKeys(new KeysScanParams().pattern("show:*:seats").limit(10));

        for(String key : showKeys) {
            System.out.println(key);
        }
    }
}
