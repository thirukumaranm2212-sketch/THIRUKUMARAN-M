package Day 5;

import java.util.Arrays;
public class Sort{
public static void main(String[] args){ 
int arr1[]= {1,45,8,5,2};
int arr2[]= {9,2345,86,234,44};
int n=arr1.length+arr2.length;
int a[]=new int[n];
for(int i=0;i<arr1.length;i++){
a[i]=arr1[i];
}
for(int i=0;i<arr2.length;i++){
a[i+arr1.length]=arr2[i];
}
Arrays.sort(a);
for(int i=0;i<n;i++){
System.out.print(a[i] +" ");
}
}
}
