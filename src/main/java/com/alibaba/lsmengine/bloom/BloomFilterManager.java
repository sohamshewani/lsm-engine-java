package com.alibaba.lsmengine.bloom;

import java.util.Set;
import com.alibaba.lsmengine.utils.ThreadSafetyUtils;

public class BloomFilterManager {
    private final ThreadSafetyUtils threadSafetyUtils;

    public BloomFilterManager(ThreadSafetyUtils threadSafetyUtils) {
        this.threadSafetyUtils = threadSafetyUtils;
    }

    public boolean check(String key) {
        try {
            return threadSafetyUtils.synchronize(bf -> {
                return bf.contains(key);
            });
        } catch (Exception e) {
            throw new RuntimeException("BloomFilterManager failed", e);
        }
    }
}