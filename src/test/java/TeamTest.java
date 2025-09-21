import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeamTest {

    @Test
    void noArgTest() {
        Team object = new Team();
        assertNotNull(object);
    }

    @Test
    void ParameterizedTest() {
        Team object = new Team("Yellow Bunnies", "TN", "045", 129.43);
        assertAll("Testing",
                () -> assertEquals(object.getDanceTeamName(), "Yellow Bunnies"),
                () -> assertEquals(object.getState(), "TN"),
                () -> assertEquals(object.getTeamNumber(), "045"),
                () -> assertEquals(object.getAmtRaised(), 129.43)
        );
    }

    @Test
    void setDanceTeamName() {
        Team object = new Team();
        object.setDanceTeamName("Green Lions");
        assertEquals(object.getDanceTeamName(), "Green Lions");
    }

    @Test
    void setState() {
        Team object = new Team();
        object.setState("Arkansas");
        assertEquals(object.getState(), "Arkansas");
    }

    @Test
    void setTeamNumber() {
        Team object = new Team();
        object.setTeamNumber("004");
        assertEquals(object.getTeamNumber(), "004");
    }

    @Test
    void setAmtRaised() {
        Team object = new Team();
        object.setAmtRaised(193.50);
        assertEquals(object.getAmtRaised(), 193.50);
    }

    @Test
    void testCommunityMembers() {
        Event eventObject = new Event();
        eventObject.addEntryAmtsToArrayList(new String[]{});
        Team object = new Team();
        assertNotNull(object.getCommunityMembers());
    }

    @Test
    void testToString() {
        Team object = new Team("Orange Pandas", "MS", "003", 592.50);
        assertEquals(object.toString(), "Team Name: Orange Pandas\nState: MS\nTeam Number: 003\nAmount Raised: 592.5");
    }
}