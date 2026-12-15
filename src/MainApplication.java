public class MainApplication {
    public static void main(String[] args){
        Diary diary = new Diary("Aliyah", "1234");
        diary.unlockDiary("1234");
        diary.createEntry("Nigeria", "Nigeria is a country");
        System.out.println(diary.getUsername());
        System.out.print(diary.getNumberOfEntries());
    }
}
