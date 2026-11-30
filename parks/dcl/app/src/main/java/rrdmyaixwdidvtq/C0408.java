package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θθπθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public class C0408 {

    /* JADX INFO: renamed from: к043A043Aк043Aкк, reason: contains not printable characters */
    public static int f3277043A043A043A = 2;

    /* JADX INFO: renamed from: к043Aк043A043Aкк, reason: contains not printable characters */
    public static int f3278043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aкк043Aкк, reason: contains not printable characters */
    public static int f3279043A043A = 58;

    /* JADX INFO: renamed from: кк043Aк043Aкк, reason: contains not printable characters */
    public static int f3280043A043A = 1;

    /* JADX INFO: renamed from: ДД04140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, String> f3281041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: ккк043A043Aкк, reason: contains not printable characters */
    public static int m9827043A043A() {
        return 72;
    }

    /* JADX INFO: renamed from: П041FП041F041F041F041F, reason: contains not printable characters */
    public void m9828041F041F041F041F041F(String str, String str2) {
        int i = f3279043A043A;
        if (((f3280043A043A + i) * i) % f3277043A043A043A != f3278043A043A043A) {
            f3279043A043A = m9827043A043A();
            f3278043A043A043A = 53;
        }
        this.f3281041404140414.put(str, str2);
    }

    /* JADX INFO: renamed from: ПП041F041F041F041F041F, reason: contains not printable characters */
    public HashMap<String, String> m9829041F041F041F041F041F() {
        int i = f3279043A043A;
        if ((i * (f3280043A043A + i)) % f3277043A043A043A != 0) {
            f3279043A043A = 9;
            f3280043A043A = m9827043A043A();
        }
        HashMap<String, String> map = this.f3281041404140414;
        int i2 = f3279043A043A;
        if ((i2 * (f3280043A043A + i2)) % f3277043A043A043A != 0) {
            f3279043A043A = 88;
            f3280043A043A = 3;
        }
        return map;
    }
}
