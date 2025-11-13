package src.contactManager;

public class Contact{
    private String name;
    private String contactNo;
    private String email;

    Contact(String name, String contactNo, String email){
        this.name = name;
        this.contactNo = contactNo;
        this.email = email;
    }

    String getName(){
        return name;
    }

    void setName(String name){
        this.name = name;
    }

    String getContactNo(){
        return contactNo;
    }

    void setContactNo(String contactNo){
        this.contactNo = contactNo;
    }

    String getEmail(){
        return email;
    }

    void setEmail(String email){
        this.email = email;
    }

    @Override
    public String toString(){
        return "Name : " + name + ", Contact Number : " + contactNo + ", Email : " + email;
    }

}