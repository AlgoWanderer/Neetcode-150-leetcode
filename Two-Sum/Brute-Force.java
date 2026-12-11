//In two sum, a target is given and we should check if two elements in the array add up to the target element.
//We iterate through the array with i and j, then we add the two numbers at the current position. If it reaches the target return the index of the element that add up to the target.

class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0; i < nums.length; i++){ //First Iteration through the array
            for(int j = i + 1; j < nums.length ; j++){ //Second Iteration through the array
                if(nums[i] + nums[j] == target){ //If the elements i and j add up to the target
                    return new int[]{i,j}; //return the indices of the elements that add up the target
                }
            }
        }
    return new int[]{}; //if not return empty
        
    }
}

//Time Complexity : O(n²)
//Space Complexity : O(1)
