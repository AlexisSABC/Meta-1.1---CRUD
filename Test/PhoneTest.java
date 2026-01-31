import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import work.crud_system.Phone;

class PhoneTest {
    @Test
    void testPhoneClass() {
        //Datos
        int id = 1;
        int personalID = 100;
        String number = "68668686";

        //Muestra
        Phone phone = new Phone(id, personalID, number);

        //Validar
        assertEquals(id, phone.getId());
        assertEquals(personalID, phone.getPersonalID());
        assertEquals(number, phone.getNumber());
    }
}