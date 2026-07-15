public class M02_Min_Operations_to_Reduce_Array_GCD{

    int minOperations(int []arr){
        if(arr==null || arr.length == 0) return 0;

        if(arr.length == 1) return arr[0];

        int currentGCD = arr[0];

        for(int i = 1; i < arr.length; i++){
            currentGCD = gcd(currentGCD, arr[i]);

            if(currentGCD==1){
                break;
            }
        }

        return currentGCD;
    }

    int gcd(int a, int b){ // gcd means greatest common division or highest common division, this approach automatically handle a<b logic
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }

    public static void main(String [] args){
        // System.out.println(new M02_Min_Operations_to_Reduce_Array_GCD().gcd(9,12)); // output: 3
        // System.out.println(new M02_Min_Operations_to_Reduce_Array_GCD().gcd(12,9)); // output: 3
        // System.out.println(new M02_Min_Operations_to_Reduce_Array_GCD().gcd(25,100)); // output: 25
        // System.out.println(new M02_Min_Operations_to_Reduce_Array_GCD().gcd(100,25)); // output: 25
        // System.out.println(9%12);


        int []arr = {6, 9, 12};
        // O(N log(min(a, b)))
        System.out.println(new M02_Min_Operations_to_Reduce_Array_GCD().minOperations(arr));
    }
}

/*
my java file name is "M02_Min Operations to Reduce Array_GCD.java" and code has "public class M02_Min_Operations_to_Reduce_Array_GCD{" and i use powershell command "java '.\M02_Min Operations to Reduce Array_GCD.java'", and my code run exactly but now what about the rule they say that class name and file name must be same?

You are experiencing a feature introduced in Java 11 called "Single-File Source-Code Programs."

Here is the direct explanation of why your code runs despite the naming difference.

The Single-File Execution Feature

No compilation step: When you run java File.java, Java compiles the code directly into memory without creating a .class file on your disk.

Rule bypass: For single-file execution, Java relaxes the rule. The file name does not need to match the public class name.

Execution trigger: Java simply looks inside the file, finds the main method, and executes it.

When Does the Naming Rule Still Apply?

The rule that the file name and public class name must match is still strictly enforced in the following scenarios:

Standard compilation: If you use javac FileName.java to compile your code first.

Multiple files: If your project has multiple interconnected files that need to reference each other.

Packages: If your code belongs to a specific package structure.

Good Coding Practices

Avoid spaces: Using spaces in file names (like M02_Min Operations...) requires you to use quotes in PowerShell, which can lead to typos.

Keep them identical: Even though the single-file feature allows different names, keep your file name and public class name identical to prevent confusion and compilation errors later.

*/