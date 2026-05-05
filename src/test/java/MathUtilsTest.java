import com.practice.maven.MathUtils;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Path;

class MathUtilsTest {

    @Test
    void testMore() {
        MathUtils m = new MathUtils();
        m.add(1,1);
        m.add(0,0);
        m.divide(4,2);
        m.divide(4,0);
    }
}