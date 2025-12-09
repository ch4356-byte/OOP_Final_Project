public interface IDashboardService {
    int getTotalTopics();
    int getCompletedTopics();
    int getActiveTopics();
    double getTotalHoursStudied();
    double getAverageProgress();
    double getTopicProgress(String topicId);
}
