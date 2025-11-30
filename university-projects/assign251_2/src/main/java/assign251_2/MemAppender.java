package assign251_2;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class MemAppender {
    private static MemAppender instance;
    private final List<Object> events;
    private final int maxSize;
    private long discardedLogCount = 0;
    private Object layout;
    
    private MemAppender(List<Object> eventList, int maxSize, Object layout) {
        if (eventList == null) {
            this.events = new ArrayList<>();
        } else {
            this.events = eventList;
        }
        this.maxSize = maxSize;
        this.layout = layout;
    }
    
    public static synchronized MemAppender getInstance(List<Object> eventList, 
                                                      int maxSize, 
                                                      Object layout) {
        if (instance == null) {
            if (maxSize <= 0) {
                throw new IllegalArgumentException("maxSize must be positive");
            }
            instance = new MemAppender(eventList, maxSize, layout);
        }
        return instance;
    }
    
    public static synchronized void resetInstance() {
        instance = null;
    }
    
    public void append(Object event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null");
        }
        
        if (events.size() >= maxSize) {
            events.remove(0);
            discardedLogCount++;
        }
        events.add(event);
    }
    
    public List<Object> getCurrentLogs() {
        return Collections.unmodifiableList(events);
    }
    
    public List<String> getEventStrings() {
        if (layout == null) {
            throw new IllegalStateException("Layout is not set");
        }
        
        List<String> result = new ArrayList<>();
        VelocityLayout velocityLayout = (VelocityLayout) layout;
        
        for (Object event : events) {
            result.add(velocityLayout.format(event));
        }
        return Collections.unmodifiableList(result);
    }
    
    public void printLogs() {
        List<String> eventStrings = getEventStrings();
        for (String log : eventStrings) {
            System.out.println(log);
        }
        events.clear();
    }
   
    public long getDiscardedLogCount() {
        return discardedLogCount;
    }
    
    public void setLayout(Object layout) {
        this.layout = layout;
    }
    
    public int getMaxSize() {
        return maxSize;
    }
    
    public int getCurrentSize() {
        return events.size();
    }
}