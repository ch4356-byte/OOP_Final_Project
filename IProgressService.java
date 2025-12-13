import javax.swing.DefaultListModel;

public interface IProgressService {
    void logProgress(String topicId, double hours, String notes);
    void deleteProgress(int index);
    DefaultListModel<String> getProgressModel();
    DefaultListModel<String> getProgressForTopic(String topicId);
    double getTotalHoursForTopic(String topicId);
    double getTotalHours();
    void saveNow();
    void reloadFromFile();
}
