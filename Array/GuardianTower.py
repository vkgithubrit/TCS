def isValid_Guardian_tower(arr):
    n=len(arr)
    list=[]

    max=arr[n-1]
    list.append(max)
    for i in range(n):
        if arr[i]>=max:
            list.append(arr[i])
            max=arr[i]
    list.reverse()
    return list
print(isValid_Guardian_tower([16,17,4,3,5,2]))
print(isValid_Guardian_tower([7,7,7,7]))
print(isValid_Guardian_tower([5,20,20,40]))
