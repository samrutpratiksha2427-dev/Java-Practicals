
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Parent class
abstract class Question {
    String question;
    String answer;

    Question(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    abstract boolean checkAnswer(String userAnswer);

    abstract String[] getOptions();
}

// MCQ class
class MCQ extends Question {
    String[] options;

    MCQ(String q, String[] options, String ans) {
        super(q, ans);
        this.options = options;
    }

    boolean checkAnswer(String userAnswer) {
        return answer.equalsIgnoreCase(userAnswer);
    }

    String[] getOptions() {
        return options;
    }
}

// True False class
class TrueFalse extends Question {

    TrueFalse(String q, String ans) {
        super(q, ans);
    }

    boolean checkAnswer(String userAnswer) {
        return answer.equalsIgnoreCase(userAnswer);
    }

    String[] getOptions() {
        return new String[]{"True", "False"};
    }
}

// Main class
public class OnlineExam extends JFrame implements ActionListener {

    Question[] questions;
    String[] userAnswers;

    int index = 0;
    int score = 0;

    JLabel title, questionLabel, questionNo;
    JLabel instruction;

    JPanel optionsPanel;
    JRadioButton[] options = new JRadioButton[4];
    ButtonGroup group;

    JButton previous, next, submit;

    JProgressBar progress;

    Color purple = new Color(80, 65, 180);
    Color background = new Color(242, 244, 250);

    OnlineExam() {

        questions = new Question[] {

            new MCQ("Which language is platform independent?",
                new String[]{"C", "Java", "C++", "Python"}, "Java"),

            new TrueFalse("Java supports inheritance.", "True"),

            new MCQ("Which keyword is used to create a class?",
                new String[]{"static", "class", "void", "public"}, "class"),

            new TrueFalse("Java is an object-oriented language.", "True"),

            new MCQ("Which method is the starting point of Java?",
                new String[]{"start()", "run()", "main()", "execute()"},
                "main()"),

            new TrueFalse("Java supports multiple inheritance through classes.",
                "False")
        };

        userAnswers = new String[questions.length];

        setTitle("Online Examination System");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(background);

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(purple);
        header.setLayout(new GridLayout(2, 1));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        title = new JLabel("ONLINE EXAMINATION SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        instruction = new JLabel("Java Programming Test | Total Questions: 6");
        instruction.setForeground(Color.WHITE);
        instruction.setFont(new Font("Arial", Font.PLAIN, 15));

        header.add(title);
        header.add(instruction);

        add(header, BorderLayout.NORTH);

        // CENTER PANEL
        JPanel center = new JPanel();
        center.setLayout(new BorderLayout(15, 20));
        center.setBackground(background);
        center.setBorder(BorderFactory.createEmptyBorder(20, 35, 20, 35));

        questionNo = new JLabel();
        questionNo.setFont(new Font("Arial", Font.BOLD, 16));
        questionNo.setForeground(purple);

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel questionPanel = new JPanel();
        questionPanel.setLayout(new GridLayout(2, 1, 5, 5));
        questionPanel.setBackground(Color.WHITE);
        questionPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20));

        questionPanel.add(questionNo);
        questionPanel.add(questionLabel);

        // OPTIONS PANEL
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(4, 1, 10, 10));
        optionsPanel.setBackground(background);

        group = new ButtonGroup();

        for (int i = 0; i < 4; i++) {

            options[i] = new JRadioButton();
            options[i].setFont(new Font("Arial", Font.PLAIN, 17));
            options[i].setBackground(Color.WHITE);
            options[i].setFocusPainted(false);
            options[i].setBorder(
                BorderFactory.createEmptyBorder(12, 15, 12, 15));

            group.add(options[i]);
            optionsPanel.add(options[i]);
        }

        JPanel content = new JPanel(new BorderLayout(15, 20));
        content.setBackground(background);

        content.add(questionPanel, BorderLayout.NORTH);
        content.add(optionsPanel, BorderLayout.CENTER);

        center.add(content, BorderLayout.CENTER);

        // PROGRESS BAR
        progress = new JProgressBar(0, questions.length);
        progress.setValue(1);
        progress.setStringPainted(true);
        progress.setString("Question 1 of 6");
        progress.setForeground(purple);
        progress.setBackground(Color.WHITE);

        center.add(progress, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);

        // BOTTOM BUTTON PANEL
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        bottom.setBackground(Color.WHITE);

        previous = new JButton("Previous");
        next = new JButton("Next");
        submit = new JButton("Submit Exam");

        previous.setFont(new Font("Arial", Font.BOLD, 14));
        next.setFont(new Font("Arial", Font.BOLD, 14));
        submit.setFont(new Font("Arial", Font.BOLD, 14));

        previous.setBackground(Color.LIGHT_GRAY);
        next.setBackground(purple);
        submit.setBackground(new Color(30, 150, 90));

        previous.setForeground(Color.BLACK);
        next.setForeground(Color.WHITE);
        submit.setForeground(Color.WHITE);

        previous.setFocusPainted(false);
        next.setFocusPainted(false);
        submit.setFocusPainted(false);

        bottom.add(previous);
        bottom.add(next);
        bottom.add(submit);

        add(bottom, BorderLayout.SOUTH);

        previous.addActionListener(this);
        next.addActionListener(this);
        submit.addActionListener(this);

        showQuestion();

        setVisible(true);
    }

    // Display question
    void showQuestion() {

        Question q = questions[index];

        questionNo.setText("QUESTION " + (index + 1));
        questionLabel.setText(q.question);

        group.clearSelection();

        String[] choices = q.getOptions();

        for (int i = 0; i < 4; i++) {

            if (i < choices.length) {
                options[i].setText(choices[i]);
                options[i].setVisible(true);

                if (choices[i].equals(userAnswers[index])) {
                    options[i].setSelected(true);
                }

            } else {
                options[i].setVisible(false);
            }
        }

        progress.setValue(index + 1);
        progress.setString("Question " + (index + 1)
                           + " of " + questions.length);

        previous.setEnabled(index > 0);

        next.setEnabled(index < questions.length - 1);

        revalidate();
        repaint();
    }

    // Save selected answer
    void saveAnswer() {

        userAnswers[index] = null;

        for (JRadioButton option : options) {

            if (option.isVisible() && option.isSelected()) {
                userAnswers[index] = option.getText();
                break;
            }
        }
    }

    // Button actions
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == next) {

            saveAnswer();
            index++;
            showQuestion();
        }

        else if (e.getSource() == previous) {

            saveAnswer();
            index--;
            showQuestion();
        }

        else if (e.getSource() == submit) {

            saveAnswer();

            try {

                for (int i = 0; i < questions.length; i++) {

                    if (userAnswers[i] == null) {
                        throw new Exception(
                            "Please answer all questions before submitting!");
                    }
                }

                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to submit the exam?",
                    "Confirm Submission",
                    JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    score = 0;

                    for (int i = 0; i < questions.length; i++) {

                        if (questions[i].checkAnswer(userAnswers[i])) {
                            score++;
                        }
                    }

                    JOptionPane.showMessageDialog(
                        this,
                        "EXAM COMPLETED!\n\n"
                        + "Total Questions: " + questions.length
                        + "\nCorrect Answers: " + score
                        + "\nWrong Answers: " + (questions.length - score)
                        + "\nFinal Score: " + score + "/" + questions.length,
                        "Exam Result",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    dispose();
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new OnlineExam());
    }
}
