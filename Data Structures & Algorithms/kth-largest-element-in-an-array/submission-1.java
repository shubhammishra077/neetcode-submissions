class Solution {
    private final Random random = new Random();

    public int findKthLargest(int[] nums, int k) {
        int left = 0;
        int right = nums.length - 1;
        int targetIndex = nums.length - k;

        while (left <= right) {
            int pivotIndex = left + random.nextInt(right - left + 1);
            int[] bounds = partition3Way(nums, left, right, pivotIndex);
            int low = bounds[0];  
            int high = bounds[1];  

            if (targetIndex < low) {
                right = low - 1;
            } else if (targetIndex > high) {
                left = high + 1;
            } else {
                return nums[targetIndex];
            }
        }
        return -1;
    }
    private int[] partition3Way(int[] nums, int left, int right, int pivotIndex) {
        int pivot = nums[pivotIndex];
        int low = left;
        int i = left;
        int high = right;

        while (i <= high) {
            if (nums[i] < pivot) {
                swap(nums, low++, i++);
            } else if (nums[i] > pivot) {
                swap(nums, i, high--);
            } else {
                i++;
            }
        }
        return new int[]{low, high};
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
