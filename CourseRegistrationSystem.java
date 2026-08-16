import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class CourseRegistrationSystem extends Frame implements ActionListener {

    TextField studentId, studentName;
    Choice courses;
    TextArea output;

    Button register, drop, list, myCourses, clear, quit;

    ArrayList<String> courseList = new ArrayList<>();
    ArrayList<String> registeredCourses = new ArrayList<>();

    Color bg = new Color(18, 22, 30);
    Color panel = new Color(28, 34, 45);
    Color accent = new Color(75, 180, 255);
    Color text = new Color(235, 240, 245);
    Color green = new Color(75, 210, 145);
    Color red = new Color(245, 90, 100);
    Color gold = new Color(255, 190, 80);

    Font titleFont = new Font("SansSerif", Font.BOLD, 26);
    Font normalFont = new Font("SansSerif", Font.PLAIN, 15);
    Font buttonFont = new Font("SansSerif", Font.BOLD, 12);

    CourseRegistrationSystem() {

        setTitle("Student Course Registration");
        setSize(650, 520);
        setBackground(bg);
        setLayout(new BorderLayout(15, 15));

        courseList.add("CS101 - Java Programming");
        courseList.add("CS102 - Data Structures");
        courseList.add("CS103 - Database Management");
        courseList.add("CS104 - Computer Networks");
        courseList.add("CS105 - Operating Systems");

        Label title = new Label(
            "COURSE REGISTRATION SYSTEM",
            Label.CENTER
        );

        title.setFont(titleFont);
        title.setForeground(accent);

        Label subtitle = new Label(
            "Student Portal • Course Management",
            Label.CENTER
        );

        subtitle.setFont(normalFont);
        subtitle.setForeground(text);

        Panel header = new Panel(new GridLayout(2, 1));
        header.setBackground(bg);
        header.add(title);
        header.add(subtitle);

        studentId = new TextField();
        studentName = new TextField();

        studentId.setFont(normalFont);
        studentName.setFont(normalFont);

        courses = new Choice();
        courses.setFont(normalFont);

        for (String c : courseList)
            courses.add(c);

        Label idLabel = new Label("STUDENT ID");
        Label nameLabel = new Label("STUDENT NAME");
        Label courseLabel = new Label("SELECT COURSE");

        idLabel.setForeground(text);
        nameLabel.setForeground(text);
        courseLabel.setForeground(text);

        Panel input = new Panel(new GridLayout(3, 2, 10, 10));
        input.setBackground(bg);

        input.add(idLabel);
        input.add(studentId);

        input.add(nameLabel);
        input.add(studentName);

        input.add(courseLabel);
        input.add(courses);

        register = new Button("REGISTER");
        drop = new Button("DROP");
        list = new Button("COURSES");
        myCourses = new Button("MY COURSES");
        clear = new Button("CLEAR");
        quit = new Button("QUIT");

        styleButton(register, accent);
        styleButton(drop, red);
        styleButton(list, accent);
        styleButton(myCourses, green);
        styleButton(clear, panel);
        styleButton(quit, red);

        Panel buttons = new Panel(
            new FlowLayout(FlowLayout.CENTER, 7, 8)
        );

        buttons.setBackground(bg);

        buttons.add(register);
        buttons.add(drop);
        buttons.add(list);
        buttons.add(myCourses);
        buttons.add(clear);
        buttons.add(quit);

        output = new TextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setBackground(panel);
        output.setForeground(text);

        output.setText(
            "WELCOME TO COURSE REGISTRATION\n\n" +
            "Enter your student details and select a course."
        );

        Panel content = new Panel(new BorderLayout(15, 15));
        content.setBackground(bg);

        content.add(input, BorderLayout.NORTH);
        content.add(output, BorderLayout.CENTER);

        Panel bottom = new Panel(new BorderLayout());
        bottom.setBackground(bg);
        bottom.add(buttons, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        register.addActionListener(this);
        drop.addActionListener(this);
        list.addActionListener(this);
        myCourses.addActionListener(this);
        clear.addActionListener(this);
        quit.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    void styleButton(Button b, Color c) {
        b.setFont(buttonFont);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
    }

    boolean validStudent() {

        if (studentId.getText().trim().isEmpty() ||
            studentName.getText().trim().isEmpty()) {

            output.setForeground(red);
            output.setText(
                "ERROR\n\nPlease enter Student ID and Student Name."
            );

            return false;
        }

        return true;
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == register) {

            if (!validStudent())
                return;

            String course = courses.getSelectedItem();

            if (registeredCourses.contains(course)) {

                output.setForeground(red);
                output.setText(
                    "REGISTRATION FAILED\n\n" +
                    "You are already registered for:\n" +
                    course
                );

            } else {

                registeredCourses.add(course);

                output.setForeground(green);
                output.setText(
                    "✓ REGISTRATION SUCCESSFUL\n\n" +
                    "Student ID   : " + studentId.getText() +
                    "\nStudent Name : " + studentName.getText() +
                    "\nCourse       : " + course +
                    "\n\nYour course has been registered."
                );
            }
        }

        if (e.getSource() == drop) {

            String course = courses.getSelectedItem();

            if (registeredCourses.remove(course)) {

                output.setForeground(green);
                output.setText(
                    "✓ COURSE DROPPED\n\n" +
                    "Course : " + course
                );

            } else {

                output.setForeground(red);
                output.setText(
                    "COURSE NOT REGISTERED\n\n" +
                    "You have not registered for:\n" +
                    course
                );
            }
        }

        if (e.getSource() == list) {

            output.setForeground(text);

            StringBuilder s = new StringBuilder();

            s.append("AVAILABLE COURSES\n");
            s.append("==============================\n\n");

            for (String c : courseList)
                s.append("• ").append(c).append("\n");

            output.setText(s.toString());
        }

        if (e.getSource() == myCourses) {

            output.setForeground(green);

            StringBuilder s = new StringBuilder();

            s.append("MY REGISTERED COURSES\n");
            s.append("==============================\n\n");

            if (registeredCourses.isEmpty()) {

                s.append("No courses registered yet.");

            } else {

                for (String c : registeredCourses)
                    s.append("✓ ").append(c).append("\n");
            }

            output.setText(s.toString());
        }

        if (e.getSource() == clear) {

            studentId.setText("");
            studentName.setText("");
            output.setForeground(text);

            output.setText(
                "FORM CLEARED\n\n" +
                "Enter your student details and select a course."
            );
        }

        if (e.getSource() == quit)
            System.exit(0);
    }

    public static void main(String[] args) {
        new CourseRegistrationSystem();
    }
}