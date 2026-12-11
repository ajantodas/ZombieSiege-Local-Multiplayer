import java.awt.*;

class Weapon {
        String name; int dmg, pellets, mag, magSize, reserve, maxRes, pierce;
        double delay, spread, reload, speed, recoil; boolean auto; byte[] snd;
        Weapon(String n, int dmg, int pel, double delay, double spread, int magSize, int reserve, int maxRes,
               double reload, double speed, boolean auto, double recoil, int pierce, byte[] snd) {
            name = n; this.dmg = dmg; pellets = pel; this.delay = delay; this.spread = spread; this.magSize = magSize;
            mag = magSize; this.reserve = reserve; this.maxRes = maxRes; this.reload = reload; this.speed = speed;
            this.auto = auto; this.recoil = recoil; this.pierce = pierce; this.snd = snd;
        }
    }
