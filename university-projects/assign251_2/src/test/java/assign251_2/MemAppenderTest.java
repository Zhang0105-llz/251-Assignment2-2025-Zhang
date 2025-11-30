package assign251_2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class MemAppenderTest {
    
    private List<Object> eventList;
    private final int MAX_SIZE = 10;
    
    @BeforeEach
    void setUp() {
        eventList = new ArrayList<>();
    }
    
    @Test
    void testSingletonPattern() {
        MemAppender instance1 = MemAppender.getInstance(eventList, MAX_SIZE, null);
        MemAppender instance2 = MemAppender.getInstance(new ArrayList<>(), 5, null);
        assertSame(instance1, instance2, "MemAppender should be singleton");
    }
    
    @Test
    void testDependencyInjection() {
        List<Object> customList = new ArrayList<>();
        MemAppender appender = MemAppender.getInstance(customList, MAX_SIZE, null);
        
        
        // assertSame(customList, appender.getEventList(), "Should use injected list");
    }
    
    @Test
    void testMaxSizeConfiguration() {
        MemAppender appender = MemAppender.getInstance(eventList, MAX_SIZE, null);
        
    }
}