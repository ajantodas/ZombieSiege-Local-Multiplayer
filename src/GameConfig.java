final class GameConfig {
    static final int W = 1100, H = 700, WW = 2600, WH = 1900;
    static final double PLAYER_RADIUS = 16;
    static final double[] DHP = {0.8, 1.0, 1.4};
    static final double[] DDMG = {0.7, 1.0, 1.5};
    static final double[] DCNT = {0.8, 1.0, 1.3};
    static final String[] DNAME = {"EASY", "NORMAL", "HARD"};
    private GameConfig() {}
}
enum State { MENU, PLAYING, PAUSED, OVER }
enum ZType { WALKER, RUNNER, TANK, SPITTER, BOSS }
enum PType { HEALTH, AMMO, SHIELD, SPEED, DAMAGE, NUKE, GRENADE }
