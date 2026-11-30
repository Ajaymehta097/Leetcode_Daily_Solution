class Solution {
    public boolean canAliceWin(int n) {
        int turn = 10;
        boolean aliceTurn = true;
        while(n>=turn){
            n-=turn;
            aliceTurn = !aliceTurn;
            turn--;
        }
    return !aliceTurn;
    }
}