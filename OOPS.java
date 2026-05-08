public class OOPS {
    public static void main(String[] args){
        Pen p1=new Pen();
        p1.setColor("blue");
        p1.setTip("0.5mm");
        System.out.println(p1.getColor());
        System.out.println(p1.getTip());
        // still works because color is a property of pen class and we can access it directly
        // p1.color="red";
        p1.setColor("red");
        System.out.println(p1.getColor());
        Bank b1=new Bank();
        b1.name="Nisha";
        System.out.println(b1.name);
        // b1.passsword="12345678"; // this will give an error because password is a private property of Bank class and we cannot access it directly outside the class
        b1.changePassword("12345678");
        // System.out.println(b1.password); The field Bank.password is not visible
    }
    
}
class Bank{
    public String name;
    private String password;
    void changePassword(String newPassword){
        password=newPassword;
    }

}
class Pen{
    // properties and behaviour
    private String color;
    private String tip;
    String getColor(){
        return this.color;
    }
    String getTip(){
        return this.tip;
    }
    void setColor(String newColor){
        this.color = newColor;
    }
    void setTip(String newTip){
        this.tip = newTip;
    }
    class Student{
        String Name;
        int roll_no;
        void setpercentage(int maths,int phy,int chem,int eng){
            int percentage=(maths+phy+chem+eng)*100/400;
        }
    }


}
