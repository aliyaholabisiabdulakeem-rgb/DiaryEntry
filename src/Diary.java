import java.util.ArrayList;
import java.util.List;

public class Diary {
    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
    }

    public boolean isLocked() {
        return isLocked;
    }

    public Object getUsername() {
        return username;
    }

    public void unlockDiary(String password) {
        if (!this.password.equals(password)) {
            throw new WrongPasswordException("Wrong password");
        }
        isLocked = false;
    }

    public void lockDiary() {
        isLocked = true;
    }

    private void checkIfLocked() {
        if (isLocked) {
            throw new DiaryLockedException("Diary is locked, unlock am first");
        }
    }

    public void createEntry(String title, String body) {
        checkIfLocked();
        int id = entries.size() + 1;
        entries.add(new Entry(id, title, body));
    }

    public Entry findEntryById(int id) {
        checkIfLocked();
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        throw new EntryNotFoundException("Entry with id " + id + " not found");
    }

    public void deleteEntry(int id) {
        checkIfLocked();
        Entry entry = findEntryById(id);
        entries.remove(entry);
    }

    public void updateEntry(int id, String title, String body) {
        checkIfLocked();
        Entry entry = findEntryById(id);
        entry.setTitle(title);
        entry.setBody(body);
    }

    public int getNumberOfEntries() {
        return entries.size();
    }
}