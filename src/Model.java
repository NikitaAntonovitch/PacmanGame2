import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;

public class Model extends JPanel implements ActionListener {
    private Dimension d;
    private Font smallFont = new Font("Arial", Font.BOLD, 20); // font
    public boolean inGame = true;
    public short shGameLevel = 0;
    private boolean dying = false;

    private int BLOCK_SIZE = 40; // SIZE OF ONE block in the game
    private int N_bLOCKS = 15; // size of panel
    private int SCREEN_SIZE = BLOCK_SIZE * N_bLOCKS; // size of screen
    private int MAX_NUM_GHOSTS = 12;
    private int PACMAN_SPEED = 4;// old value = 10

    private int NUM_GHOSTS = 6;
    private int lives;
    public int score;
    private  int[] dx, dy; // position of the ghosts
    private int[] ghost_x, ghost_y, ghost_dx, ghost_dy, ghost_speed;// determine position of the ghosts

    private Image heart, ghost;
    private Image up, down, left, right;

    public int pacman_x, packman_y, pacmand_x, pacmand_y; // pacman position
    private int pacman_width, pacman_high;
    public int req_dx, req_dy;// those variables are controled, direction where pacman is going to go

    private int validSpeed[] = {8,8,8,8,8,8};//all possible speeds = 6 !!!
    private int maxSpeed = 6;//max allowed speed is 6 !!!
    private int currentSpeed = 3;
    private short[] screenData; // data for draw screen
    public Timer timer;// timer

    // level data
    // create first level

    public short levelData1[] = { // generate own level
            0b10011, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10110,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10010, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000,
            0b11001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000, 0b10000, 0b10100, 0b00000,
            0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b10001, 0b10000, 0b10000, 0b10100, 0b00000, 0b11001, 0b10000, 0b10010,
            0b10011, 0b11000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10010, 0b10000, 0b10000, 0b10000, 0b10000, 0b10110, 0b00000, 0b10001, 0b10100,
            0b10101, 0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10010, 0b10000, 0b10100,
            0b10001, 0b10010, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000, 0b11000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b00000, 0b10001, 0b11000, 0b10000, 0b10100, 0b00000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10110, 0b00000, 0b10101, 0b00000, 0b11001, 0b10000, 0b10010, 0b10100,
            0b11001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10010, 0b10000, 0b11110, 0b00000, 0b10001, 0b10000, 0b10100,
            0b00000, 0b11001, 0b10000, 0b11000, 0b10000, 0b10000, 0b10000, 0b11000, 0b10000, 0b10100, 0b00000, 0b00000, 0b10001, 0b10000, 0b10100,
            0b11111, 0b00000, 0b11101, 0b00000, 0b11001, 0b11000, 0b11100, 0b00000, 0b11001, 0b11000, 0b11010, 0b11010, 0b11000, 0b11000, 0b11100
    };

    public short levelData2[] = { // create second level
            0b10011, 0b11010, 0b11010, 0b11010, 0b11010, 0b11010, 0b10010, 0b11010, 0b11010, 0b11010, 0b10010, 0b10010, 0b10010, 0b10010, 0b10110,
            0b10101, 0b00000, 0b00000, 0b00000, 0b00000, 0b00000, 0b10101, 0b00000, 0b00000, 0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10100,
            0b10001, 0b10010, 0b10010, 0b10010, 0b10110, 0b00000, 0b10001, 0b11010, 0b10010, 0b10010, 0b10000, 0b10000, 0b10000, 0b10000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b10101, 0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b10101, 0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000,
            0b11001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10010, 0b11000, 0b10010, 0b10000, 0b10000, 0b10000, 0b11000, 0b10000, 0b10100, 0b00000,
            0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b10001, 0b10000, 0b10000, 0b10100, 0b00000, 0b11001, 0b10000, 0b10010,
            0b10011, 0b11000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10110, 0b00000, 0b10000, 0b10000, 0b10000, 0b10110, 0b00000, 0b10001, 0b10100,
            0b10101, 0b00000, 0b10001, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10010, 0b10000, 0b10100,
            0b10001, 0b10010, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000, 0b11000, 0b10000, 0b10000, 0b10000, 0b10000, 0b11000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10100, 0b00000, 0b00000, 0b10001, 0b11000, 0b10000, 0b10100, 0b00000, 0b10100,
            0b10001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10110, 0b00000, 0b10101, 0b00000, 0b11001, 0b10000, 0b10010, 0b10100,
            0b11001, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10000, 0b10010, 0b10000, 0b11110, 0b00000, 0b10001, 0b10000, 0b10100,
            0b00000, 0b11001, 0b10000, 0b11000, 0b10000, 0b10000, 0b10000, 0b11000, 0b10000, 0b10100, 0b00000, 0b00000, 0b10001, 0b10000, 0b10100,
            0b11111, 0b00000, 0b11101, 0b00000, 0b11001, 0b11000, 0b11100, 0b00000, 0b11001, 0b11000, 0b11010, 0b11010, 0b11000, 0b11000, 0b11100
    };

