public class Cons{
    public static void main(String[] args){
        Student s1=new Student();
        s1.name="Rohit";
        s1.roll_no=100;
        // copy constructor
        System.out.println("copy constructor");
        s1.marks[0]=90;
        s1.marks[1]=80;
        s1.marks[2]=70;
        
        Student copy1=new Student(s1);
        
        
        // ab ek baar marks change karne ke baad copy1 ke marks bhi change ho gaye because of shallow copy
        s1.marks[0]=95;
        for(int i=0;i<3;i++){
            System.out.print(copy1.marks[i]+" ");
        }
        System.out.println(copy1.name + " " + copy1.roll_no);
        Student s2=new Student("Nisha");
        System.out.println(s2.name);
        Student s3=new Student(101);
        System.out.println(s3.roll_no); //101
        
        

    }
}
class Student{
    String name;
    int roll_no;
    int[] marks;
    Student(){
        System.out.println("Constructor called");
        this.marks = new int[3];
    }
    Student(String name){
        this.name=name;
        this.marks = new int[3];
    }
    Student(int roll_no){
        this.roll_no=roll_no;
        this.marks = new int[3];
    }
    Student (Student s1){
        this.name=s1.name;
        this.roll_no=s1.roll_no;
        // shallow copy -> marks of copy1 also change when we change marks of s1
        // this.marks = new int[3];
        // deep copy -> unchanged marks of copy1 when we change marks of s1
        this.marks = new int[3];
        for(int i=0;i<3;i++){
            this.marks[i]=s1.marks[i];
        }
    }
}