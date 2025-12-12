import javax.swing.DefaultListModel;
import java.util.ArrayList;

public class ProgressService implements IProgressService {
    private ArrayList<ProgressEntry> entries;
    private DefaultListModel<String> progressModel;
    private FileManager fileManager;

    public ProgressService() {
        this.entries = new ArrayList<ProgressEntry>();
        this.progressModel = new DefaultListModel<String>();
        this.fileManager = new FileManager("progress.txt");
        loadProgress();
    }

    private void loadProgress() {
        DefaultListModel<String> loaded = fileManager.read();
        for (int i = 0; i < loaded.size(); i++) {
            ProgressEntry entry = ProgressEntry.fromFileString(loaded.get(i));
            entries.add(entry);
            progressModel.addElement(entry.toString());
        }
    }

    private void saveProgress() {
        DefaultListModel<String> toSave = new DefaultListModel<String>();
        for (ProgressEntry entry : entries) {
            toSave.addElement(entry.toFileString());
        }
        fileManager.save(toSave);
    }

    public void logProgress(String topicId, double hours, String notes) {
        ProgressEntry entry = new ProgressEntry(topicId, hours, notes);
        entries.add(entry);
        progressModel.addElement(entry.toString());
        saveProgress();
    }

    public void deleteProgress(int index) {
        if (index >= 0 && index < entries.size()) {
            entries.remove(index);
            progressModel.remove(index);
            saveProgress();
        }
    }

    public DefaultListModel<String> getProgressModel() {
        return progressModel;
    }

    public DefaultListModel<String> getProgressForTopic(String topicId) {
        DefaultListModel<String> filtered = new DefaultListModel<String>();
        for (ProgressEntry entry : entries) {
            if (entry.getTopicId().equals(topicId)) {
                filtered.addElement(entry.toString());
            }
        }
        return filtered;
    }

    public double getTotalHoursForTopic(String topicId) {
        double total = 0;
        for (ProgressEntry entry : entries) {
            if (entry.getTopicId().equals(topicId)) {
                total += entry.getHoursStudied();
            }
        }
        return total;
    }

    public double getTotalHours() {
        double total = 0;
        for (ProgressEntry entry : entries) {
            total += entry.getHoursStudied();
        }
        return total;
    }

    public void saveNow() {
        saveProgress();
    }

    public void reloadFromFile() {
        entries.clear();
        progressModel.clear();
        loadProgress();
    }
}
