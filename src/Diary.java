import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class Diary {
    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;

    public Diary(String username, String passsword){
        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<Entry>();
    }

    public void unlockDiary(String password){
        if(this.password.equals(password)){
            isLocked = false;
        }
    }

    public void lockDiary(){

        isLocked = true;
    }

    public boolean isLocked(){

        return isLocked;
    }

    public Object getUsername() {
        return username;
    }

    public void createEntry(String title, String body){
        int id = entries.size() + 1;
        entries.add(new Entry(id, title, body));
    }


    public Entry findEntryById(int id){
        for(Entry entry : entries){
            if(entry.getId() == id){
                return entry;
            }
        }
        return null;
    }

    public void deleteEntry(int id){
        Entry entry = findEntryById(id);
        entries.remove(entry);
    }

    public void updateEntry(int id, String title, String body){
        Entry entry = findEntryById(id);
        entry.setTitle();
    }
    public int getNumberOfEntries() {
        return entries.size();
    }
}



