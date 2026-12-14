package com.alibaba.lsmengine.log;

import com.alibaba.lsmengine.core.KeyValueStore;
import com.alibaba.lsmengine.core.ThreadSafetyUtils;
import com.alibaba.lsmengine.merge.MergeModule;
import com.alibaba.lsmengine.utils.ErrorHandlingUtils;
import com.alibaba.lsmengine.utils.ThreadSafetyUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LogManagerTest {
    private LogManager logManager;
    private KeyValueStore keyValueStore;
    private MergeModule mergeModule;

    @BeforeEach
    public void setUp() {
        keyValueStore = new KeyValueStore(new ErrorHandlingUtils());
        mergeModule = new MergeModule(keyValueStore, new LogManager(keyValueStore, mergeModule, new ThreadSafetyUtils()), new ThreadSafetyUtils());
        logManager = new LogManager(keyValueStore, mergeModule, new ThreadSafetyUtils());
    }

    @Test
    public void testLog() {
        logManager.log("testKey", "testValue");
        assertEquals("testValue", keyValueStore.get("testKey"));
    }
}