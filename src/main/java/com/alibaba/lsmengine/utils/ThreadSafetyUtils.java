package com.alibaba.lsmengine.utils;

public class ThreadSafetyUtils {
    public static <T> T synchronize(Runnable task) {
        synchronized (ThreadSafetyUtils.class) {
            task.run();
        }
        return null;
    }
}
