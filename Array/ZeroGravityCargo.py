def isValid_ZeroGravity(arr):
    n=len(arr)
    idx=0
    for i in range(n):
        if arr[i]!=0:
            temp= arr[i]
            arr[i]=arr[idx]
            arr[idx]=temp
            idx+=1

    return arr
    
print(isValid_ZeroGravity([0,0,1,0,3,12]))
