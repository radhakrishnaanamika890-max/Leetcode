class Solution {
    public int trap(int[] h) {
        int l=0;
		int r=h.length-1;
        int tcap=0;
		int lmax=h[0],rmax=h[h.length-1];
		while(l<r) {
			if(lmax<rmax) {
				l++;
				lmax=Math.max(lmax,h[l]);
				tcap+=(lmax-h[l]);
			}else {
				r--;
				rmax=Math.max(rmax, h[r]);
				tcap+=(rmax-h[r]);
			}
		}return tcap;
    }
}