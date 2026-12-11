//In this solution what we are doing is, we use a set to store the elements. First iterate through the array. If the number does not exist, add it to the Set. If not that means the number already exists, which makes it a duplicate so return true.


class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>(); // Create a HashSet 
        for(int i = 0; i < nums.length; i++){ //Iterate through the array
            if(set.contains(nums[i])){ // if the number already exists in the set
                return true; //return true as it contains a duplicate
            } 
            set.add(nums[i]); //if not just add it into the set
        }
        return false; //If it does not contain the duplicate, return false
    }
}

//- Time Complexity: O(n) average.
// Space Complexity: O(n) because the Set can store up to n elements.
