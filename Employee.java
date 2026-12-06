public class Employee {
    int empid;
    boolean fullTime;

    public Employee(int empid, boolean fullTime){
        this.empid = empid;
        this.fullTime = fullTime;
    }

    public int getEmpId() {
        return this.empid;
    }

    public boolean isFullTime() {
        return this.fullTime;
    }
}