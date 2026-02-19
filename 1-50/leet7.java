public class leet7 {
    public static void main(String[] args) {
        Solutions s = new Solutions();
        System.out.println(s.reverse(-123));

    }
}

class Solutions {
    public int reverse(int x) {
        if(x >= Integer.MAX_VALUE || x<= Integer.MIN_VALUE){
            return 0;
        }
        int ans = 0, last = 0;
        while (x != 0) {
            last = x % 10;
            ans = (ans * 10) + last;
            x = x / 10;
        }
        return ans;
    }

    // public int dig(int c) {
    //     return c % 10;
    // }
}