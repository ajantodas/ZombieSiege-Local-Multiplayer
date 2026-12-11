import java.awt.*;

class Bullet {
        double x, y, vx, vy, dmg, life = 1.3; boolean hostile; int pierce; Zombie last;
        Bullet(double x, double y, double vx, double vy, double dmg, boolean h, int pierce) {
            this.x = x; this.y = y; this.vx = vx; this.vy = vy; this.dmg = dmg; hostile = h; this.pierce = pierce;
            if (h) life = 2.2;
        }
    }
