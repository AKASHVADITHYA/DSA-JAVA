public class Arrays1D {
    // decleration of one 1 arrays
    public static void main(String[] args) {
        int[] nums = new int[3];
        // nums[0] = 12;
        // nums[1] = 23;
        // nums[2] = 24;

        // System.out.println(nums[0]);
        // System.out.println(nums[1]);
        // System.out.println(nums[2]);

        int x = 101;
        for(int i=0;i<nums.length;i++){
            nums[i] = x;
            x++;
        }
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }
    }
    
}
