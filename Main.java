package Car_Rental;

public class Main {
    public static void main(String[] args) {
         javax.swing.SwingUtilities.invokeLater(() -> {
            
            for (User u : UserStore.loadUsers()) {
                System.out.println(u.getUsername() + " " + u.getRole().toString() + " " + u.getPassword());
            }
            for(Car c:CarList.LoadCars()){
                System.out.println(c.getId()+" "+c.getModel()+" "+c.getCategory()+" "+c.isAvailable()+" "+c.getRentedBy());
            }

            new Login(); 
        });
    }
}
