//What we are basically doing here is, go through the entire array. if the same value exists again then return true or else return false

class Solution {
    public boolean containsDuplicate(int[] nums) {
        for(int i = 0; i < nums.length; i++){ //Iterate from the very first element
            for(int j = i + 1; j < nums.length; j++){ //Iterate from i+1 which is the second element
                if(nums[i] == nums[j]){ //Check if both are same
                    return true; //If yes return true
                }
            }
        }
        return false; //Or just return false
    }
}

//Time Complexity: O(n²) because of the two nested loops
//Space Complexity: O(1) because we are not using additional data strctures
