package com.alibaba.lsmengine;

import com.alibaba.lsmengine.core.KeyValueStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class KeyValueStoreTest {
    private KeyValueStore keyValueStore;

    @BeforeEach
    public void setUp() {
        keyValueStore = new KeyValueStore(new ErrorHandlingUtils());
    }

    @Test
    public void testGetAndPut() {
        keyValueStore.put("testKey", "testValue");
        assertEquals("testValue", keyValueStore.get("testKey"));
    }
}