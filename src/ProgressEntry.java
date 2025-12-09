public class ProgressEntry {
    private String id;
    private String topicId;
    private String date;
    private double hoursStudied;
    private String notes;

    public ProgressEntry(String id, String topicId, String date, double hoursStudied, String notes) {
        this.id = id;
        this.topicId = topicId;
        this.date = date;
        this.hoursStudied = hoursStudied;
        this.notes = notes;
    }

    public ProgressEntry(String topicId, double hoursStudied, String notes) {
        this.id = String.valueOf(System.currentTimeMillis());
        this.topicId = topicId;
        this.date = java.time.LocalDate.now().toString();
        this.hoursStudied = hoursStudied;
        this.notes = notes;
    }

    public String getId() {
        return id;
    }

    public String getTopicId() {
        return topicId;
    }

    public String getDate() {
        return date;
    }

    public double getHoursStudied() {
        return hoursStudied;
    }

    public void setHoursStudied(double hoursStudied) {
        this.hoursStudied = hoursStudied;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String toFileString() {
        String safeNotes = notes.replace(",", ";");
        return id + "," + topicId + "," + date + "," + hoursStudied + "," + safeNotes;
    }

    public static ProgressEntry fromFileString(String line) {
        String[] parts = line.split(",");
        String notes = parts.length > 4 ? parts[4].replace(";", ",") : "";
        return new ProgressEntry(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), notes);
    }

    public String toString() {
        return date + " - " + hoursStudied + " hrs - " + notes;
    }
}
