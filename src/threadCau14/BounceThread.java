/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threadCau14;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author Administrator
 */
public class BounceThread
{
 public static void main(String[] args)
 {
 JFrame frame = new BounceFrame();
 frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 frame.setVisible(true);
 }
}
/**
 Tạo lớp runnable để quả bóng chuyển động.
*/
class BallRunnable implements Runnable
{
 /**
 Constructs the runnable.
 aBall: quả bóng tung lên
 aPanel: Thành phần mà quả bóng khi tung lên
 */
 public BallRunnable(Ball aBall, Component aComponent)
 {
 ball = aBall;
 component = aComponent;
 }
 public void run()
 {
 try
 {
 for (int i = 1; i <= STEPS; i++)
 {
 ball.move(component.getBounds());
 component.repaint();
 Thread.sleep(DELAY);
 }
 }
 catch (InterruptedException e)
 {
 }
 }
 private Ball ball;
 private Component component;
 public static final int STEPS = 1000;
 public static final int DELAY = 5;
}
/**
 Một quả bóng di chuyển và bị trả lại khi chạm vào các cạnh của một
 hình chữ nhật
*/
class Ball
{
 /**
 Di chuyển bóng đến vị trí tiếp theo, đảo chiều
 nếu nó chạm một trong các cạnh
 */
 public void move(Rectangle2D bounds)
 {
 x += dx;
 y += dy;
 if (x < bounds.getMinX())
 {
 x = bounds.getMinX();
 dx = -dx;
 }
 if (x + XSIZE >= bounds.getMaxX())
 {
 x = bounds.getMaxX() - XSIZE;
 dx = -dx;
 }
 if (y < bounds.getMinY())
 {
 y = bounds.getMinY();
 dy = -dy;
 }
 if (y + YSIZE >= bounds.getMaxY())
 {
 y = bounds.getMaxY() - YSIZE;
 dy = -dy;
 }
 }
 /**
 Bắt hình dạng của quả bóng ở vị trí hiện tại.
 */
 public Ellipse2D getShape()
 {
 return new Ellipse2D.Double(x, y, XSIZE, YSIZE);
 }
 private static final int XSIZE = 15;
 private static final int YSIZE = 15;
 private double x = 0;
 private double y = 0;
 private double dx = 1;
 private double dy = 1;
}
/**
 vẽ panel các quả bóng .
*/
class BallPanel extends JPanel
{
 /**
 Thêm một quả bóng vào panel.
 b: thêm bóng
 */
 public void add(Ball b)
 {
 balls.add(b);
 }
 public void paintComponent(Graphics g)
 {
 super.paintComponent(g);
 Graphics2D g2 = (Graphics2D) g;
 for (Ball b: balls)
 {
 g2.fill(b.getShape());
 }
 }
 private ArrayList<Ball> balls = new ArrayList<Ball>();
}
/**
 Khung với bảng điều khiển và các nút.
*/
class BounceFrame extends JFrame
{
 /**
 Xây dựng khung với bảng điều khiển cho hiển thị các
 bóng nảy và Start và nút Close
 */
 public BounceFrame()
 {
 setSize(DEFAULT_WIDTH, DEFAULT_HEIGHT);
 setTitle("BounceThread");
 panel = new BallPanel();
 add(panel, BorderLayout.CENTER);
 JPanel buttonPanel = new JPanel();
 addButton(buttonPanel, "Start",
 new ActionListener()
 {
 public void actionPerformed(ActionEvent event)
 {
 addBall();
 }
 });

 addButton(buttonPanel, "Close",
 new ActionListener()
 {
 public void actionPerformed(ActionEvent event)
 {
 System.exit(0);
 }
 });
 add(buttonPanel, BorderLayout.SOUTH);
 }
 /**

 Thêm một nút vào một container.
 c:container
 title: tiêu đề nút
 listener:hành động cho nút
 */
 public void addButton(Container c, String title, ActionListener listener)
 {
 JButton button = new JButton(title);
 c.add(button);
 button.addActionListener(listener);
 }
 /**
 Thêm một quả bóng nảy vào khung và bắt đầu một chủ đề
 để làm cho nó bị trả

 */
 public void addBall()
 {
 Ball b = new Ball();
 panel.add(b);
 Runnable r = new BallRunnable(b, panel);
 Thread t = new Thread(r);
 t.start();
 }
 private BallPanel panel;
 public static final int DEFAULT_WIDTH = 450;
 public static final int DEFAULT_HEIGHT = 350;
 public static final int STEPS = 1000;
 public static final int DELAY = 3;
}
