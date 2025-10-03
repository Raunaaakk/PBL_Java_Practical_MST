
import java.util.HashMap;
import java.util.Scanner;

class EmployeeNotFoundException extends Exception{
    public EmployeeNotFoundException(String message){
        super(message);
    }
}

public class EmployeeManager{
    private HashMap<Integer,String> employees=new HashMap<>();

    public void addEmployee(int id,String name){
        employees.put(id,name);
        System.out.println("Employee added: "+id+": "+name);
    }

    public void getEmployee(int id) throws EmployeeNotFoundException{
        if(!employees.containsKey(id)){
            throw new EmployeeNotFoundException("Employee ID "+id+" not found.");
        }
        System.out.println("Employee: "+id+": "+employees.get(id));
    }

    public void displayAll(){
        if(employees.isEmpty()){
            System.out.println("No employees to display.");
            return;
        }
        System.out.println("All Employees:");
        for(Integer id:employees.keySet()){
            System.out.println(id+": "+employees.get(id));
        }
    }

    public static void main(String[] args){
        EmployeeManager em=new EmployeeManager();
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("\n1.Add Employee\n2.Get Employee\n3.Display All\n4.Exit");
            System.out.print("Enter choice:");
            int choice=sc.nextInt();
            sc.nextLine();
            try{
                switch(choice){
                    case 1:
                        System.out.print("Enter Employee ID:");
                        int id=sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Employee Name:");
                        String name=sc.nextLine();
                        em.addEmployee(id,name);
                        break;
                    case 2:
                        System.out.print("Enter Employee ID to retrieve:");
                        int getId=sc.nextInt();
                        sc.nextLine();
                        em.getEmployee(getId);
                        break;
                    case 3:
                        em.displayAll();
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }catch(EmployeeNotFoundException e){
                System.out.println("Error: "+e.getMessage());
            }
        }
    }
}
 Q1 {
    
}
