package DSA.DAY1;

public class HallowDimand {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){
            for(int j=n-i;j>=1;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=i*2-1;k++){
                if(k==1 || k==i*2-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
             for(int j=n-i;j>=1;j--){
                System.out.print(" ");
            }
            for(int k=1;k<=i*2-1;k++){
                if(k==1 || k==i*2-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
