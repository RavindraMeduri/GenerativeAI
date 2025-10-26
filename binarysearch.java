// Binary Search Pseudo Code

function binarySearch(array, target):
    low = 0
    high = length(array) - 1
    
    while low <= high:
        mid = low + (high - low) / 2
        
        if array[mid] == target:
            return mid  // Target found
        else if array[mid] < target:
            low = mid + 1  // Search in the right half
        else:
            high = mid - 1  // Search in the left half
    
    return -1  // Target not found