package q7;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import x5.t;
import x5.u;
import x5.v;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a implements u.a {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public a(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static a d(e0 e0Var) {
        int iZ = e0Var.z();
        String strU = v.u(e0Var.O(e0Var.z(), StandardCharsets.US_ASCII));
        String strN = e0Var.N(e0Var.z());
        int iZ2 = e0Var.z();
        int iZ3 = e0Var.z();
        int iZ4 = e0Var.z();
        int iZ5 = e0Var.z();
        int iZ6 = e0Var.z();
        byte[] bArr = new byte[iZ6];
        e0Var.u(bArr, 0, iZ6);
        return new a(iZ, strU, strN, iZ2, iZ3, iZ4, iZ5, bArr);
    }

    public void c(t.b bVar) {
        bVar.L(this.h, this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.a == aVar.a && this.b.equals(aVar.b) && this.c.equals(aVar.c) && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && Arrays.equals(this.h, aVar.h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + Arrays.hashCode(this.h);
    }

    public String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
