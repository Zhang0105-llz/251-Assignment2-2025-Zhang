package assign251_2;

import java.text.SimpleDateFormat;
import java.util.Date;

public class VelocityLayout {
    private String pattern;
    
    public VelocityLayout(String pattern) {
        this.pattern = pattern;
    }
    
    public String format(Object event) {
        if (event == null) {
            return "";
        }
        
        String result = pattern;
        
        result = result.replace("${c}", "TestLogger");  // logger name
        result = result.replace("${d}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));  // timestamp
        result = result.replace("${m}", event.toString());  // message
        result = result.replace("${p}", "INFO");  // priority/level
        result = result.replace("${t}", Thread.currentThread().getName());  // thread name
        result = result.replace("${n}", System.lineSeparator());  // newline
        
        result = result.replace("$c", "TestLogger");
        result = result.replace("$d", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        result = result.replace("$m", event.toString());
        result = result.replace("$p", "INFO");
        result = result.replace("$t", Thread.currentThread().getName());
        result = result.replace("$n", System.lineSeparator());
        
        return result;
    }
    
    public void setPattern(String pattern) {
        this.pattern = pattern;
    }
    
    public String getPattern() {
        return pattern;
    }
}