import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainGUI extends JFrame {

    private JPanel contentPane;

    // Topic Tab Components
    private JTextField txtTopicName;
    private JTextField txtGoalHours;
    private JComboBox<String> cmbCategory;
    private JButton btnAddTopic;
    private JButton btnDeleteTopic;
    private JButton btnMarkComplete;
    private JList<String> lstTopics;

    // Progress Tab Components
    private JComboBox<String> cmbSelectTopic;
    private JTextField txtHours;
    private JTextField txtNotes;
    private JButton btnLogProgress;
    private JButton btnDeleteProgress;
    private JList<String> lstProgress;

    // Dashboard Tab Components
    private JLabel lblTotalTopics;
    private JLabel lblCompletedTopics;
    private JLabel lblActiveTopics;
    private JLabel lblTotalHours;
    private JLabel lblAvgProgress;
    private JButton btnRefresh;

    // Services
    private ITopicService topicService;
    private IProgressService progressService;
    private IDashboardService dashboardService;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MainGUI frame = new MainGUI();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public MainGUI() {
        // Initialize services
        topicService = new TopicService();
        progressService = new ProgressService();
        dashboardService = new DashboardService(topicService, progressService);

        setTitle("Learning Progress Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Create Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBounds(10, 10, 765, 540);
        contentPane.add(tabbedPane);

        // Create Tabs
        JPanel topicsPanel = createTopicsPanel();
        JPanel progressPanel = createProgressPanel();
        JPanel dashboardPanel = createDashboardPanel();

        tabbedPane.addTab("Study Topics", topicsPanel);
        tabbedPane.addTab("Log Progress", progressPanel);
        tabbedPane.addTab("Dashboard", dashboardPanel);

        // Load initial data
        loadTopics();
        loadProgress();
        updateDashboard();
    }

    private JPanel createTopicsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Labels
        JLabel lblName = new JLabel("Topic Name:");
        lblName.setBounds(20, 20, 100, 25);
        panel.add(lblName);

        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(20, 55, 100, 25);
        panel.add(lblCategory);

        JLabel lblGoal = new JLabel("Goal Hours:");
        lblGoal.setBounds(20, 90, 100, 25);
        panel.add(lblGoal);

        // Input Fields
        txtTopicName = new JTextField();
        txtTopicName.setBounds(120, 20, 200, 25);
        panel.add(txtTopicName);

        cmbCategory = new JComboBox<String>();
        cmbCategory.addItem("Programming");
        cmbCategory.addItem("Mathematics");
        cmbCategory.addItem("Language");
        cmbCategory.addItem("Science");
        cmbCategory.addItem("Other");
        cmbCategory.setBounds(120, 55, 200, 25);
        panel.add(cmbCategory);

        txtGoalHours = new JTextField();
        txtGoalHours.setBounds(120, 90, 200, 25);
        panel.add(txtGoalHours);

        // Buttons
        btnAddTopic = new JButton("Add Topic");
        btnAddTopic.setBounds(350, 20, 120, 30);
        btnAddTopic.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addTopic();
            }
        });
        panel.add(btnAddTopic);

        btnDeleteTopic = new JButton("Delete Topic");
        btnDeleteTopic.setBounds(350, 55, 120, 30);
        btnDeleteTopic.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteTopic();
            }
        });
        panel.add(btnDeleteTopic);

        btnMarkComplete = new JButton("Mark Complete");
        btnMarkComplete.setBounds(350, 90, 120, 30);
        btnMarkComplete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                markTopicComplete();
            }
        });
        panel.add(btnMarkComplete);

        // Topics List
        JLabel lblTopicsList = new JLabel("Your Study Topics:");
        lblTopicsList.setBounds(20, 130, 150, 25);
        panel.add(lblTopicsList);

        lstTopics = new JList<String>();
        JScrollPane scrollTopics = new JScrollPane(lstTopics);
        scrollTopics.setBounds(20, 160, 600, 220);
        panel.add(scrollTopics);

        return panel;
    }

    private JPanel createProgressPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Labels
        JLabel lblSelectTopic = new JLabel("Select Topic:");
        lblSelectTopic.setBounds(20, 20, 100, 25);
        panel.add(lblSelectTopic);

        JLabel lblHours = new JLabel("Hours Studied:");
        lblHours.setBounds(20, 55, 100, 25);
        panel.add(lblHours);

        JLabel lblNotes = new JLabel("Notes:");
        lblNotes.setBounds(20, 90, 100, 25);
        panel.add(lblNotes);

        // Input Fields
        cmbSelectTopic = new JComboBox<String>();
        cmbSelectTopic.setBounds(120, 20, 300, 25);
        panel.add(cmbSelectTopic);

        txtHours = new JTextField();
        txtHours.setBounds(120, 55, 100, 25);
        panel.add(txtHours);

        txtNotes = new JTextField();
        txtNotes.setBounds(120, 90, 300, 25);
        panel.add(txtNotes);

        // Buttons
        btnLogProgress = new JButton("Log Progress");
        btnLogProgress.setBounds(450, 55, 130, 30);
        btnLogProgress.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logProgress();
            }
        });
        panel.add(btnLogProgress);

        btnDeleteProgress = new JButton("Delete Entry");
        btnDeleteProgress.setBounds(450, 90, 130, 30);
        btnDeleteProgress.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteProgress();
            }
        });
        panel.add(btnDeleteProgress);

        // Progress List
        JLabel lblProgressList = new JLabel("Progress History:");
        lblProgressList.setBounds(20, 130, 150, 25);
        panel.add(lblProgressList);

        lstProgress = new JList<String>();
        JScrollPane scrollProgress = new JScrollPane(lstProgress);
        scrollProgress.setBounds(20, 160, 600, 220);
        panel.add(scrollProgress);

        return panel;
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Title
        JLabel lblTitle = new JLabel("DASHBOARD SUMMARY");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBounds(280, 20, 250, 35);
        panel.add(lblTitle);

        // Stats Labels
        JLabel lblTotal = new JLabel("Total Topics:");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotal.setBounds(100, 80, 150, 25);
        panel.add(lblTotal);

        lblTotalTopics = new JLabel("0");
        lblTotalTopics.setFont(new Font("Arial", Font.PLAIN, 14));
        lblTotalTopics.setBounds(260, 80, 100, 25);
        panel.add(lblTotalTopics);

        JLabel lblCompleted = new JLabel("Completed Topics:");
        lblCompleted.setFont(new Font("Arial", Font.BOLD, 14));
        lblCompleted.setBounds(100, 120, 150, 25);
        panel.add(lblCompleted);

        lblCompletedTopics = new JLabel("0");
        lblCompletedTopics.setFont(new Font("Arial", Font.PLAIN, 14));
        lblCompletedTopics.setForeground(new Color(0, 128, 0));
        lblCompletedTopics.setBounds(260, 120, 100, 25);
        panel.add(lblCompletedTopics);

        JLabel lblActive = new JLabel("Active Topics:");
        lblActive.setFont(new Font("Arial", Font.BOLD, 14));
        lblActive.setBounds(100, 160, 150, 25);
        panel.add(lblActive);

        lblActiveTopics = new JLabel("0");
        lblActiveTopics.setFont(new Font("Arial", Font.PLAIN, 14));
        lblActiveTopics.setForeground(new Color(0, 0, 200));
        lblActiveTopics.setBounds(260, 160, 100, 25);
        panel.add(lblActiveTopics);

        JLabel lblHours = new JLabel("Total Hours Studied:");
        lblHours.setFont(new Font("Arial", Font.BOLD, 14));
        lblHours.setBounds(100, 200, 150, 25);
        panel.add(lblHours);

        lblTotalHours = new JLabel("0.0");
        lblTotalHours.setFont(new Font("Arial", Font.PLAIN, 14));
        lblTotalHours.setBounds(260, 200, 100, 25);
        panel.add(lblTotalHours);

        JLabel lblAvg = new JLabel("Average Progress:");
        lblAvg.setFont(new Font("Arial", Font.BOLD, 14));
        lblAvg.setBounds(100, 240, 150, 25);
        panel.add(lblAvg);

        lblAvgProgress = new JLabel("0.0%");
        lblAvgProgress.setFont(new Font("Arial", Font.PLAIN, 14));
        lblAvgProgress.setBounds(260, 240, 100, 25);
        panel.add(lblAvgProgress);

        // Buttons - Better centered and spaced
        btnRefresh = new JButton("Refresh Dashboard");
        btnRefresh.setBounds(280, 300, 180, 35);
        btnRefresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateDashboard();
            }
        });
        panel.add(btnRefresh);

        // Save All Button
        JButton btnSaveAll = new JButton("Save All");
        btnSaveAll.setBounds(280, 345, 180, 35);
        btnSaveAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveAll();
            }
        });
        panel.add(btnSaveAll);

        // Reload Button
        JButton btnReload = new JButton("Reload Data");
        btnReload.setBounds(280, 390, 180, 35);
        btnReload.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reloadData();
            }
        });
        panel.add(btnReload);

        // Exit Button
        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(280, 435, 180, 35);
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        panel.add(btnExit);

        return panel;
    }

    // Topic Methods
    void loadTopics() {
        lstTopics.setModel(topicService.getTopicsModel());
        refreshTopicDropdown();
    }

    void refreshTopicDropdown() {
        cmbSelectTopic.removeAllItems();
        DefaultListModel<String> model = topicService.getTopicsModel();
        for (int i = 0; i < model.size(); i++) {
            cmbSelectTopic.addItem(model.get(i));
        }
    }

    void addTopic() {
        String name = txtTopicName.getText().trim();
        String category = (String) cmbCategory.getSelectedItem();
        String hoursStr = txtGoalHours.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a topic name!");
            return;
        }

        double goalHours;
        try {
            goalHours = Double.parseDouble(hoursStr);
            if (goalHours <= 0) {
                JOptionPane.showMessageDialog(this, "Goal hours must be positive!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for goal hours!");
            return;
        }

        topicService.addTopic(name, category, goalHours);
        loadTopics();
        updateDashboard();

        // Clear fields
        txtTopicName.setText("");
        txtGoalHours.setText("");

        JOptionPane.showMessageDialog(this, "Topic added successfully!");
    }

    void deleteTopic() {
        int index = lstTopics.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Please select a topic to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this topic?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            topicService.deleteTopic(index);
            loadTopics();
            updateDashboard();
        }
    }

    void markTopicComplete() {
        int index = lstTopics.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Please select a topic to mark as complete!");
            return;
        }

        topicService.markCompleted(index);
        loadTopics();
        updateDashboard();
        JOptionPane.showMessageDialog(this, "Topic marked as completed!");
    }

    // Progress Methods
    void loadProgress() {
        lstProgress.setModel(progressService.getProgressModel());
    }

    void logProgress() {
        int topicIndex = cmbSelectTopic.getSelectedIndex();
        if (topicIndex < 0) {
            JOptionPane.showMessageDialog(this, "Please select a topic!");
            return;
        }

        String hoursStr = txtHours.getText().trim();
        String notes = txtNotes.getText().trim();

        double hours;
        try {
            hours = Double.parseDouble(hoursStr);
            if (hours <= 0) {
                JOptionPane.showMessageDialog(this, "Hours must be positive!");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for hours!");
            return;
        }

        StudyTopic topic = topicService.getTopic(topicIndex);
        if (topic != null) {
            progressService.logProgress(topic.getId(), hours, notes);
            loadProgress();
            updateDashboard();

            // Clear fields
            txtHours.setText("");
            txtNotes.setText("");

            JOptionPane.showMessageDialog(this, "Progress logged successfully!");
        }
    }

    void deleteProgress() {
        int index = lstProgress.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Please select a progress entry to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this entry?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            progressService.deleteProgress(index);
            loadProgress();
            updateDashboard();
        }
    }

    // Dashboard Methods
    void updateDashboard() {
        lblTotalTopics.setText(String.valueOf(dashboardService.getTotalTopics()));
        lblCompletedTopics.setText(String.valueOf(dashboardService.getCompletedTopics()));
        lblActiveTopics.setText(String.valueOf(dashboardService.getActiveTopics()));
        lblTotalHours.setText(String.format("%.1f", dashboardService.getTotalHoursStudied()));
        lblAvgProgress.setText(String.format("%.1f%%", dashboardService.getAverageProgress()));
    }

    void saveAll() {
        topicService.saveNow();
        progressService.saveNow();
        JOptionPane.showMessageDialog(this, "All data saved successfully!");
    }

    void reloadData() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Reload data from file? Any unsaved changes will be lost.",
            "Confirm Reload",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            topicService.reloadFromFile();
            progressService.reloadFromFile();
            loadTopics();
            loadProgress();
            updateDashboard();
            JOptionPane.showMessageDialog(this, "Data reloaded successfully!");
        }
    }
}
