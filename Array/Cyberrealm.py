str=input("Enter String: ")

if not str:
    print(-1)
else:
    res=int(str[0])

    i=1
    while i<len(str):
        op=str[i]
        next=int(str[i+1])
        if op=='A':
            res=res & next
        elif op=='B':
            res =res|next
        elif op=='C':
            res=res ^ next
        i+=2
    print(res)