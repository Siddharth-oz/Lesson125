class Main {
    int age;

Main(int age) {
this.age = age;
//class_variable=instance_variable
// this.age = age;
}
public static void main(String[] args) {
Main obj = new Main(24);
System.out.println("obj.age = "+obj.age);
}
}