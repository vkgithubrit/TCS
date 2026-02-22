def isValid_Vanished(arr):
    n=len(arr)
    Esum=n*(n+1)/2

    Asum=0
    for i in range(n):
        Asum+=arr[i]
    
    return Esum-Asum 

print(isValid_Vanished([4,2,1,0]))