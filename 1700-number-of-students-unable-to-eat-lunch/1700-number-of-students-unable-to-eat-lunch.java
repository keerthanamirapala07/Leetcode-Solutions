class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer>q=new LinkedList<>();
        for(int n:students){
            q.add(n);
        }
        int count=0;
        int i=0;
        while(!q.isEmpty()&&count<q.size()){
            if(q.peek()==sandwiches[i]){
                q.remove();
                i++;
                count=0;
            }else{
                count++;
                q.add(q.remove());
            }
        }
        return count;
    }
}