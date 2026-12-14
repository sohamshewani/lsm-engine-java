package com.alibaba.lsmengine.log;

import java.util.List;
import com.alibaba.lsmengine.core.KeyValueStore;
import com.alibaba.lsmengine.merge.MergeModule;
import com.alibaba.lsmengine.utils.ThreadSafetyUtils;

public class LogManager {
    private final KeyValueStore keyValueStore;
    private final MergeModule mergeModule;
    private final ThreadSafetyUtils threadSafetyUtils;

    public LogManager(KeyValueStore keyValueStore, MergeModule mergeModule, ThreadSafetyUtils threadSafetyUtils) {
        this.keyValueStore = keyValueStore;
        this.mergeModule = mergeModule;
        this.threadSafetyUtils = threadSafetyUtils;
    }

    public void log(String key, String value) {
        try {
            keyValueStore.put(key, value);
            threadSafetyUtils.synchronize(log -> {
                mergeModule.merge(key, value);
            });
        } catch (Exception e) {
            throw new RuntimeException("LogManager failed", e);
        }
    }
}