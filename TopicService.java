import javax.swing.DefaultListModel;
import java.util.ArrayList;

public class TopicService implements ITopicService {
    private ArrayList<StudyTopic> topics;
    private DefaultListModel<String> topicsModel;
    private FileManager fileManager;

    public TopicService() {
        this.topics = new ArrayList<StudyTopic>();
        this.topicsModel = new DefaultListModel<String>();
        this.fileManager = new FileManager("topics.txt");
        loadTopics();
    }

    private void loadTopics() {
        DefaultListModel<String> loaded = fileManager.read();
        for (int i = 0; i < loaded.size(); i++) {
            StudyTopic topic = StudyTopic.fromFileString(loaded.get(i));
            topics.add(topic);
            topicsModel.addElement(topic.toString());
        }
    }

    private void saveTopics() {
        DefaultListModel<String> toSave = new DefaultListModel<String>();
        for (StudyTopic topic : topics) {
            toSave.addElement(topic.toFileString());
        }
        fileManager.save(toSave);
    }

    public void addTopic(String name, String category, double goalHours) {
        StudyTopic topic = new StudyTopic(name, category, goalHours);
        topics.add(topic);
        topicsModel.addElement(topic.toString());
        saveTopics();
    }

    public void deleteTopic(int index) {
        if (index >= 0 && index < topics.size()) {
            topics.remove(index);
            topicsModel.remove(index);
            saveTopics();
        }
    }

    public void markCompleted(int index) {
        if (index >= 0 && index < topics.size()) {
            StudyTopic topic = topics.get(index);
            topic.setCompleted(true);
            topicsModel.set(index, topic.toString());
            saveTopics();
        }
    }

    public DefaultListModel<String> getTopicsModel() {
        return topicsModel;
    }

    public StudyTopic getTopic(int index) {
        if (index >= 0 && index < topics.size()) {
            return topics.get(index);
        }
        return null;
    }

    public int getTopicCount() {
        return topics.size();
    }

    public int getCompletedCount() {
        int count = 0;
        for (StudyTopic topic : topics) {
            if (topic.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getActiveCount() {
        return getTopicCount() - getCompletedCount();
    }

    public void saveNow() {
        saveTopics();
    }

    public void reloadFromFile() {
        topics.clear();
        topicsModel.clear();
        loadTopics();
    }
}
