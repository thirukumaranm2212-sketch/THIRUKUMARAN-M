class Testing{
public static void displayName(String name){
System.out.println("Name is" + name);
}
public class Function{
public static void main(String[]args){
String name = "Thiru";
Testing.displayName(name);
Testing.displayName(name: "Muthu");
}
}
}