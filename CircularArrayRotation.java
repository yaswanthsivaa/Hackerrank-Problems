// Time Complexity = O(2N)
// Space Complexity = O(N + Q)

public static List<Integer> circularArrayRotation(List<Integer> a, int k, List<Integer> queries) {
    // Write your code here
       List<Integer> arr = new ArrayList<>(Collections.nCopies(a.size(), 0));
       for(int i=0; i<a.size(); i++){
        int pos = (i+k) % a.size();
        int ele = a.get(i);
        arr.set(pos, ele);
       }
       
       List<Integer> result = new ArrayList<>();
       for(int q: queries){
        result.add(arr.get(q));
       }
       return result;
    }
