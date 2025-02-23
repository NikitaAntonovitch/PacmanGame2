import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class TAdapter extends KeyAdapter {
    Model owner;
    public TAdapter(Model owner) { // connect class Model and TAdapter
        this.owner = owner;
    }

    public void keyPressed (KeyEvent e) {
        int key = e.getKeyCode();
        if (owner.inGame) { // game mode
            if (key == KeyEvent.VK_LEFT) {
                owner.req_dx = -1;
                owner.req_dy = 0;
            } else
            if (key == KeyEvent.VK_RIGHT) {
                owner.req_dx = +1;
                owner.req_dy = 0;
            } else
            if (key == KeyEvent.VK_UP) {
                owner.req_dx = 0;
                owner.req_dy = -1;
            } else
            if (key == KeyEvent.VK_DOWN) {
                owner.req_dx = 0;
                owner.req_dy = +1;
            } else
            if (key == KeyEvent.VK_ESCAPE && owner.timer.isRunning()) {
                owner.inGame = false;
            }
        } else { // starting mode
//            if (key == KeyEvent.VK_1) {
//                owner.shGameLevel = 1;
//            }
//            if (key == KeyEvent.VK_2) {
//                owner.shGameLevel = 2;
//            }
            if ((owner.shGameLevel != 0) && key == KeyEvent.VK_SPACE) {
                owner.inGame = true;
                owner.initGame();
            }
//            if (key == KeyEvent.VK_L) {
//                owner.showLeadersDlg();
//            }
        }

    }
}