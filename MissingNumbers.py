def missingNumbers(arr, brr):
    afreq = {}
    bfreq = {}
    
    for ele in arr:
        if ele not in afreq:
            afreq[ele] = 1
        else:
            afreq[ele] += 1 
          
    for ele in brr:
        if ele not in bfreq:
            bfreq[ele] = 1
        else:
            bfreq[ele] += 1
          
    res = []
    for key, val in bfreq.items():
        if key not in afreq or val != afreq[key]:
           res.append(key)
    return sorted(res)