    // 0 = blue block
    // 16 = white dots   = 0b1xxxx
    // 1 = left border   = 0b1xxx1
    // 2 = top border    = 0b1xx1x
    // 4 = right border  = 0b1x1xx
    // 8 = bottom border = 0b11xxx

    public Model(short iGameLevel) { // constructor
        shGameLevel = iGameLevel;
        loadImages();
        initVariables();
        addKeyListener(new TAdapter(this)); // controller of push buttons

        setFocusable(true); // set focus on the window
        initGame();
    }

    private void loadImages () {
        down = new ImageIcon("pacman_LEFT.png").getImage(); // image for pacman when it goes down
        up = new ImageIcon("pacman_RIGHT.png").getImage();
        left = new ImageIcon("pacman_LEFT.png").getImage();
        right = new ImageIcon("pacman_RIGHT.png").getImage();
        ghost = new ImageIcon("ghost.jpg").getImage();
        heart = new ImageIcon("heart.jpg").getImage();
    }
    public void drawScore(Graphics2D g2d) {
        // Determine the font size based on the score
        int fontSize = 20 + (score / 100);  // Increases font size by 1 for every additional 100 points
        if (fontSize > 40) fontSize = 40;  // Set a max font size limit

        // Set the dynamic font
        Font dynamicFont = new Font("Arial", Font.BOLD, fontSize);
        g2d.setFont(dynamicFont);

        // Set the text color
        g2d.setColor(Color.BLUE);

        // Draw the text
        String s = "Score: " + score;
        g2d.drawString(s, SCREEN_SIZE / 2 + 96, SCREEN_SIZE + 16);

        for (int i = 0; i < lives; i++) {
            g2d.drawImage(heart, i *30+10, SCREEN_SIZE + 1, 40, 40 , this);
        }
    }

    private void initVariables() {
        screenData = new short[N_bLOCKS * N_bLOCKS];
        d = new Dimension(600, 600); // size
        ghost_x = new int[MAX_NUM_GHOSTS];
        ghost_dx = new int[MAX_NUM_GHOSTS];
        ghost_y = new int[MAX_NUM_GHOSTS];
        ghost_dy = new int[MAX_NUM_GHOSTS];
        ghost_speed = new int[MAX_NUM_GHOSTS];
        dx = new int[MAX_NUM_GHOSTS];
        dy = new int[MAX_NUM_GHOSTS];

        pacman_width = 40;
        pacman_high = 40;

        pacman_x = 0;//initial pacman coordinates
        packman_y = 120;

        timer = new Timer(100, this); // how often image are redrawn
        timer.restart();
    }

    public void initGame() {
        lives = 3; // initialize variables
        score = 0;
        if (initLevel() != 0) {
            runGhosts();
        }
    }


    private int initLevel(){ // choose level
        switch (shGameLevel) {
            case 1:
                for (int i =0; i< N_bLOCKS * N_bLOCKS; i++) {
                    screenData[i] = levelData1[i];//check the level of the game entered by user and load corresponding map of the game
                    // write text: level 1
                }
                break;
            case 2:
                for (int i =0; i< N_bLOCKS * N_bLOCKS; i++) { // add second level
                    screenData[i] = levelData2[i];//check the level2 of the game entered by user and load corresponding map of the game
                    // write text: level 2
                }
                break;
            default:
                shGameLevel = 0;
        }
        return shGameLevel;
    }

