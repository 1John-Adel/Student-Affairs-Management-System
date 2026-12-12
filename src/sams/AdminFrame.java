package sams;

import java.awt.Component;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class AdminFrame extends JFrame {

    private final FileManager fm;
    private final Admin admin;

    private DefaultTableModel studentsModel;
    private JTable studentsTable;
    private JTextField studentSearchField;
    private final ArrayList<Student> shownStudents = new ArrayList<>();

    private DefaultTableModel coursesModel;
    private JTable coursesTable;
    private JTextField courseSearchField;
    private final ArrayList<Course> shownCourses = new ArrayList<>();

    private JComboBox<Student> studentBox;
    private JComboBox<Course> courseBox;
    private DefaultTableModel registrationsModel;
    private JTable registrationsTable;

    private JLabel statusLabel;

    public AdminFrame(FileManager fm, Admin admin) {
        this.fm = fm;
        this.admin = admin;

        initComponents();

        setTitle("SAMS - Admin - " + admin.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setResizable(false);
        setLocationRelativeTo(null);
        refreshAll();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(null);

        studentsModel = readOnlyModel(new Object[]{"ID", "Name", "Email", "Level", "Department"});
        studentsTable = new JTable(studentsModel);
        studentSearchField = new JTextField();

        coursesModel = readOnlyModel(new Object[]{"Code", "Title", "Capacity", "Enrolled"});
        coursesTable = new JTable(coursesModel);
        courseSearchField = new JTextField();

        studentBox = new JComboBox<>();
        courseBox = new JComboBox<>();
        registrationsModel = readOnlyModel(new Object[]{"Student", "Course", "Grade"});
        registrationsTable = new JTable(registrationsModel);

        statusLabel = new JLabel(" ");
        statusLabel.setBounds(10, 525, 870, 25);
        add(statusLabel);

        JPanel studentsPanel = new JPanel();
        studentsPanel.setLayout(null);

        JButton addStudentButton = new JButton("Add Student");
        addStudentButton.setBounds(10, 10, 130, 30);
        addStudentButton.addActionListener(e -> addStudent());
        studentsPanel.add(addStudentButton);

        JButton editStudentButton = new JButton("Edit Student");
        editStudentButton.setBounds(148, 10, 130, 30);
        editStudentButton.addActionListener(e -> editStudent());
        studentsPanel.add(editStudentButton);

        JButton deleteStudentButton = new JButton("Delete Student");
        deleteStudentButton.setBounds(286, 10, 150, 30);
        deleteStudentButton.addActionListener(e -> deleteStudent());
        studentsPanel.add(deleteStudentButton);

        JButton refreshStudentsButton = new JButton("Refresh");
        refreshStudentsButton.setBounds(444, 10, 97, 30);
        refreshStudentsButton.addActionListener(e -> refreshStudents());
        studentsPanel.add(refreshStudentsButton);

        JLabel studentSearchLabel = new JLabel("Search:");
        studentSearchLabel.setBounds(10, 52, 54, 25);
        studentsPanel.add(studentSearchLabel);

        studentSearchField.setBounds(72, 49, 180, 28);
        studentsPanel.add(studentSearchField);

        JButton searchStudentButton = new JButton("Search");
        searchStudentButton.setBounds(260, 47, 91, 30);
        searchStudentButton.addActionListener(e -> searchStudent());
        studentsPanel.add(searchStudentButton);

        JScrollPane studentsScroll = new JScrollPane(studentsTable);
        studentsScroll.setBounds(10, 88, 845, 375);
        studentsPanel.add(studentsScroll);

        JPanel coursesPanel = new JPanel();
        coursesPanel.setLayout(null);

        JButton addCourseButton = new JButton("Add Course");
        addCourseButton.setBounds(10, 10, 130, 30);
        addCourseButton.addActionListener(e -> addCourse());
        coursesPanel.add(addCourseButton);

        JButton editCourseButton = new JButton("Edit Course");
        editCourseButton.setBounds(148, 10, 130, 30);
        editCourseButton.addActionListener(e -> editCourse());
        coursesPanel.add(editCourseButton);

        JButton deleteCourseButton = new JButton("Delete Course");
        deleteCourseButton.setBounds(286, 10, 150, 30);
        deleteCourseButton.addActionListener(e -> deleteCourse());
        coursesPanel.add(deleteCourseButton);

        JButton refreshCoursesButton = new JButton("Refresh");
        refreshCoursesButton.setBounds(444, 10, 97, 30);
        refreshCoursesButton.addActionListener(e -> refreshCourses());
        coursesPanel.add(refreshCoursesButton);

        JLabel courseSearchLabel = new JLabel("Search:");
        courseSearchLabel.setBounds(10, 52, 54, 25);
        coursesPanel.add(courseSearchLabel);

        courseSearchField.setBounds(72, 49, 180, 28);
        coursesPanel.add(courseSearchField);

        JButton searchCourseButton = new JButton("Search");
        searchCourseButton.setBounds(260, 47, 91, 30);
        searchCourseButton.addActionListener(e -> searchCourse());
        coursesPanel.add(searchCourseButton);

        JScrollPane coursesScroll = new JScrollPane(coursesTable);
        coursesScroll.setBounds(10, 88, 845, 375);
        coursesPanel.add(coursesScroll);

        JPanel registrationsPanel = new JPanel();
        registrationsPanel.setLayout(null);

        JLabel studentLabel = new JLabel("Student:");
        studentLabel.setBounds(10, 15, 62, 25);
        registrationsPanel.add(studentLabel);

        studentBox.setBounds(76, 12, 200, 28);
        registrationsPanel.add(studentBox);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(286, 15, 55, 25);
        registrationsPanel.add(courseLabel);

        courseBox.setBounds(345, 12, 210, 28);
        registrationsPanel.add(courseBox);

        JButton registerButton = new JButton("Register");
        registerButton.setBounds(563, 10, 102, 30);
        registerButton.addActionListener(e -> register());
        registrationsPanel.add(registerButton);

        JButton removeButton = new JButton("Remove Course");
        removeButton.setBounds(673, 10, 151, 30);
        removeButton.addActionListener(e -> removeCourse());
        registrationsPanel.add(removeButton);

        JScrollPane registrationsScroll = new JScrollPane(registrationsTable);
        registrationsScroll.setBounds(10, 55, 845, 405);
        registrationsPanel.add(registrationsScroll);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBounds(10, 10, 875, 505);
        tabs.addTab("Students", studentsPanel);
        tabs.addTab("Courses", coursesPanel);
        tabs.addTab("Registrations", registrationsPanel);
        tabs.addChangeListener(e -> refreshAll());
        add(tabs);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> logout());
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(logoutItem);
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void logout() {
        dispose();
        new LoginFrame(fm);
    }

    private void refreshAll() {
        refreshStudents();
        refreshCourses();
        refreshRegistrations();
        refreshStudentBox();
        refreshCourseBox();
    }

    private void setStatus(String text) {
        statusLabel.setText(text);
    }

    private void refreshStudents() {
        studentsModel.setRowCount(0);
        shownStudents.clear();
        for (Student student : admin.listStudents(fm)) {
            shownStudents.add(student);
            studentsModel.addRow(new Object[]{
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getLevel(),
                departmentName(student)
            });
        }
    }

    private String departmentName(Student student) {
        if (student.getDepartment() == null) {
            return "-";
        }
        return student.getDepartment().getDeptName();
    }

    private Student selectedStudent() {
        int row = studentsTable.getSelectedRow();
        if (row < 0 || row >= shownStudents.size()) {
            return null;
        }
        return shownStudents.get(row);
    }

    private void addStudent() {
        if (fm.departments.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "There is no department, and a Student needs a Department and a Program.",
                    "Add Student", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JComboBox<Integer> levelBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5, 6});
        JComboBox<Department> departmentBox = new JComboBox<>();
        JComboBox<Program> programBox = new JComboBox<>();
        for (Department department : fm.departments) {
            departmentBox.addItem(department);
        }
        fillPrograms(programBox, (Department) departmentBox.getSelectedItem());
        departmentBox.addActionListener(e -> fillPrograms(programBox, (Department) departmentBox.getSelectedItem()));

        JPanel form = form(
                new String[]{"ID:", "Name:", "Email:", "Password:", "Level:", "Department:", "Program:"},
                new Component[]{idField, nameField, emailField, passwordField, levelBox, departmentBox, programBox});

        if (JOptionPane.showConfirmDialog(this, form, "Add Student",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        Department department = (Department) departmentBox.getSelectedItem();
        Program program = (Program) programBox.getSelectedItem();
        if (department == null || program == null) {
            setStatus("Nothing added: pick a department and a program.");
            return;
        }

        Student student = new Student(
                idField.getText().trim(),
                nameField.getText().trim(),
                emailField.getText().trim(),
                new String(passwordField.getPassword()),
                (Integer) levelBox.getSelectedItem(),
                department,
                program);

        if (admin.addStudent(fm, student)) {
            setStatus("Added student " + student.getId() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: the ID is already used, or a field is empty.");
        }
    }

    private void editStudent() {
        Student student = selectedStudent();
        if (student == null) {
            setStatus("Select a student in the table first.");
            return;
        }

        JTextField nameField = new JTextField(student.getName());
        JComboBox<Integer> levelBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5, 6});
        levelBox.setSelectedItem(student.getLevel());

        JPanel form = form(new String[]{"ID:", "Name:", "Level:"},
                new Component[]{new JLabel(student.getId()), nameField, levelBox});
        JPanel content = new JPanel(new java.awt.BorderLayout(0, 8));
        content.add(new JLabel("updateStudent() changes the name and the level only."), java.awt.BorderLayout.NORTH);
        content.add(form, java.awt.BorderLayout.CENTER);

        if (JOptionPane.showConfirmDialog(this, content, "Edit Student",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        if (admin.updateStudent(fm, student.getId(), nameField.getText(), (Integer) levelBox.getSelectedItem())) {
            setStatus("Updated student " + student.getId() + ".");
            refreshStudents();
        } else {
            setStatus("Nothing updated: the name or the level is not valid.");
        }
    }

    private void deleteStudent() {
        Student student = selectedStudent();
        if (student == null) {
            setStatus("Select a student in the table first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete student " + student.getId() + " - " + student.getName() + "?",
                "Delete Student", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (admin.deleteStudent(fm, student.getId())) {
            setStatus("Deleted student " + student.getId() + ".");
            refreshAll();
        } else {
            setStatus("Nothing deleted: no student has that ID.");
        }
    }

    private void searchStudent() {
        Student student = admin.searchStudent(fm, studentSearchField.getText());
        if (student == null) {
            setStatus("No student matches that ID or name.");
            return;
        }
        selectStudentRow(student.getId());
        setStatus("Found " + student.getId() + " - " + student.getName() + ".");
    }

    private void selectStudentRow(String id) {
        for (int i = 0; i < shownStudents.size(); i++) {
            if (shownStudents.get(i).getId().equalsIgnoreCase(id)) {
                studentsTable.setRowSelectionInterval(i, i);
                studentsTable.scrollRectToVisible(studentsTable.getCellRect(i, 0, true));
                return;
            }
        }
    }

    private void fillPrograms(JComboBox<Program> box, Department department) {
        box.removeAllItems();
        if (department == null) {
            return;
        }
        for (Program program : department.getPrograms()) {
            box.addItem(program);
        }
    }

    private void refreshCourses() {
        coursesModel.setRowCount(0);
        shownCourses.clear();
        for (Course course : admin.listCourses(fm)) {
            shownCourses.add(course);
            coursesModel.addRow(new Object[]{
                course.getCourseCode(),
                course.getCourseTitle(),
                course.getCourseCapacity(),
                course.getRegistrations().size()
            });
        }
    }

    private Course selectedCourse() {
        int row = coursesTable.getSelectedRow();
        if (row < 0 || row >= shownCourses.size()) {
            return null;
        }
        return shownCourses.get(row);
    }

    private void addCourse() {
        JTextField codeField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField capacityField = new JTextField();

        JPanel form = form(new String[]{"Code:", "Title:", "Capacity:"},
                new Component[]{codeField, titleField, capacityField});

        if (JOptionPane.showConfirmDialog(this, form, "Add Course",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capacityField.getText().trim());
        } catch (NumberFormatException ex) {
            setStatus("Nothing added: the capacity must be a whole number.");
            return;
        }

        Course course = new Course(codeField.getText().trim(), titleField.getText().trim(), capacity);
        if (admin.addCourse(fm, course)) {
            setStatus("Added course " + course.getCourseCode() + ".");
            refreshAll();
        } else {
            setStatus("Nothing added: the code is already used, or a field is empty, or the capacity is 0.");
        }
    }

    private void editCourse() {
        Course course = selectedCourse();
        if (course == null) {
            setStatus("Select a course in the table first.");
            return;
        }

        JTextField titleField = new JTextField(course.getCourseTitle());
        JTextField capacityField = new JTextField(String.valueOf(course.getCourseCapacity()));

        JPanel form = form(new String[]{"Code:", "Title:", "Capacity:"},
                new Component[]{new JLabel(course.getCourseCode()), titleField, capacityField});
        JPanel content = new JPanel(new java.awt.BorderLayout(0, 8));
        content.add(new JLabel("updateCourse() changes the title and the capacity only."), java.awt.BorderLayout.NORTH);
        content.add(form, java.awt.BorderLayout.CENTER);

        if (JOptionPane.showConfirmDialog(this, content, "Edit Course",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            return;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capacityField.getText().trim());
        } catch (NumberFormatException ex) {
            setStatus("Nothing updated: the capacity must be a whole number.");
            return;
        }

        if (admin.updateCourse(fm, course.getCourseCode(), titleField.getText(), capacity)) {
            setStatus("Updated course " + course.getCourseCode() + ".");
            refreshCourses();
        } else {
            setStatus("Nothing updated: the title is empty or the capacity is 0.");
        }
    }

    private void deleteCourse() {
        Course course = selectedCourse();
        if (course == null) {
            setStatus("Select a course in the table first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete course " + course.getCourseCode() + " - " + course.getCourseTitle() + "?",
                "Delete Course", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (admin.deleteCourse(fm, course)) {
            setStatus("Deleted course " + course.getCourseCode() + ".");
            refreshAll();
        } else {
            setStatus("Nothing deleted: the course still has registrations.");
        }
    }

    private void searchCourse() {
        Course course = admin.searchCourse(fm, courseSearchField.getText());
        if (course == null) {
            setStatus("No course has that code.");
            return;
        }
        selectCourseRow(course.getCourseCode());
        setStatus("Found " + course.getCourseCode() + " - " + course.getCourseTitle() + ".");
    }

    private void selectCourseRow(String code) {
        for (int i = 0; i < shownCourses.size(); i++) {
            if (shownCourses.get(i).getCourseCode().equalsIgnoreCase(code)) {
                coursesTable.setRowSelectionInterval(i, i);
                coursesTable.scrollRectToVisible(coursesTable.getCellRect(i, 0, true));
                return;
            }
        }
    }

    private void refreshStudentBox() {
        studentBox.removeAllItems();
        for (Student student : admin.listStudents(fm)) {
            studentBox.addItem(student);
        }
    }

    private void refreshCourseBox() {
        courseBox.removeAllItems();
        for (Course course : admin.listCourses(fm)) {
            courseBox.addItem(course);
        }
    }

    private void refreshRegistrations() {
        registrationsModel.setRowCount(0);
        for (Registration registration : fm.registrations) {
            if (registration == null) {
                continue;
            }
            registrationsModel.addRow(new Object[]{
                registration.getStudent() == null ? "-" : registration.getStudent().toString(),
                registration.getCourse() == null ? "-" : registration.getCourse().toString(),
                gradeText(registration.getGrade())
            });
        }
    }

    private String gradeText(double grade) {
        if (grade < 0) {
            return "Not graded";
        }
        return String.valueOf(grade);
    }

    private void register() {
        Student student = (Student) studentBox.getSelectedItem();
        Course course = (Course) courseBox.getSelectedItem();
        if (student == null || course == null) {
            setStatus("Pick a student and a course first.");
            return;
        }

        if (admin.registerStudent(fm, student, course)) {
            setStatus("Registered " + student.getName() + " in " + course.getCourseCode() + ".");
        } else {
            setStatus("Not registered: " + whyNotRegistered(student, course));
        }
        refreshRegistrations();
        refreshCourses();
    }

    // registerStudent only returns false, so the same two checks are used to name the reason.
    private String whyNotRegistered(Student student, Course course) {
        for (Registration registration : student.getRegistrations()) {
            if (registration.getCourse() != null
                    && registration.getCourse().getCourseCode().equalsIgnoreCase(course.getCourseCode())) {
                return "the student is already registered in this course.";
            }
        }
        if (!course.checkCapacity()) {
            return "the course is full (" + course.getCourseCapacity() + " places).";
        }
        if (!course.checkPrerequisites(student)) {
            return "the student has not passed the prerequisites.";
        }
        return "the domain method refused it.";
    }

    private void removeCourse() {
        Student student = (Student) studentBox.getSelectedItem();
        Course course = (Course) courseBox.getSelectedItem();
        if (student == null || course == null) {
            setStatus("Pick a student and a course first.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Remove " + course.getCourseCode() + " from " + student.getName() + "?",
                "Remove Course", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        if (admin.removeCourseFromStudent(fm, student, course)) {
            setStatus("Removed " + course.getCourseCode() + " from " + student.getName() + ".");
        } else {
            setStatus("Not removed: the student is not registered in that course.");
        }
        refreshRegistrations();
        refreshCourses();
    }

    private JPanel form(String[] labels, Component[] inputs) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 6));
        for (int i = 0; i < labels.length; i++) {
            panel.add(new JLabel(labels[i]));
            panel.add(inputs[i]);
        }
        return panel;
    }

    private static DefaultTableModel readOnlyModel(Object[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }
}
