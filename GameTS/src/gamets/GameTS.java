package gamets;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

/**
 * @author Трушкина Светлана Денисовна
 */

public class GameTS extends JFrame {
    
    private static GameTS game;
    private static long last_frame_time;
    private static Image Nalogovaya;
    private static Image Moneta;
    private static Image end;
    private static Image light;
    private static float dropl = 200;
    private static float dropt = -100;
    private static float dropv = 200;
    private static int score = 0;
    private static boolean[] lightsOn;
    private static int lightTimer = 0;
    
    public static void main(String[] args) throws IOException {
        Nalogovaya = ImageIO.read(GameTS.class.getResourceAsStream("Nalogovaya.png"));
        Moneta = ImageIO.read(GameTS.class.getResourceAsStream("Moneta.png"));
        light = ImageIO.read(GameTS.class.getResourceAsStream("end.png"));
        
        lightsOn = new boolean[20];
        for(int i = 0; i < lightsOn.length; i++) {
            lightsOn[i] = Math.random() > 0.5;
        }
        
        game = new GameTS();
        game.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game.setLocation(200, 50);
        game.setSize(900, 600);
        game.setResizable(false);
        last_frame_time = System.nanoTime();
        GameField game_field = new GameField();
        game_field.addMouseListener (new MouseAdapter(){
        @Override
        public void mousePressed(MouseEvent e){
            int x = e.getX();
            int y = e.getY();
            float dropr = dropl + Moneta.getWidth(null);
            float dropb = dropt + Moneta.getHeight(null);
            boolean is_drop = x>= dropl && x <= dropr && y >= dropt && y <= dropb;
            
            if (is_drop) {
                dropt = -100;
                dropl = (int) (Math.random() * (game_field.getWidth() - Moneta.getWidth(null)));
                score++;
                game.setTitle("Очки: " + score);
                
                if(score == 10) {
                    dropv = 250;
                } else if(score == 15) {
                    dropv = 300;
                } else if(score == 20) {
                    dropv = 350;
                } else if(score == 25) {
                    dropv = 400;
                } else if(score == 30) {
                    dropv = 450;
                } else if(score == 35) {
                    dropv = 500;
                } else if(score == 40) {
                    dropv = 550;
                } else if(score == 45) {
                    dropv = 600;
                } else if(score == 50) {
                    dropv = 650;
                }
            }
        }
    });
        game.add(game_field);
        game.setVisible(true);
        game.setTitle("Трушкина Светлана Денисовна ДКИП-302");
    }
    
    public static void onRepaint(Graphics g){
        long current_time = System.nanoTime();
        float delt_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;
        
        dropt = dropt + dropv * delt_time;
        
        g.drawImage(Nalogovaya, 0, 0, null);
        
        lightTimer++;
        if(lightTimer >= 30) {
            lightTimer = 0;
            for(int i = 0; i < lightsOn.length; i++) {
                if(Math.random() > 0.3) {
                    lightsOn[i] = !lightsOn[i];
                }
            }
        }
        
        if(light != null) {
            int lightWidth = 40;
            int lightHeight = 40;
            for(int i = 0; i < lightsOn.length; i++) {
                if(lightsOn[i]) {
                    int x = (i * 45) % 900;
                    int y = 50 + (i / 20) * 100;
                    g.drawImage(light, x, y, lightWidth, lightHeight, null);
                }
            }
        }
        
        g.drawImage(Moneta, (int) dropl, (int) dropt, null);
        
        if(dropt > game.getHeight()) {
            dropt = -100;
            dropl = (int) (Math.random() * (game.getWidth() - Moneta.getWidth(null)));
        }
    }
    
    public static class GameField extends JPanel{
        
        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            onRepaint(g);
            repaint();
        }
    }
    
}