    private void drawPacman (Graphics g2d) { // game
        if (req_dx == -1){
            g2d.drawImage(left, pacman_x, packman_y, pacman_width, pacman_high, this);
        } else if (req_dx == 1) {
            g2d.drawImage(right, pacman_x, packman_y, pacman_width, pacman_high, this);
        } else if (req_dy == -1) {
            g2d.drawImage(up, pacman_x, packman_y, pacman_width, pacman_high, this);
        } else {
            g2d.drawImage(down, pacman_x, packman_y, pacman_width, pacman_high, this);
        }
    }

    public void moveGhost(Graphics2D g2d) { // this function manage of moving ghost by level map
        int pos;
        int count;
        for (int i = 0; i < NUM_GHOSTS; i++) {
            if (ghost_x[i] % BLOCK_SIZE == 0 && ghost_y[i] % BLOCK_SIZE == 0) {
                pos = ghost_x[i] / BLOCK_SIZE + N_bLOCKS * (int) (ghost_y[i] / BLOCK_SIZE);

                // border information
                count = 0;
                if ((screenData[pos] & 1) == 0 && ghost_dx[i] != 1) { // left border
                    dx[count] = -1;
                    dy[count] = 0;
                    count++;
                }
                if ((screenData[pos] & 2) == 0 && ghost_dy[i] != 1) { // top border
                    dx[count] = 0;
                    dy[count] = -1;
                    count++;
                }
                if ((screenData[pos] & 4) == 0 && ghost_dx[i] != -1) { // right border
                    dx[count] = 1;
                    dy[count] = 0;
                    count++;
                }
                if ((screenData[pos] & 8) == 0 && ghost_dy[i] != -1) { // low border
                    dx[count] = 0;
                    dy[count] = 1;
                    count++;
                }

                if (count == 0) {
                    if ((screenData[pos] & 15) == 15) {
                        ghost_dy[i] = 0;
                        ghost_dx[i] = 0;
                    } else {
                        ghost_dy[i] = -ghost_dy[i];
                        ghost_dx[i] = -ghost_dx[i];
                    }
                } else {
                    count = (int) (Math.random() * count);

                    if (count > 3) {
                        count = 3;
                    }

                    ghost_dx[i] = dx[count];
                    ghost_dy[i] = dy[count];
                }
            }

            ghost_x[i] = ghost_x[i] + (ghost_dx[i] * ghost_speed[i]);
            ghost_y[i] = ghost_y[i] + (ghost_dy[i] * ghost_speed[i]);
            g2d.drawImage(ghost, ghost_x[i] + 1, ghost_y[i] + 1, 40, 40, this); // draw ghost

            if (pacman_x > (ghost_x[i] -12) && pacman_x < (ghost_x[i] + 12)
                    && packman_y > (ghost_y[i] -12) && packman_y < (ghost_y[i] + 12)
                    && inGame) {
                dying = true;
            }
        }
    }
    private void playGame (Graphics2D g2d) { // game
        if (dying) {
            death();
        } else {
            movePacman();
            drawPacman(g2d);
            moveGhost(g2d); // move ghost
            checkMaze();
        }
    }

