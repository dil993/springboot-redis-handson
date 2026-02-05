package com.redis.tests;

import org.junit.jupiter.api.Test;
import org.redisson.api.RKeys;

public class DeleteAllKeys extends  BaseTest {

    @Test
    public void deleteAllKeys() {
        this.redissonClient.getKeys().flushdb();
    }

    @Test
    public void deleteAllKeysWithPattern() {
        RKeys allKeys = this.redissonClient.getKeys();
        for( String key : allKeys.getKeysByPattern("show:*:seats")){
               allKeys.delete(key);
           }
    }
}
