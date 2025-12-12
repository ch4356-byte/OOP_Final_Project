public class StudyTopic {
    private String id;
    private String name;
    private String category;
    private double goalHours;
    private boolean completed;
    private String createdDate;

    public StudyTopic(String id, String name, String category, double goalHours, boolean completed, String createdDate) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.goalHours = goalHours;
        this.completed = completed;
        this.createdDate = createdDate;
    }

    public StudyTopic(String name, String category, double goalHours) {
        this.id = String.valueOf(System.currentTimeMillis());
        this.name = name;
        this.category = category;
        this.goalHours = goalHours;
        this.completed = false;
        this.createdDate = java.time.LocalDate.now().toString();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getGoalHours() {
        return goalHours;
    }

    public void setGoalHours(double goalHours) {
        this.goalHours = goalHours;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String toFileString() {
        String safeName = name.replace(",", ";");
        String safeCategory = category.replace(",", ";");
        return id + "," + safeName + "," + safeCategory + "," + goalHours + "," + completed + "," + createdDate;
    }

    public static StudyTopic fromFileString(String line) {
        String[] parts = line.split(",");
        String name = parts[1].replace(";", ",");
        String category = parts[2].replace(";", ",");
        return new StudyTopic(parts[0], name, category, Double.parseDouble(parts[3]),
                              Boolean.parseBoolean(parts[4]), parts[5]);
    }

    public String toString() {
        String status = completed ? "[DONE]" : "[ACTIVE]";
        return name + " - " + category + " - " + goalHours + "hrs " + status;
    }
}
