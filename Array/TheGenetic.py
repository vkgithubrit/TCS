def isValid(arr):
    n=len(arr)
    if n==0:
        return 0
    i=0
    for j in range(n):
        if arr[j]!=arr[i]:
            i+=1
            arr[i]=arr[j]
    
    return i+1
print(isValid([1,1,1,2,2,3]))
print(isValid([-3,-3,-2,-1,-1,0,0,0,0,1]))
print(isValid([0,1,2,3,4,5]))