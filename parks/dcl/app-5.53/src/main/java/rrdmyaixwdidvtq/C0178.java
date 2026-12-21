package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θππθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class C0178 {

    /* JADX INFO: renamed from: к043A043A043A043Aкк, reason: contains not printable characters */
    public static int f631043A043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aккк043Aк, reason: contains not printable characters */
    public static int f632043A043A = 2;

    /* JADX INFO: renamed from: кк043A043A043Aкк, reason: contains not printable characters */
    public static int f633043A043A043A = 92;

    /* JADX INFO: renamed from: ккккк043Aк, reason: contains not printable characters */
    public static int f634043A = 1;

    /* JADX INFO: renamed from: Д041404140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, C0175> f6350414041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: к043A043Aкк043Aк, reason: contains not printable characters */
    public static int m2514043A043A043A() {
        return 41;
    }

    /* JADX INFO: renamed from: кк043Aкк043Aк, reason: contains not printable characters */
    public static int m2515043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѐ04000400ЀЀЀЀ, reason: contains not printable characters */
    public void m251604000400(String str, String str2, String str3) {
        if (!this.f6350414041404140414.containsKey(str)) {
            C0175 c0175 = new C0175();
            c0175.m2498041F041F041F041F041F(str2, str3);
            this.f6350414041404140414.put(str, c0175);
            return;
        }
        int i = f633043A043A043A;
        if (((f634043A + i) * i) % f632043A043A != f631043A043A043A043A) {
            f633043A043A043A = 2;
            f631043A043A043A043A = 16;
        }
        C0175 c0176 = this.f6350414041404140414.get(str);
        int i2 = f633043A043A043A;
        if ((i2 * (m2515043A043A() + i2)) % f632043A043A != 0) {
            f633043A043A043A = 46;
            f631043A043A043A043A = 39;
        }
        c0176.m2498041F041F041F041F041F(str2, str3);
    }

    /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀЀ, reason: contains not printable characters */
    public C0175 m25170400(String str) {
        C0175 c0175 = this.f6350414041404140414.get(str);
        int iM2514043A043A043A = m2514043A043A043A();
        if ((iM2514043A043A043A * (f634043A + iM2514043A043A043A)) % f632043A043A != 0) {
            int iM2514043A043A043A2 = m2514043A043A043A();
            f633043A043A043A = iM2514043A043A043A2;
            f631043A043A043A043A = 10;
            if (((f634043A + iM2514043A043A043A2) * iM2514043A043A043A2) % f632043A043A != 10) {
                f633043A043A043A = m2514043A043A043A();
                f631043A043A043A043A = m2514043A043A043A();
            }
        }
        return c0175;
    }

    /* JADX INFO: renamed from: ЀЀ0400ЀЀЀЀ, reason: contains not printable characters */
    public HashMap<String, C0175> m25180400() {
        int i = f633043A043A043A;
        if ((i * (f634043A + i)) % f632043A043A != 0) {
            f633043A043A043A = m2514043A043A043A();
            f631043A043A043A043A = m2514043A043A043A();
        }
        return this.f6350414041404140414;
    }
}
