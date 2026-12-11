public class CompareMissions {
    public static void main(String[] args) {
        int[] script = {1, 1, 2};
        // TODO 3：兩次分別建立Rover型態參考、新車與新Mission。
        // 一般車與重型車各run同一份script一次，再呼叫已提供的show，
        // 標籤分別用"一般探測車"與"重型探測車"。

        // 1. 一般探測車（Rover 已經是抽象類別，必須建立 StandardRover 物件）
        Rover normalRover = new StandardRover(20, 0);
        Mission normalMission = new Mission(normalRover);
        normalMission.run(script);
        show("一般探測車", normalRover, normalMission, script.length);

        // 2. 重型探測車
        Rover heavyRover = new HeavyRover(20, 0);
        Mission heavyMission = new Mission(heavyRover);
        heavyMission.run(script);
        show("重型探測車", heavyRover, heavyMission, script.length);
    }

    static void show(String label, Rover rover, Mission mission, int scriptLength) {
        System.out.println("=== " + label + " ===");
        MissionLog.printReplay(mission);
        System.out.println("指令次數[0..3]="
                + java.util.Arrays.toString(mission.countCommands()));
        MissionLog.printSummary(scriptLength, mission);
        System.out.println("最終能源=" + rover.getEnergy()
                + ", 樣本數=" + rover.getSamples()
                + ", 行動次數=" + rover.getActionCount()
                + " -> " + mission.getOutcome());
        System.out.println("電量百分比=" + rover.getEnergy() / 20.0 * 100);
    }
}