
// Time Complexity = O(N)
// Space Complexity = O(1)

public static int hurdleRace(int k, List<Integer> height) {
    // Write your code here
       int doses = 0;
       for(int i=0; i<height.size(); i++){
          int hurdleHeight = height.get(i);
          if (height.get(i) > k && hurdleHeight-k > doses)
          {
              doses = hurdleHeight - k;
          }
       }
       
       return doses;
}
