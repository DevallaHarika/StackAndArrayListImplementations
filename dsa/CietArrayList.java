package dsa;

public class CietArrayList {
        private static int[] arr;
        private static int n,c=10;
        CietArrayList(){
            arr=new int[c];
            n=0;
        }
        private static void resize(){
            if(n==c){
                c*=2;
                int[] narr=new int[c];
                for(int i=0;i<n;i++){
                    narr[i]=arr[i];
                }
                arr=narr;
            }
        }
        public static boolean add(int i, int value){
            if (i < 0 || i > n) return false;
            resize();

            for(int j = n - 1; j >= i; j--) {
                arr[j + 1] = arr[j];
            }
            arr[i] = value;
            n++;
            return true;
        }
        public static boolean add(int value) {
            resize();
            arr[n] = value;
            n++;
            return true;
        }
        public static boolean remove(int index) {
            if (index < 0 || index >= n) {
                return false;
            }
            for (int i = index; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            n--;
            return true;
        }
        public static int size() {
            return n;
        }
        public static boolean contains(int value) {
            for (int i = 0; i < n; i++) {
                if (arr[i] == value) {
                    return true;
                }
            }
            return false;
        }
    }
