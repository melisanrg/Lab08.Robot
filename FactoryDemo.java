import java.util.Scanner;

public class FactoryDemo {
    public static void main(String[] args) {
        Robot rbt1 = new Robot("rbt1", 190, "Active");
        Robot rbt2 = new Robot("rtb2", 170,"Active");
        rbt1.displayRobotInfo();
        rbt2.displayRobotInfo();

        System.out.println("Enter an amount of battery to consume: ");
        Scanner scanner = new Scanner(System.in);
        int amountConsume = scanner.nextInt();
        rbt1.consumeBattery(amountConsume);

        Task task1 = new Task("task01", 150);
        Task task2 = new Task("task02", 155 );
        Task task3 = new Task("task03", 152 );

        TaskBatch btch = new TaskBatch();
        btch.addTask(task1);
        btch.addTask(task2);
        btch.addTask(task3);

        btch.printBatchInfo();

        int totalCost = btch.getTotalEnergyCost();
        System.out.println("Total Energy Cost: " + totalCost);

        if (rbt1.isBatteryEnough(task1.getEnergyCost()) == true){
            System.out.println("rbt1 has enough energy using the energy cost of the task1");
        } else{
            System.out.println("rbt1 has not enough energy using the energy cost of the task1");
        }
        rbt1.displayRobotInfo();
        rbt1.performTask(task1);
        rbt1.displayRobotInfo();
    }
}
