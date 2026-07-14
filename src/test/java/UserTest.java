// Generated/fixed by javaAPEX Automated Testing & Coverage
import com.example.project.model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;

public class UserTest {

    @Test
    void testGetAge() {
        User user = new User();
        user.setDob(LocalDate.of(2000, 1, 1));
        int expectedAge = LocalDate.now().getYear() - 2000;
        assertEquals(expectedAge, user.getAge());
    }

    @Test
    void testGetAgeNullDob() {
        User user = new User();
        assertEquals(null, user.getAge());
    }

    @Test
    void testGetAgeSameDay() {
        User user = new User();
        user.setDob(LocalDate.now());
        assertEquals(0, user.getAge());
    }
}
