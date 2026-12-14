package com.alibaba.lsmengine.merge;

import com.alibaba.lsmengine.core.KeyValueStore;
import com.alibaba.lsmengine.core.ThreadSafetyUtils;
import com.alibaba.lsmengine.log.LogManager;
import com.alibaba.lsmengine.utils.ErrorHandlingUtils;
import com.alibaba.lsmengine.utils.ThreadSafetyUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MergeModuleTest {
    private MergeModule mergeModule;
    private KeyValueStore keyValueStore;
    private LogManager logManager;

    @BeforeEach
    public void setUp() {
        keyValueStore = new KeyValueStore(new ErrorHandlingUtils());
        logManager = new LogManager(keyValueStore, new MergeModule(keyValueStore, logManager, new ThreadSafetyUtils()), new ThreadSafetyUtils());
        mergeModule = new MergeModule(keyValueStore, logManager, new ThreadSafetyUtils());
    }

    @Test
    public void testMerge() {
        mergeModule.merge("testKey", "testValue");
        assertEquals("testValue", keyValueStore.get("testKey"));
    }
}