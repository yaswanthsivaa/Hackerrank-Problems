from collections import Counter
def matchingStrings(stringList, queries):

  # brute
    res = []
    for q in queries:
        strFreq = 0
        for s in stringList:
            if s == q:
                strFreq += 1
        
        res.append(strFreq)
    
    return res 
  
    # better
    res = []
    freq = Counter(stringList)
    for q in queries:
        res.append(freq[q])
    return res
