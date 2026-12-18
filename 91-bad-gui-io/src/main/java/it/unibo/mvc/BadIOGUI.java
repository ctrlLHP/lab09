package it.unibo.mvc;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.Border;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * This class is a simple application that writes a random number on a file.
 *
 * <p>
 * This application does not exploit the model-view-controller pattern, and as
 * such is just to be used to learn the basics, not as a template for your
 * applications.
 */
public class BadIOGUI {

    private static final String TITLE = "A very simple GUI application";
    private static final String PATH = System.getProperty("user.home")
        + File.separator
        + BadIOGUI.class.getSimpleName() + ".txt";
    private static final int PROPORTION = 5;
    private final Random randomGenerator = new Random();    
    private final JFrame frame = new JFrame(TITLE);


    /**
     * Creates a new BadIOGUI.
     */
    public BadIOGUI() {
        final JPanel canvas = new JPanel();
        canvas.setLayout(new BorderLayout());
        final JButton write = new JButton("Write on file");
        canvas.add(write, BorderLayout.CENTER);
        frame.setContentPane(canvas);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        /*
         * Handlers
         */
        write.addActionListener(
            new ActionListener() {
                @Override
                public void actionPerformed(final ActionEvent ignored) {
                    /*
                     * This would be VERY BAD in a real application.
                     *
                     * This makes the Event Dispatch Thread (EDT) work on an I/O
                     * operation. I/O operations may take a long time, during which
                     * your UI becomes completely unresponsive.
                     */
                    try (PrintStream ps = new PrintStream(PATH, StandardCharsets.UTF_8)) {
                        ps.print(randomGenerator.nextInt());
                    } catch (final IOException e) {
                        JOptionPane.showMessageDialog(frame, e, "Error", JOptionPane.ERROR_MESSAGE);
                        e.printStackTrace(); // NOPMD: allowed as this is just an exercise
                    }
                }
            }
        );
        //     ### Ex 01.01
        // 1. Create a new JPanel
        // 2. Use an horizontal BoxLayout as layout
        // 3. Set the new JPanel as the only content of the center of the current BorderLayout
        // 4. Add the "write" JButton to the new panel
        // 5. Test your application: it should appear similar, but the button will get smaller
        // 6. In ``display()``, use JFrame.pack() to resize the frame to the minimum size prior to displaying
        final JPanel canvas2 = new JPanel();
        canvas2.setLayout(new BoxLayout(canvas2,BoxLayout.X_AXIS));
        canvas.remove(write);
        canvas.add(canvas2,BorderLayout.CENTER);
        canvas2.add(write);
        // ### Ex 01.02
        // 1. Create a new "Read" button
        // 2. Add it to the JPanel created in ``Ex 01.01``
        // 3. Test your application. Verify that you can see a new button, but it is useless
        // 4. Write a new ``ActionListener`` for the new button, in form of anonymous class, that prints a string on terminal (use ``System.out``) when the button is pressed.
        // 5. Test it
        // ### Ex 01.03
        // 1. Modify the ActionListener in such a way that it reads the content of
        //  the same file that is written when the button "write" is pressed,
        //  and prints its content on standard output

        // **Remember that:**   
        // * There are some _very handy_  methods in `java.nio.Files` (e.g. `[readAllLines](http://docs.oracle.com/javase/7/docs/api/java/nio/file/Files.html#readAllLines(java.nio.file.Path,%20java.nio.charset.Charset))`
        // * `PrintStream`s are probably the easiest way to write text on files

        JButton read = new JButton();
        canvas2.add(read);
        read.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                        final List<String> lines = Files.readAllLines(Path.of(PATH), StandardCharsets.UTF_8);
                        for (final String line : lines) {
                            System.out.println(line); // NOPMD: allowed as this is just an exercise
                        }
                    } catch (final IOException ex) {
                        JOptionPane.showMessageDialog(frame, e, "Error", JOptionPane.ERROR_MESSAGE);
                        ex.printStackTrace(); // NOPMD: allowed as this is just an exercise
                    }
            }
            
        });

    }

    private void display() {
        /*
         * Make the frame one fifth the resolution of the screen. This very method is
         * enough for a single screen setup. In case of multiple monitors, the
         * primary is selected. In order to deal coherently with multimonitor
         * setups, other facilities exist (see the Java documentation about this
         * issue). It is MUCH better than manually specify the size of a window
         * in pixel: it takes into account the current resolution.
         */
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        frame.setSize(sw / PROPORTION, sh / PROPORTION);
        /*
         * Instead of appearing at (0,0), upper left corner of the screen, this
         * flag makes the OS window manager take care of the default positioning
         * on screen. Results may vary, but it is generally the best choice.
         */
        frame.setLocationByPlatform(true);
        frame.pack();
        /*
         * OK, ready to push the frame onscreen
         */
        frame.setVisible(true);
    }

    /**
     * Launches the application.
     */
    public static void main() {
       new BadIOGUI().display();
    }
}
