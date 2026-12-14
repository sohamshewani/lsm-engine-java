package com.alibaba.lsmengine.bloom;

import com.alibaba.lsmengine.utils.ThreadSafetyUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BloomFilterManagerTest {
    private BloomFilterManager bloomFilterManager;

    @BeforeEach
    public void setUp() {
        bloomFilterManager = new BloomFilterManager(new ThreadSafetyUtils());
    }

    @Test
    public void testCheck() {
        bloomFilterManager.check("testKey");
        assertTrue(bloomFilterManager.check("testKey"));
    }
}