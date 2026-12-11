import javax.sound.sampled.*;

final class SoundManager {
        static final AudioFormat F = new AudioFormat(22050f, 8, 1, true, false);
        static boolean mute = false;
        static final java.util.concurrent.atomic.AtomicInteger active = new java.util.concurrent.atomic.AtomicInteger();
        static byte[] gen(double f0, double f1, int ms, double noise, double vol) {
            int n = 22050 * ms / 1000;
            byte[] b = new byte[n];
            double ph = 0;
            for (int i = 0; i < n; i++) {
                double t = i / (double) n;
                ph += 2 * Math.PI * (f0 + (f1 - f0) * t) / 22050.0;
                double s = Math.sin(ph) * (1 - noise) + (Math.random() * 2 - 1) * noise;
                b[i] = (byte) (s * Math.pow(1 - t, 2) * vol * 127);
            }
            return b;
        }
        static final byte[] PISTOL = gen(900, 120, 110, 0.5, 0.55), SHOTGUN = gen(500, 60, 220, 0.8, 0.8),
                RIFLE = gen(1100, 200, 80, 0.5, 0.45), HIT = gen(220, 80, 70, 0.7, 0.5),
                HURT = gen(300, 90, 160, 0.3, 0.7), BOOM = gen(140, 30, 550, 0.9, 0.9),
                PICK = gen(600, 1200, 140, 0, 0.4), RELOAD = gen(300, 500, 90, 0.2, 0.4),
                SWING = gen(400, 150, 120, 0.8, 0.35), CLICK = gen(1500, 1500, 25, 0, 0.3),
                GROWL = gen(110, 60, 260, 0.35, 0.5), SPIT = gen(700, 300, 120, 0.4, 0.4);
        static void play(byte[] d) {
            if (mute || active.get() > 10) return;
            active.incrementAndGet();
            new Thread(() -> {
                try {
                    Clip c = AudioSystem.getClip();
                    c.open(F, d, 0, d.length);
                    c.addLineListener(e -> {
                        if (e.getType() == LineEvent.Type.STOP) { c.close(); active.decrementAndGet(); }
                    });
                    c.start();
                } catch (Throwable t) { active.decrementAndGet(); }
            }).start();
        }
    }
