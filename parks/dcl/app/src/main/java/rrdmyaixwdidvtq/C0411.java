package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θππθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
public class C0411 {

    /* JADX INFO: renamed from: к043A043A043A043Aкк, reason: contains not printable characters */
    public static int f3294043A043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aккк043Aк, reason: contains not printable characters */
    public static int f3295043A043A = 2;

    /* JADX INFO: renamed from: кк043A043A043Aкк, reason: contains not printable characters */
    public static int f3296043A043A043A = 92;

    /* JADX INFO: renamed from: ккккк043Aк, reason: contains not printable characters */
    public static int f3297043A = 1;

    /* JADX INFO: renamed from: Д041404140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, C0408> f32980414041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: к043A043Aкк043Aк, reason: contains not printable characters */
    public static int m9844043A043A043A() {
        return 41;
    }

    /* JADX INFO: renamed from: кк043Aкк043Aк, reason: contains not printable characters */
    public static int m9845043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѐ04000400ЀЀЀЀ, reason: contains not printable characters */
    public void m984604000400(String str, String str2, String str3) {
        if (!this.f32980414041404140414.containsKey(str)) {
            C0408 c0408 = new C0408();
            c0408.m9828041F041F041F041F041F(str2, str3);
            this.f32980414041404140414.put(str, c0408);
            return;
        }
        int i = f3296043A043A043A;
        if (((f3297043A + i) * i) % f3295043A043A != f3294043A043A043A043A) {
            f3296043A043A043A = 2;
            f3294043A043A043A043A = 16;
        }
        C0408 c0409 = this.f32980414041404140414.get(str);
        int i2 = f3296043A043A043A;
        if ((i2 * (m9845043A043A() + i2)) % f3295043A043A != 0) {
            f3296043A043A043A = 46;
            f3294043A043A043A043A = 39;
        }
        c0409.m9828041F041F041F041F041F(str2, str3);
    }

    /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀЀ, reason: contains not printable characters */
    public C0408 m98470400(String str) {
        C0408 c0408 = this.f32980414041404140414.get(str);
        int iM9844043A043A043A = m9844043A043A043A();
        if ((iM9844043A043A043A * (f3297043A + iM9844043A043A043A)) % f3295043A043A != 0) {
            int iM9844043A043A043A2 = m9844043A043A043A();
            f3296043A043A043A = iM9844043A043A043A2;
            f3294043A043A043A043A = 10;
            if (((f3297043A + iM9844043A043A043A2) * iM9844043A043A043A2) % f3295043A043A != 10) {
                f3296043A043A043A = m9844043A043A043A();
                f3294043A043A043A043A = m9844043A043A043A();
            }
        }
        return c0408;
    }

    /* JADX INFO: renamed from: ЀЀ0400ЀЀЀЀ, reason: contains not printable characters */
    public HashMap<String, C0408> m98480400() {
        int i = f3296043A043A043A;
        if ((i * (f3297043A + i)) % f3295043A043A != 0) {
            f3296043A043A043A = m9844043A043A043A();
            f3294043A043A043A043A = m9844043A043A043A();
        }
        return this.f32980414041404140414;
    }
}
