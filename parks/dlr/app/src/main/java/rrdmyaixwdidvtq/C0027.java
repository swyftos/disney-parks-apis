package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θππθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class C0027 {

    /* JADX INFO: renamed from: к043A043A043A043Aкк, reason: contains not printable characters */
    public static int f63043A043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aккк043Aк, reason: contains not printable characters */
    public static int f64043A043A = 2;

    /* JADX INFO: renamed from: кк043A043A043Aкк, reason: contains not printable characters */
    public static int f65043A043A043A = 92;

    /* JADX INFO: renamed from: ккккк043Aк, reason: contains not printable characters */
    public static int f66043A = 1;

    /* JADX INFO: renamed from: Д041404140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, C0025> f670414041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: к043A043Aкк043Aк, reason: contains not printable characters */
    public static int m1353043A043A043A() {
        return 41;
    }

    /* JADX INFO: renamed from: кк043Aкк043Aк, reason: contains not printable characters */
    public static int m1354043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѐ04000400ЀЀЀЀ, reason: contains not printable characters */
    public void m135504000400(String str, String str2, String str3) {
        if (!this.f670414041404140414.containsKey(str)) {
            C0025 c0025 = new C0025();
            c0025.m1344041F041F041F041F041F(str2, str3);
            this.f670414041404140414.put(str, c0025);
            return;
        }
        int i = f65043A043A043A;
        if (((f66043A + i) * i) % f64043A043A != f63043A043A043A043A) {
            f65043A043A043A = 2;
            f63043A043A043A043A = 16;
        }
        C0025 c0026 = this.f670414041404140414.get(str);
        int i2 = f65043A043A043A;
        if ((i2 * (m1354043A043A() + i2)) % f64043A043A != 0) {
            f65043A043A043A = 46;
            f63043A043A043A043A = 39;
        }
        c0026.m1344041F041F041F041F041F(str2, str3);
    }

    /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀЀ, reason: contains not printable characters */
    public C0025 m13560400(String str) {
        C0025 c0025 = this.f670414041404140414.get(str);
        int iM1353043A043A043A = m1353043A043A043A();
        if ((iM1353043A043A043A * (f66043A + iM1353043A043A043A)) % f64043A043A != 0) {
            int iM1353043A043A043A2 = m1353043A043A043A();
            f65043A043A043A = iM1353043A043A043A2;
            f63043A043A043A043A = 10;
            if (((f66043A + iM1353043A043A043A2) * iM1353043A043A043A2) % f64043A043A != 10) {
                f65043A043A043A = m1353043A043A043A();
                f63043A043A043A043A = m1353043A043A043A();
            }
        }
        return c0025;
    }

    /* JADX INFO: renamed from: ЀЀ0400ЀЀЀЀ, reason: contains not printable characters */
    public HashMap<String, C0025> m13570400() {
        int i = f65043A043A043A;
        if ((i * (f66043A + i)) % f64043A043A != 0) {
            f65043A043A043A = m1353043A043A043A();
            f63043A043A043A043A = m1353043A043A043A();
        }
        return this.f670414041404140414;
    }
}
