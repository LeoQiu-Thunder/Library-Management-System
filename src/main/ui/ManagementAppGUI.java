package ui;

import javax.swing.JFrame;

public class ManagementAppGUI {

    private JFrame frame;

    public ManagementAppGUI() {
        Initialize();
    }

    public void Initialize(){
        this.frame = new JFrame();
        this.frame.setTitle("");
        this.frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.frame.setSize(500, 400);
        this.frame.setResizable(false);
        this.frame.setVisible(true);
    }
}
