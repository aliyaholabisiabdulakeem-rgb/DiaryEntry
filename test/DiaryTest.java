import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    private Diary diary;

    @BeforeEach
    void setUp() {
        diary = new Diary("Aliyah", "password");
        diary.unlockDiary("password");
    }

    @Test
    void testDiaryCanBeCreated() {
        assertNotNull(diary);
        assertEquals("Aliyah", diary.getUsername());
    }

    @Test
    void testDiaryIsLockedByDefault() {
        Diary diary2 = new Diary("Aliyah", "password");
        assertTrue(diary2.isLocked());
    }

    @Test
    void testUnlockDiaryWithCorrectPassword() {
        Diary diary2 = new Diary("Aliyah", "password");
        diary2.unlockDiary("password");
        assertFalse(diary2.isLocked());
    }

    @Test
    void testUnlockDiaryWithWrongPasswordThrowsException() {
        Diary diary2 = new Diary("Aliyah", "password");
        assertThrows(WrongPasswordException.class, () -> diary2.unlockDiary("wrong"));
    }

    @Test
    void testLockDiary() {
        diary.lockDiary();
        assertTrue(diary.isLocked());
    }

    @Test
    void testCreateEntryWhenLockedThrowsException() {
        Diary diary2 = new Diary("Aliyah", "password");
        assertThrows(DiaryLockedException.class, () -> diary2.createEntry("My Day", "Good day"));
    }

    @Test
    void testCanCreateEntry() {
        diary.createEntry("My Day", "Today was a good day");
        Entry entry = diary.findEntryById(1);
        assertEquals("My Day", entry.getTitle());
        assertEquals("Today was a good day", entry.getBody());
    }

    @Test
    void testFindNonExistentEntryThrowsException() {
        diary.createEntry("My Day", "Good day");
        assertThrows(EntryNotFoundException.class, () -> diary.findEntryById(99));
    }

    @Test
    void testFindEntryWhenLockedThrowsException() {
        Diary diary2 = new Diary("Aliyah", "password");
        assertThrows(DiaryLockedException.class, () -> diary2.findEntryById(1));
    }

    @Test
    void testCanDeleteEntry() {
        diary.createEntry("My Day", "Good day");
        diary.deleteEntry(1);
        assertThrows(EntryNotFoundException.class, () -> diary.findEntryById(1));
    }

    @Test
    void testDeleteNonExistentEntryThrowsException() {
        assertThrows(EntryNotFoundException.class, () -> diary.deleteEntry(99));
    }

    @Test
    void testUpdateNonExistentEntryThrowsException() {
        assertThrows(EntryNotFoundException.class, () -> diary.updateEntry(99, "New", "New body"));
    }
}