    public void movePacman() { // realize pacman move // pacman can not move to blue border // this function manage of moving ghost by level map
        int pos;
        short ch;

        if (pacman_x % BLOCK_SIZE == 0 && packman_y % BLOCK_SIZE == 0) {
            pos = (pacman_x / BLOCK_SIZE) + N_bLOCKS * (packman_y / BLOCK_SIZE);
            ch = screenData[pos];

            // Check if the position contains a white dot
            if (inGame && ((ch & 16) != 0) && ((ch & 32) == 0)) {
                // Remove the dot by clearing the 16 bit and increase the score
                //screenData[pos] = (short)(ch & -16); // delete ball from sell
                score++; // work incorrectly G
                screenData[pos] = (short)(screenData[pos] + (short)32);
            }

            // Check the proposed direction for walls
            if (req_dx == -1 && (ch & 1) == 0 && pacman_x > 0) { // Check left
                pacmand_x = req_dx;
                pacmand_y = 0;
            } else if (req_dx == 1 && (ch & 4) == 0 && pacman_x < SCREEN_SIZE - BLOCK_SIZE) { // Check right
                pacmand_x = req_dx;
                pacmand_y = 0;
            } else if (req_dy == -1 && (ch & 2) == 0 && packman_y > 0) { // Check up
                pacmand_x = 0;
                pacmand_y = req_dy;
            } else if (req_dy == 1 && (ch & 8) == 0 && packman_y < SCREEN_SIZE - BLOCK_SIZE) { // Check down
                pacmand_x = 0;
                pacmand_y = req_dy;
            } else {
                pacmand_x = 0;
                pacmand_y = 0;
            }
        }

        // Change coordinates
        pacman_x += PACMAN_SPEED * pacmand_x;
        packman_y += PACMAN_SPEED * pacmand_y;
    }

    public void checkMaze() {
        int i = 0;
        boolean finished = true;

        while(i < N_bLOCKS * N_bLOCKS && finished) {
            if ((screenData[i] & 48) != 0) {
                finished = false;
            }
            i++;
        }

        if (finished) {
            score = 50;
            if (NUM_GHOSTS < MAX_NUM_GHOSTS) {
                NUM_GHOSTS++;
            }

            if (currentSpeed < maxSpeed) {
                currentSpeed++;
            }
        }
    }

    public void death() {
        lives--;
        if (lives == 0) {
            inGame = false;
        }
        runGhosts();
    }
    private void runGhosts() { // define position of the ghost
        int random;

        for (int i = 0; i < NUM_GHOSTS; i++) {
            ghost_y[i] = 4 * BLOCK_SIZE;
            ghost_x[i] = 4 * BLOCK_SIZE;
            //ghost_dx = dx; Nikita
            ghost_dy[i] = 0;
            //dx[i] = -dx; Nikita
            random = (int) (Math.random() * currentSpeed + 1);

            if ((random > currentSpeed) || (random < 0))  {
                random = maxSpeed-1;//it should not exceed max speed
            }
            ghost_speed[i] = validSpeed[random];
        }


        pacman_x = 7 * BLOCK_SIZE;
        packman_y = 11 * BLOCK_SIZE;
        pacmand_x = 0;
        pacmand_y = 0;

        req_dx = 0;
        req_dy = 0;
        dying = false;
    }

    public void drawMaze(Graphics2D g2d) {
        short i = 0;
        int x, y;

        for (y = 0; y < SCREEN_SIZE; y += BLOCK_SIZE) {
            for (x = 0; x < SCREEN_SIZE; x += BLOCK_SIZE) {
                g2d.setColor(Color.BLUE);
                g2d.setStroke(new BasicStroke(5)); // create line it has gage 5

                if ((screenData[i] == 0)) { // blue
                    g2d.fillRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
                    g2d.setColor(Color.BLUE);
                }

                if ((screenData[i] & 16) != 0) { // white dot
                    if ((screenData[i] & 32) == 0){
                        g2d.setColor(Color.WHITE);//still not eaten
                        g2d.fillOval(x + 14, y + 14, 9, 9);
                    }
                    else {
                        g2d.setColor(Color.GRAY); //already eaten by packman
                        g2d.fillOval(x + 13, y + 13, 6, 6);
                    }
                }
                i++;
            }
        }
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.lightGray);
        g2d.fillRect(0, 0, d.width, d.height);

        if (inGame) {// game mode
            drawMaze(g2d);
            drawScore(g2d);
            playGame(g2d);
        } else  {
            //showIntroScreen(g2d); // introduction mode
        }
        Toolkit.getDefaultToolkit().sync(); // solve problem with screen resolution
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        movePacman();
        repaint();
    }
}