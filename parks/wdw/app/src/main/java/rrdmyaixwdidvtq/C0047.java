package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θθπθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public class C0047 {

    /* JADX INFO: renamed from: к043A043Aк043Aкк, reason: contains not printable characters */
    public static int f34043A043A043A = 2;

    /* JADX INFO: renamed from: к043Aк043A043Aкк, reason: contains not printable characters */
    public static int f35043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aкк043Aкк, reason: contains not printable characters */
    public static int f36043A043A = 58;

    /* JADX INFO: renamed from: кк043Aк043Aкк, reason: contains not printable characters */
    public static int f37043A043A = 1;

    /* JADX INFO: renamed from: ДД04140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, String> f38041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: ккк043A043Aкк, reason: contains not printable characters */
    public static int m311043A043A() {
        return 72;
    }

    /* JADX INFO: renamed from: П041FП041F041F041F041F, reason: contains not printable characters */
    public void m312041F041F041F041F041F(String str, String str2) {
        int i = f36043A043A;
        if (((f37043A043A + i) * i) % f34043A043A043A != f35043A043A043A) {
            f36043A043A = m311043A043A();
            f35043A043A043A = 53;
        }
        this.f38041404140414.put(str, str2);
    }

    /* JADX INFO: renamed from: ПП041F041F041F041F041F, reason: contains not printable characters */
    public HashMap<String, String> m313041F041F041F041F041F() {
        int i = f36043A043A;
        if ((i * (f37043A043A + i)) % f34043A043A043A != 0) {
            f36043A043A = 9;
            f37043A043A = m311043A043A();
        }
        HashMap<String, String> map = this.f38041404140414;
        int i2 = f36043A043A;
        if ((i2 * (f37043A043A + i2)) % f34043A043A043A != 0) {
            f36043A043A = 88;
            f37043A043A = 3;
        }
        return map;
    }
}
