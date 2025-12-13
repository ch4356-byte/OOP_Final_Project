import javax.swing.DefaultListModel;

public interface ITopicService {
    void addTopic(String name, String category, double goalHours);
    void deleteTopic(int index);
    void markCompleted(int index);
    DefaultListModel<String> getTopicsModel();
    StudyTopic getTopic(int index);
    int getTopicCount();
    int getCompletedCount();
    int getActiveCount();
    void saveNow();
    void reloadFromFile();
}
