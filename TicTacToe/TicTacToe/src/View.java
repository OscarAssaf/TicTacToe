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
    private boolean isPlayerX;
    

    public View(int rows, int cols, Controller controller, int playerI) {
        this.isPlayerX = isPlayerX;

       
        frame = new JFrame("Tic-Tac-Toe - Player " + (playerI + 1));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        
        panel = new JPanel(new GridLayout(rows, cols));
        buttons = new JButton[rows][cols];

       
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                final int _r = r;
                final int _c = c;

                buttons[r][c] = new JButton("");
                buttons[r][c].setPreferredSize(new Dimension(100, 100));

               
                buttons[r][c].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        controller.handleButtonClick(_r, _c, View.this);  // Pass the current view
                    }
                });

                panel.add(buttons[r][c]);
            }
        }

       
        frame.add(panel, BorderLayout.CENTER);

        
        frame.pack();
        frame.setVisible(true);
    }

    
    public void updateButton(int row, int col, String text) {
        buttons[row][col].setText(text);
    }

    
    public void enableButtons(boolean enable) {
        for (int r = 0; r < buttons.length; r++) {
            for (int c = 0; c < buttons[r].length; c++) {
                buttons[r][c].setEnabled(enable);
            }
        }
    }
}
