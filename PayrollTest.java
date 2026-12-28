package Polymorphism;
// Name: Eyiram Kofi Ashiagbor
// SID : 22470134
// Question 3: Polymorphism - PayrollTest

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new HourlyEmployee("Eyiram Ashiagbor", "H001", 15.0, 170);
        staff[1] = new ComissionEmployee("Christopher Manu", "C001", 2000.0, 50000.0, 0.05);
        staff[2] = new Intern("Elikplim Ashiagbor", "I001");
        staff[3] = new HourlyEmployee("Judah Sam", "H002", 20.0, 150);

        System.out.println("Staff list:");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }
        System.out.println();
        
        double totalPayroll = Payroll.totalPayroll(staff);
        System.out.println("Total Payroll: GHS " + totalPayroll);
        System.out.println();
        
        System.out.println("Bonus for Chirstopher Manu:");
        System.out.println("10 percent bonus: GHS " + Payroll.calculateBonus(staff[2]));
        System.out.println("7.5 percent bonus: GHS " + Payroll.calculateBonus(staff[2], 7.5));
        System.out.println();

        System.out.println("Description of each staff:");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
    
}
