package assign251_2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

public class StressTest {
    
    private static final int LARGE_NUMBER = 10000;
    
    @BeforeEach
    void setUp() {
        MemAppender.resetInstance();
    }
    
    @ParameterizedTest
    @ValueSource(ints = {1, 10, 100, 1000, 10000})
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testDifferentMaxSizes(int maxSize) {
        List<Object> list = new ArrayList<>();
        VelocityLayout layout = new VelocityLayout("[$p] $c: $m");
        
        MemAppender.resetInstance();
        MemAppender appender = MemAppender.getInstance(list, maxSize, layout);
        
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < LARGE_NUMBER; i++) {
            appender.append("Test message " + i);
        }
        
        long endTime = System.currentTimeMillis();
        
        int expectedSize = Math.min(maxSize, LARGE_NUMBER);
        assertEquals(expectedSize, appender.getCurrentLogs().size(), 
            "With maxSize=" + maxSize + ", expected " + expectedSize + " logs but got " + appender.getCurrentLogs().size());
        
        System.out.println("MaxSize " + maxSize + " Performance:");
        System.out.println("Time: " + (endTime - startTime) + "ms");
        System.out.println("Actual stored: " + appender.getCurrentLogs().size());
        System.out.println("Discarded: " + appender.getDiscardedLogCount());
        System.out.println("Expected discarded: " + (LARGE_NUMBER - expectedSize));
    }
    
    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testArrayListPerformance() {
        MemAppender.resetInstance(); 
        List<Object> arrayList = new ArrayList<>();
        VelocityLayout layout = new VelocityLayout("[$p] $c: $m");
        MemAppender appender = MemAppender.getInstance(arrayList, LARGE_NUMBER, layout);
        
        long startTime = System.currentTimeMillis();
        long startMemory = getUsedMemory();
        
        // 添加大量日志
        for (int i = 0; i < LARGE_NUMBER; i++) {
            appender.append("Test message " + i);
        }
        
        long endTime = System.currentTimeMillis();
        long endMemory = getUsedMemory();
        
        assertEquals(LARGE_NUMBER, appender.getCurrentLogs().size());
        
        System.out.println("ArrayList Performance:");
        System.out.println("Time: " + (endTime - startTime) + "ms");
        System.out.println("Memory: " + (endMemory - startMemory) + " bytes");
        System.out.println("Logs stored: " + appender.getCurrentLogs().size());
        System.out.println("Discarded: " + appender.getDiscardedLogCount());
    }
    
    @Test
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testLinkedListPerformance() {
        MemAppender.resetInstance(); 
        List<Object> linkedList = new LinkedList<>();
        VelocityLayout layout = new VelocityLayout("[$p] $c: $m");
        MemAppender appender = MemAppender.getInstance(linkedList, LARGE_NUMBER, layout);
        
        long startTime = System.currentTimeMillis();
        long startMemory = getUsedMemory();
       
        for (int i = 0; i < LARGE_NUMBER; i++) {
            appender.append("Test message " + i);
        }
        
        long endTime = System.currentTimeMillis();
        long endMemory = getUsedMemory();
        
        assertEquals(LARGE_NUMBER, appender.getCurrentLogs().size());
        
        System.out.println("LinkedList Performance:");
        System.out.println("Time: " + (endTime - startTime) + "ms");
        System.out.println("Memory: " + (endMemory - startMemory) + " bytes");
        System.out.println("Logs stored: " + appender.getCurrentLogs().size());
        System.out.println("Discarded: " + appender.getDiscardedLogCount());
    }
    
    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testVelocityLayoutPerformance() {
        VelocityLayout layout = new VelocityLayout("[$p] $c $d $t: $m$n");
        
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < LARGE_NUMBER; i++) {
            String result = layout.format("Performance test message " + i);
            assertNotNull(result);
            assertTrue(result.contains("Performance test message " + i));
        }
        
        long endTime = System.currentTimeMillis();
        
        System.out.println("VelocityLayout Performance:");
        System.out.println("Time: " + (endTime - startTime) + "ms");
        System.out.println("Operations: " + LARGE_NUMBER);
    }
    
    @Test
    void testLogDiscarding() {
        MemAppender.resetInstance();
        List<Object> list = new ArrayList<>();
        VelocityLayout layout = new VelocityLayout("$m");
        MemAppender appender = MemAppender.getInstance(list, 5, layout); 
        
        for (int i = 0; i < 10; i++) {
            appender.append("Message " + i);
        }
        
        assertEquals(5, appender.getCurrentLogs().size());
        assertEquals(5, appender.getDiscardedLogCount());
        assertEquals("Message 5", appender.getCurrentLogs().get(0)); 
    }
    
    private long getUsedMemory() {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc(); 
        return runtime.totalMemory() - runtime.freeMemory();
    }
}