import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EventTest {

    @Test
    void noArg() {
        Event object = new Event();
        assertNotNull(object);
    }

    @Test
    void Parameterized() {
        Event object = new Event("Fundraiser", "Dance Teams", "March 8, 2023");
        assertAll("Testing",
                () -> assertEquals(object.getEventType(), "Fundraiser"),
                () -> assertEquals(object.getOrganizationType(), "Dance Teams"),
                () -> assertEquals(object.getEventDate(), "March 8, 2023")
                );
    }

    @Test
    void setEventType() {
        Event object = new Event();
        object.setEventType("Dance Extravaganza");
        assertEquals(object.getEventType(), "Dance Extravaganza");
    }

    @Test
    void setOrganizationType() {
        Event object = new Event();
        object.setOrganizationType("Dance Team");
        assertEquals(object.getOrganizationType(), "Dance Team");
    }

    @Test
    void setEventDate() {
        Event object = new Event();
        object.setEventDate("10/06/2018");
        assertEquals(object.getEventDate(), "10/06/2018");
    }

    @Test
    void countTeamDonors() {
        Event object = new Event();
        assertEquals(object.countTeamDonors(0), 0);
    }

}