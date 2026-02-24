def isValid_RotationalCipher(arr,k):
    n=len(arr)
    k=k%n
    def reverse(start,end):
        while start<end :
            temp=arr[start]
            arr[start]=arr[end]
            arr[end]=temp
            start+=1
            end-=1
    
    reverse(0,n-1)
    reverse(0,k-1)
    reverse(k,n-1)

    return arr

arr=list(map(int,input("Enter the array element: ").split()))

k=int(input("Enter the k value: "))

print(isValid_RotationalCipher(arr,k))