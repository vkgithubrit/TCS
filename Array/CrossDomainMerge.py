def isValid_crossDomainMerge(a,b):
    
    
    count=0
    for i in range(len(a)):
        for j in range(len(b)):
            if a[i]==b[j]:
                count+=1
                break
    return count
a=list(map(int,input("Enter the array a: ").split()))
b=list(map(int,input("Enter the array b: ").split()))
res=isValid_crossDomainMerge(a,b)
print(res)

