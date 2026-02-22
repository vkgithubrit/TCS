def isValid_SignalStability(arr):
    count=0
    maxCount=0
    n=len(arr)
    for i in range(n):
        if arr[i]==1:
            count+=1
            maxCount=max(maxCount,count)
        else:
            count=0

    return maxCount

print(isValid_SignalStability([0,1,0,1,1,1,1,0,1,0,1,1]))