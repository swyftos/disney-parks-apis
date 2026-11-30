package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θππθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class C0114 {

    /* JADX INFO: renamed from: к043A043A043A043Aкк, reason: contains not printable characters */
    public static int f64043A043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aккк043Aк, reason: contains not printable characters */
    public static int f65043A043A = 2;

    /* JADX INFO: renamed from: кк043A043A043Aкк, reason: contains not printable characters */
    public static int f66043A043A043A = 92;

    /* JADX INFO: renamed from: ккккк043Aк, reason: contains not printable characters */
    public static int f67043A = 1;

    /* JADX INFO: renamed from: Д041404140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, C0112> f680414041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: к043A043Aкк043Aк, reason: contains not printable characters */
    public static int m1750043A043A043A() {
        return 41;
    }

    /* JADX INFO: renamed from: кк043Aкк043Aк, reason: contains not printable characters */
    public static int m1751043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѐ04000400ЀЀЀЀ, reason: contains not printable characters */
    public void m175204000400(String str, String str2, String str3) {
        if (!this.f680414041404140414.containsKey(str)) {
            C0112 c0112 = new C0112();
            c0112.m1741041F041F041F041F041F(str2, str3);
            this.f680414041404140414.put(str, c0112);
            return;
        }
        int i = f66043A043A043A;
        if (((f67043A + i) * i) % f65043A043A != f64043A043A043A043A) {
            f66043A043A043A = 2;
            f64043A043A043A043A = 16;
        }
        C0112 c0113 = this.f680414041404140414.get(str);
        int i2 = f66043A043A043A;
        if ((i2 * (m1751043A043A() + i2)) % f65043A043A != 0) {
            f66043A043A043A = 46;
            f64043A043A043A043A = 39;
        }
        c0113.m1741041F041F041F041F041F(str2, str3);
    }

    /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀЀ, reason: contains not printable characters */
    public C0112 m17530400(String str) {
        C0112 c0112 = this.f680414041404140414.get(str);
        int iM1750043A043A043A = m1750043A043A043A();
        if ((iM1750043A043A043A * (f67043A + iM1750043A043A043A)) % f65043A043A != 0) {
            int iM1750043A043A043A2 = m1750043A043A043A();
            f66043A043A043A = iM1750043A043A043A2;
            f64043A043A043A043A = 10;
            if (((f67043A + iM1750043A043A043A2) * iM1750043A043A043A2) % f65043A043A != 10) {
                f66043A043A043A = m1750043A043A043A();
                f64043A043A043A043A = m1750043A043A043A();
            }
        }
        return c0112;
    }

    /* JADX INFO: renamed from: ЀЀ0400ЀЀЀЀ, reason: contains not printable characters */
    public HashMap<String, C0112> m17540400() {
        int i = f66043A043A043A;
        if ((i * (f67043A + i)) % f65043A043A != 0) {
            f66043A043A043A = m1750043A043A043A();
            f64043A043A043A043A = m1750043A043A043A();
        }
        return this.f680414041404140414;
    }
}
