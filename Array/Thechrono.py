def isValidRotation(arr):
    n=len(arr)
    count=0
    for i in range(n):
        if arr[i]>arr[(i+1)%n]:
            count+=1
    return count<=1
    
print(isValidRotation([5,6,7,1,2,3,4]))
print(isValidRotation([2,2,2,3,1,2]))
print(isValidRotation([1,3,2,4]))
print(isValidRotation([10,10,10,10]))
