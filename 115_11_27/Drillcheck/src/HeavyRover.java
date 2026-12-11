public class HeavyRover extends Rover {
    public static final int DRILL_COST = 8;
    public static final int DRILL_YIELD = 3;

    private int drillCount;

    public HeavyRover(int energy, int samples) {
        super(energy, samples);
        drillCount = 0;
    }

    // TODO 2：自行寫出覆寫方法，使用 @Override，探索產量固定回傳3。
    @Override
    protected int exploreYield() {
        return 3;
    }

    // TODO 4：自行寫出覆寫 execute(int command) 的方法，讓任務腳本可以下指令 4（鑽探）。
    @Override
    public String execute(int command) {
        if (command == 4) {
            return drill();
        }
        return super.execute(command);
    }

    public int getDrillCount() { return drillCount; }

    public String drill() {
        if (isStopped()) { return "任務已停止"; }
        if (!spendEnergy(DRILL_COST)) { return "能源不足"; }
        addSamples(DRILL_YIELD);
        countAction();
        drillCount++;
        return "成功";
    }
}