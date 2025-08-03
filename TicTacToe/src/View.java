import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;




public class View {
    private JFrame frame;
    private JPanel panel;
    private JButton[][] buttons;
    private Controller controller;  
    private boolean isPlayerX;
    

    public View(int rows, int cols, Controller controller, int playerI) {
        this.controller = controller;

        //set up the main frame
        frame = new JFrame("Tic-Tac-Toe - Player " + (playerI + 1));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Set up the panel with a GridLayout for the buttons
        panel = new JPanel(new GridLayout(rows, cols));
        buttons = new JButton[rows][cols];

        // create buttons and add them to the panel
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                final int _r = r;
                final int _c = c;

                buttons[r][c] = new JButton("");
                buttons[r][c].setPreferredSize(new Dimension(100, 100));

                //    action listener to handle button clicks
                buttons[r][c].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        controller.handleButtonClick(_r, _c, View.this);  // Pass the current view
                    }
                });

                panel.add(buttons[r][c]);
            }
        }

        // Add the panel to the frame
        frame.add(panel, BorderLayout.CENTER);

        // Set up the frame size and make it visible
        frame.pack();
        frame.setVisible(true);
    }

    // update a buttons label when a move is made
    public void updateButton(int row, int col, String text) {
        buttons[row][col].setText(text);
    }

    // Enable/Disable buttons
    public void enableButtons(boolean enable) {
        for (int r = 0; r < buttons.length; r++) {
            for (int c = 0; c < buttons[r].length; c++) {
                buttons[r][c].setEnabled(enable);
            }
        }
    }
}
