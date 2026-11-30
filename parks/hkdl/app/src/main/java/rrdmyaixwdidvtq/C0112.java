package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θθπθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class C0112 {

    /* JADX INFO: renamed from: к043A043Aк043Aкк, reason: contains not printable characters */
    public static int f54043A043A043A = 2;

    /* JADX INFO: renamed from: к043Aк043A043Aкк, reason: contains not printable characters */
    public static int f55043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aкк043Aкк, reason: contains not printable characters */
    public static int f56043A043A = 58;

    /* JADX INFO: renamed from: кк043Aк043Aкк, reason: contains not printable characters */
    public static int f57043A043A = 1;

    /* JADX INFO: renamed from: ДД04140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, String> f58041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: ккк043A043Aкк, reason: contains not printable characters */
    public static int m1740043A043A() {
        return 72;
    }

    /* JADX INFO: renamed from: П041FП041F041F041F041F, reason: contains not printable characters */
    public void m1741041F041F041F041F041F(String str, String str2) {
        int i = f56043A043A;
        if (((f57043A043A + i) * i) % f54043A043A043A != f55043A043A043A) {
            f56043A043A = m1740043A043A();
            f55043A043A043A = 53;
        }
        this.f58041404140414.put(str, str2);
    }

    /* JADX INFO: renamed from: ПП041F041F041F041F041F, reason: contains not printable characters */
    public HashMap<String, String> m1742041F041F041F041F041F() {
        int i = f56043A043A;
        if ((i * (f57043A043A + i)) % f54043A043A043A != 0) {
            f56043A043A = 9;
            f57043A043A = m1740043A043A();
        }
        HashMap<String, String> map = this.f58041404140414;
        int i2 = f56043A043A;
        if ((i2 * (f57043A043A + i2)) % f54043A043A043A != 0) {
            f56043A043A = 88;
            f57043A043A = 3;
        }
        return map;
    }
}
