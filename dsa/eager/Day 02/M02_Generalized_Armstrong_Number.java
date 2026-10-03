public class M02_Generalized_Armstrong_Number{
    public boolean isArmstrong(int n) {
        // Step 1: Manually count the digits
        int digitCount = 0;
        int tempForCount = n;
        
        while (tempForCount != 0) {
            digitCount++;
            tempForCount /= 10;
        }
        
        // Step 2: Extract digits and calculate the Armstrong sum
        int temp = n;
        int armNum = 0;
        
        while (temp != 0) {
            int remainder = temp % 10;
            
            // Calculate (remainder ^ digitCount) manually for pure integer math
            int powerResult = 1;
            for (int i = 0; i < digitCount; i++) {
                powerResult *= remainder;
            }
            
            armNum += powerResult;
            temp /= 10;
        }
        
        // Step 3: Clean return statement
        // You don't need "if (armNum == n) return true; else return false;"
        // The equality check inherently returns a boolean.
        return armNum == n;
    }
    public static void main(String [] args){
        System.out.println(new M02_Generalized_Armstrong_Number().isArmstrong(153));
        System.out.println(new M02_Generalized_Armstrong_Number().isArmstrong(1634));
    }
}