package rrdmyaixwdidvtq;

import java.util.HashMap;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.θππθθθθ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes10.dex */
public class C0049 {

    /* JADX INFO: renamed from: к043A043A043A043Aкк, reason: contains not printable characters */
    public static int f44043A043A043A043A = 0;

    /* JADX INFO: renamed from: к043Aккк043Aк, reason: contains not printable characters */
    public static int f45043A043A = 2;

    /* JADX INFO: renamed from: кк043A043A043Aкк, reason: contains not printable characters */
    public static int f46043A043A043A = 92;

    /* JADX INFO: renamed from: ккккк043Aк, reason: contains not printable characters */
    public static int f47043A = 1;

    /* JADX INFO: renamed from: Д041404140414Д0414Д, reason: contains not printable characters */
    private final HashMap<String, C0047> f480414041404140414 = new HashMap<>();

    /* JADX INFO: renamed from: к043A043Aкк043Aк, reason: contains not printable characters */
    public static int m321043A043A043A() {
        return 41;
    }

    /* JADX INFO: renamed from: кк043Aкк043Aк, reason: contains not printable characters */
    public static int m322043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѐ04000400ЀЀЀЀ, reason: contains not printable characters */
    public void m32304000400(String str, String str2, String str3) {
        if (!this.f480414041404140414.containsKey(str)) {
            C0047 c0047 = new C0047();
            c0047.m312041F041F041F041F041F(str2, str3);
            this.f480414041404140414.put(str, c0047);
            return;
        }
        int i = f46043A043A043A;
        if (((f47043A + i) * i) % f45043A043A != f44043A043A043A043A) {
            f46043A043A043A = 2;
            f44043A043A043A043A = 16;
        }
        C0047 c0048 = this.f480414041404140414.get(str);
        int i2 = f46043A043A043A;
        if ((i2 * (m322043A043A() + i2)) % f45043A043A != 0) {
            f46043A043A043A = 46;
            f44043A043A043A043A = 39;
        }
        c0048.m312041F041F041F041F041F(str2, str3);
    }

    /* JADX INFO: renamed from: Ѐ0400ЀЀЀЀЀ, reason: contains not printable characters */
    public C0047 m3240400(String str) {
        C0047 c0047 = this.f480414041404140414.get(str);
        int iM321043A043A043A = m321043A043A043A();
        if ((iM321043A043A043A * (f47043A + iM321043A043A043A)) % f45043A043A != 0) {
            int iM321043A043A043A2 = m321043A043A043A();
            f46043A043A043A = iM321043A043A043A2;
            f44043A043A043A043A = 10;
            if (((f47043A + iM321043A043A043A2) * iM321043A043A043A2) % f45043A043A != 10) {
                f46043A043A043A = m321043A043A043A();
                f44043A043A043A043A = m321043A043A043A();
            }
        }
        return c0047;
    }

    /* JADX INFO: renamed from: ЀЀ0400ЀЀЀЀ, reason: contains not printable characters */
    public HashMap<String, C0047> m3250400() {
        int i = f46043A043A043A;
        if ((i * (f47043A + i)) % f45043A043A != 0) {
            f46043A043A043A = m321043A043A043A();
            f44043A043A043A043A = m321043A043A043A();
        }
        return this.f480414041404140414;
    }
}
