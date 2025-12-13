public class DashboardService implements IDashboardService {
    private ITopicService topicService;
    private IProgressService progressService;

    public DashboardService(ITopicService topicService, IProgressService progressService) {
        this.topicService = topicService;
        this.progressService = progressService;
    }

    public int getTotalTopics() {
        return topicService.getTopicCount();
    }

    public int getCompletedTopics() {
        return topicService.getCompletedCount();
    }

    public int getActiveTopics() {
        return topicService.getActiveCount();
    }

    public double getTotalHoursStudied() {
        return progressService.getTotalHours();
    }

    public double getAverageProgress() {
        int total = getTotalTopics();
        if (total == 0) {
            return 0;
        }
        double totalProgress = 0;
        for (int i = 0; i < total; i++) {
            StudyTopic topic = topicService.getTopic(i);
            if (topic != null) {
                totalProgress += getTopicProgress(topic.getId());
            }
        }
        return totalProgress / total;
    }

    public double getTopicProgress(String topicId) {
        for (int i = 0; i < topicService.getTopicCount(); i++) {
            StudyTopic topic = topicService.getTopic(i);
            if (topic != null && topic.getId().equals(topicId)) {
                double hoursStudied = progressService.getTotalHoursForTopic(topicId);
                double goalHours = topic.getGoalHours();
                if (goalHours <= 0) {
                    return 0;
                }
                double progress = (hoursStudied / goalHours) * 100;
                return Math.min(progress, 100);
            }
        }
        return 0;
    }
}
