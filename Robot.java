public class Robot {
    private String modelName;
    private int batteryLevel;
    private String status;

    public Robot(String modelName, int batteryLevel, String status){
        this.modelName = modelName;
        this.batteryLevel = batteryLevel;
        this.status = status;

    }

    public void setModelName(String modelName) {
        this.modelName = modelName; }
    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel; }
    public void setStatus(String status) {
        this.status = status; }

    public String getModelName(){
        return modelName;
    }
    public int getBatteryLevel(){
        return batteryLevel;
    }
    public String getStatus(){
        return status;
    }
    public void displayRobotInfo(){
        System.out.println("Model name: "+ modelName);
        System.out.println("Battery level: "+ batteryLevel);
        System.out.println("Current status: "+ status);
    }

    public boolean isBatteryEnough(int requiredAmount){
        if(batteryLevel >= requiredAmount){
            return true;
        } else{
            return false;
        }
    }

    public void consumeBattery(int amount){
        if(batteryLevel >= amount) {
            batteryLevel -= amount;
            System.out.println("consume battery level: "+ batteryLevel );
        }else {
            System.out.println("Battery level is not enough for the consume.");
        }
    }

    public void chargeBattery(int amount){
        batteryLevel+= amount;
        if( batteryLevel >= 100){
            status = "Active";
        } else{
            status = "Charging";
        }
    }
     public void performTask(Task t) {
        System.out.println("Robot is attempting the task.");
        if ( status.equals("Charging")){
            System.out.println("Failure");
        }
        if ( isBatteryEnough(t.getEnergyCost()) == true ) {
            batteryLevel -= t.getEnergyCost();
            System.out.println("The robot completed the task.");
        } else {
            System.out.println("The robot didn't complete the task.");
        }
    }


}
