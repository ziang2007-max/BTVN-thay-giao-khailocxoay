import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        System.out.println("Luat choi nhu sau, nguoi choi nham mat va ban cua nguoi choi se chon mot so bat ki trong khoang 0-->100, nhiem vu cua nguoi choi la doan dung so do trong 5 lan,moi mot lan doan sai thi he thong se cho biet so can tim lon hay be hon so ban vua dien");
        Scanner sc= new Scanner(System.in);
        System.out.println("Moi ban cua nguoi choi chon mot so tu 0-->100 ");
        int rd=sc.nextInt();
        System.out.println("moi nguoi choi doan so: ");
        int s=0;
        for (int i=0;i<5;i++) {
            int rs = sc.nextInt();
            if (rs == rd) {
                System.out.println("Chuc mung, ban da doan dung !");
                s=1;
                break;
            } else {
                System.out.println("Sai roi! ban con " + (5 - i -1) + " luot choi");
                if (rs>rd){
                    System.out.println("so cua ban lon hon dap an");
                }
                else{
                    System.out.println("so cua ban nho hon dap an");
                }
            }
        }
        if (s==0){
            System.out.println("ban ngu vcl");
        }
        System.out.println("Ok, toi se cho ban mot co hoi nua!");
        System.out.println("moi nguoi choi doan so: ");
        int k=0;
        for (int i=0;i<5;i++) {
            int rs = sc.nextInt();
            if (rs == rd) {
                System.out.println("Vcl, mai moi doan dung!");
                k=1;
                break;
            } else {
                System.out.println("Sai roi! ban con " + (5 - i -1) + " luot choi");
                if (rs>rd){
                    System.out.println("so cua ban lon hon dap an");
                }
                else{
                    System.out.println("so cua ban nho hon dap an");
                }
            }
        }
        if (k==0){
            System.out.println("IQ cua ban <70 ");
        }
        sc.close();
    }
}
//Tro choi vui ve sau nhung gio hoc cang thang.
//ok bro.