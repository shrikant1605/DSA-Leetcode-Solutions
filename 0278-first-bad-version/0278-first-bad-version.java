/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        return BS(1,n);
    }
    int  BS(int left,int right){
        if(left==right)return left;
        int mid = left + (right-left)/2;
        if(isBadVersion(mid)){
            return BS(left,mid);
        }
        else{
            return BS(mid+1,right);
        }

        
    }
}