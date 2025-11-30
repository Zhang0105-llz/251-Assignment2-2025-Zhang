package assign251_2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VelocityLayoutTest {
    
    @Test
    void testBasicFormatting() {
        VelocityLayout layout = new VelocityLayout("${p} ${c}: ${m}${n}");
        String result = layout.format("Test message");
        
        assertNotNull(result);
        assertTrue(result.contains("INFO"));
        assertTrue(result.contains("TestLogger"));
        assertTrue(result.contains("Test message"));
    }
    
    @Test
    void testAllVariables() {
        VelocityLayout layout = new VelocityLayout("[$p] $c $d $t: $m$n");
        String result = layout.format("Error occurred");
        
        assertNotNull(result);
        assertTrue(result.startsWith("[INFO]"));
        assertTrue(result.contains("TestLogger"));
        assertTrue(result.contains("Error occurred"));
    }
    
    @Test
    void testNullEvent() {
        VelocityLayout layout = new VelocityLayout("${m}");
        String result = layout.format(null);
        
        assertEquals("", result);
    }
    
    @Test
    void testPatternChange() {
        VelocityLayout layout = new VelocityLayout("Original: ${m}");
        String originalResult = layout.format("test");
        
        layout.setPattern("New: ${m}");
        String newResult = layout.format("test");
        
        assertTrue(originalResult.startsWith("Original:"));
        assertTrue(newResult.startsWith("New:"));
    }
}