package com.alibaba.lsmengine.core;

import java.util.concurrent.ConcurrentHashMap;
import com.alibaba.lsmengine.utils.ErrorHandlingUtils;

public class KeyValueStore {
    private ConcurrentHashMap<String, String> memoryStore;
    private final ErrorHandlingUtils errorHandlingUtils;

    public KeyValueStore(ErrorHandlingUtils errorHandlingUtils) {
        this.memoryStore = new ConcurrentHashMap<>();
        this.errorHandlingUtils = errorHandlingUtils;
    }

    public String get(String key) {
        return memoryStore.get(key);
    }

    public void put(String key, String value) {
        try {
            memoryStore.put(key, value);
        } catch (Exception e) {
            errorHandlingUtils.handleException(e);
        }
    }
}