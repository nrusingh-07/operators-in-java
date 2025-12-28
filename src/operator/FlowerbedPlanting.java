package operator;
public class FlowerbedPlanting {

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        int len = flowerbed.length;

        for (int i = 0; i < len; i++) {
            if (flowerbed[i] == 0) {
                

                if (left && right) {
                    flowerbed[i] = 1;  
                    n--;               

                    if (n == 0) {
                        return true;  
                    }
                }
            }
        }

        return n <= 0;
    }

    
    }
}
