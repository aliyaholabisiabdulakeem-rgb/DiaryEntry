import java.util.ArrayList;

public class Diaries {
    private ArrayList<Diary> diaries = new ArrayList<>();

    public void add(String username, String password) {
        diaries.add(new Diary(username, password));
    }

    public Diary findByUsername(String username) {
        for (int count = 0; count < diaries.size(); count++) {
            Diary diary = diaries.get(count);
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }

        return null;
    }

    public void delete(String username, String password) {
        Diary diary = findByUsername(username);
        diaries.remove(diary);
    }
}