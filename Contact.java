public class Contact {
    String name;
    String firstName;
    String address;
    int phone;
    Contact(String name, String firstName, String address, int phone){
        this.name=name;
        this.firstName=firstName;
        this.address=address;
        this.phone=phone;
    }

    public String getName() {
        return name;
    }

    String getAddress(){
        return this.address;
    }
    String getFullName(){
        return this.name +" " + this.firstName;
    }

    public void setName(String name) {
        this.name = name;
    }

    void setPhone(int phone){
        this.phone=phone;
    }
}
