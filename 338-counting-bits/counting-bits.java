class Solution {
    public int[] countBits(int n) {
        int[] res=new int[n+1];
        for(int i=0;i<=n;i++)
        {
            res[i]=no_of_setbits(i);
        }
        return res;
    }
    public int no_of_setbits(int num)
    {
        int count=0;
        while(num!=0)
        {
            num=num&(num-1);
            count++;
        }


        return count;

    }
}