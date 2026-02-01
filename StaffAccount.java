
public class StaffAccount {
    private int id;
    private String username;
    private String password;
    private String phoneNumber;
    private String dateHired;
    
    public StaffAccount(String username,String password,String phoneNumber){
        this.username=username;
        this.password=password;
        this.phoneNumber=phoneNumber;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDateHired() { return dateHired; }
    public void setDateHired(String dateHired) { this.dateHired = dateHired; }
    public String getUsername() { return username; }
    public void setusername(String username){this.username=username;}
    public String getPassword() { return password; } 
    public void setpassword(String password){this.password=password;}  
    public String getPhoneNumber() { return phoneNumber; }
    public void setphoneNumber(String phoneNumber){this.phoneNumber=phoneNumber;}

}
