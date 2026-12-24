package Day 5;

public class Duplicateroll {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n;
System.out.print("Enter number of students: ");
n = sc.nextInt();
int a[] = new int[n];
System.out.println("Enter roll numbers:");
for (int i = 0; i < n; i++) {
a[i] = sc.nextInt();
}
boolean duplicate = false;
for (int i = 0; i < n; i++) {
for (int j = i + 1; j < n; j++) {
if (a[i] == a[j]) {
System.out.println("Duplicate Roll Number: " + a[i]);
duplicate = true;
}
}
}
if (!duplicate) {
System.out.println("No Duplicate Roll Numbers");
}
sc.close();
}
}
    

