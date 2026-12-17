import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProjectTest {

    @Test
    public void testProject() {
        String input = "A1B2C3";
        boolean expResult = true;
        boolean result = Address.isPostalCodeValid(input);
        Assertions.assertEquals(expResult, result);

        String input2 = "C2H1F4";
        boolean expResult2 = true;
        boolean result2 = Address.isPostalCodeValid(input2);
        Assertions.assertEquals(expResult2, result2);

        String input3 = "FFA1B2";
        boolean expResult3 = false;
        boolean result3 = Address.isPostalCodeValid(input3);
        Assertions.assertEquals(expResult3, result3);

        String input4 = "Department One";
        boolean expResult4 = true;
        boolean result4 = Department.isDepartmentNameValid(input4);
        Assertions.assertEquals(expResult4, result4);

        String input5 = "DepartmentTwo";
        boolean expResult5 = true;
        boolean result5 = Department.isDepartmentNameValid(input5);
        Assertions.assertEquals(expResult5, result5);

        String input6 = "Department3";
        boolean expResult6 = false;
        boolean result6 = Department.isDepartmentNameValid(input6);
        Assertions.assertEquals(expResult6, result6);

        String input7 = "Department4";
        boolean expResult7 = false;
        boolean result7 = Department.isDepartmentNameValid(input7);
        Assertions.assertEquals(expResult7, result7);






    }
}
