import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class QuizApplication extends Frame implements ActionListener {

    Label title, question, timer, result;
    CheckboxGroup options;
    Checkbox[] choices = new Checkbox[4];
    Button next, finish, quit;

    String[][] questions = {
        {"Which language is platform independent?", "C", "Java", "HTML", "CSS"},
        {"Which keyword is used for inheritance?", "this", "super", "extends", "new"},
        {"Which method starts Java execution?", "run()", "start()", "main()", "execute()"},
        {"Which collection does not allow duplicates?", "List", "Set", "Map", "ArrayList"},
        {"Which keyword creates an object?", "class", "new", "object", "create"}
    };

    int[] answers = {1, 2, 2, 1, 1};

    int current = 0;
    int score = 0;
    int time = 10;

    Timer clock;

    Color bg = new Color(24, 26, 32);
    Color panel = new Color(35, 38, 48);
    Color accent = new Color(90, 170, 255);
    Color text = new Color(240, 240, 245);
    Color green = new Color(80, 220, 150);
    Color red = new Color(255, 100, 100);

    Font titleFont = new Font("SansSerif", Font.BOLD, 26);
    Font questionFont = new Font("SansSerif", Font.BOLD, 18);
    Font normalFont = new Font("SansSerif", Font.PLAIN, 16);
    Font buttonFont = new Font("SansSerif", Font.BOLD, 14);

    QuizApplication() {

        setTitle("QuizMaster");
        setSize(650, 500);
        setBackground(bg);
        setLayout(new BorderLayout(15, 15));

        title = new Label("QUIZMASTER", Label.CENTER);
        title.setFont(titleFont);
        title.setForeground(accent);

        question = new Label("", Label.CENTER);
        question.setFont(questionFont);
        question.setForeground(text);

        timer = new Label("TIME: 10", Label.CENTER);
        timer.setFont(new Font("SansSerif", Font.BOLD, 16));
        timer.setForeground(red);

        result = new Label("", Label.CENTER);
        result.setFont(new Font("SansSerif", Font.BOLD, 24));
        result.setForeground(green);

        options = new CheckboxGroup();

        Panel optionPanel = new Panel(new GridLayout(4, 1, 10, 10));
        optionPanel.setBackground(panel);

        for (int i = 0; i < 4; i++) {
            choices[i] = new Checkbox("", options, false);
            choices[i].setFont(normalFont);
            choices[i].setForeground(text);
            choices[i].setBackground(panel);
            optionPanel.add(choices[i]);
        }

        next = new Button("NEXT →");
        finish = new Button("FINISH");
        quit = new Button("QUIT");

        styleButton(next, accent);
        styleButton(finish, green);
        styleButton(quit, red);

        Panel buttons = new Panel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttons.setBackground(bg);

        buttons.add(next);
        buttons.add(finish);
        buttons.add(quit);

        Panel header = new Panel(new BorderLayout());
        header.setBackground(bg);
        header.add(title, BorderLayout.NORTH);
        header.add(question, BorderLayout.CENTER);
        header.add(timer, BorderLayout.SOUTH);

        Panel bottom = new Panel(new BorderLayout());
        bottom.setBackground(bg);
        bottom.add(result, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
        add(optionPanel, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        next.addActionListener(this);
        finish.addActionListener(this);
        quit.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        loadQuestion();
        setVisible(true);
    }

    void styleButton(Button b, Color c) {
        b.setFont(buttonFont);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
    }

    void loadQuestion() {

        if (current >= questions.length) {
            showResult();
            return;
        }

        question.setText(
            "Q" + (current + 1) + "  •  " + questions[current][0]
        );

        for (int i = 0; i < 4; i++) {
            choices[i].setLabel(
                (char)('A' + i) + "   " + questions[current][i + 1]
            );
            choices[i].setVisible(true);
        }

        options.setSelectedCheckbox(null);

        result.setText("");

        time = 10;
        timer.setText("TIME: 10");

        if (clock != null)
            clock.cancel();

        clock = new Timer();

        clock.scheduleAtFixedRate(new TimerTask() {
            public void run() {

                time--;
                timer.setText("TIME: " + time);

                if (time <= 0) {
                    clock.cancel();
                    nextQuestion();
                }
            }
        }, 1000, 1000);
    }

    void nextQuestion() {

        if (current >= questions.length)
            return;

        Checkbox selected = options.getSelectedCheckbox();

        if (selected != null) {

            for (int i = 0; i < 4; i++) {

                if (selected == choices[i] &&
                    i == answers[current]) {

                    score++;
                }
            }
        }

        current++;
        loadQuestion();
    }

    void showResult() {

        if (clock != null)
            clock.cancel();

        question.setText("🎉 QUIZ COMPLETED");

        result.setText(
            "FINAL SCORE   " + score + " / " + questions.length
        );

        result.setFont(new Font("SansSerif", Font.BOLD, 28));
        result.setForeground(green);

        for (Checkbox c : choices)
            c.setVisible(false);

        next.setEnabled(false);
        finish.setEnabled(false);

        timer.setText("");

        validate();
        repaint();
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == next)
            nextQuestion();

        if (e.getSource() == finish) {
            current = questions.length;
            showResult();
        }

        if (e.getSource() == quit)
            System.exit(0);
    }

    public static void main(String[] args) {
        new QuizApplication();
    }
}