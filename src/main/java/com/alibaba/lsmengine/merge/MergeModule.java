package com.alibaba.lsmengine.merge;

import java.io.IOException;
import java.util.List;
import com.alibaba.lsmengine.core.KeyValueStore;
import com.alibaba.lsmengine.log.LogManager;
import com.alibaba.lsmengine.utils.ThreadSafetyUtils;

public class MergeModule {
    private final KeyValueStore keyValueStore;
    private final LogManager logManager;
    private final ThreadSafetyUtils threadSafetyUtils;

    public MergeModule(KeyValueStore keyValueStore, LogManager logManager, ThreadSafetyUtils threadSafetyUtils) {
        this.keyValueStore = keyValueStore;
        this.logManager = logManager;
        this.threadSafetyUtils = threadSafetyUtils;
    }

    public void merge(String key, String value) {
        try {
            threadSafetyUtils.synchronize(m -> {
                keyValueStore.put(key, value);
            });
        } catch (Exception e) {
            throw new RuntimeException("MergeModule failed", e);
        }
    }
}