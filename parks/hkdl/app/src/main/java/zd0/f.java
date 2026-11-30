package zd0;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class f {
    static final f f = new f(g.b, 0, 0, 0);
    private final int a;
    private final g b;
    private final int c;
    private final int d;
    private final int e;

    private f(g gVar, int i, int i2, int i3) {
        this.b = gVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = c(i2);
    }

    private static int c(int i) {
        if (i > 62) {
            return 21;
        }
        if (i > 31) {
            return 20;
        }
        return i > 0 ? 10 : 0;
    }

    f a(int i) {
        int i2;
        g gVarA = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int i5 = d.d[i3][0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVarA = gVarA.a(i6, i7);
            i4 += i7;
            i3 = 0;
        }
        int i8 = this.c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        f fVar = new f(gVarA, i3, i8 + 1, i4 + i2);
        return fVar.c == 2078 ? fVar.d(i + 1) : fVar;
    }

    f b(int i) {
        g gVarA;
        g gVar = j(4, 0).b;
        int length = 3;
        if (i < 0) {
            gVarA = gVar.a(0, 3);
        } else {
            if (i > 999999) {
                throw new IllegalArgumentException("ECI code must be between 0 and 999999");
            }
            byte[] bytes = Integer.toString(i).getBytes(StandardCharsets.ISO_8859_1);
            g gVarA2 = gVar.a(bytes.length, 3);
            for (byte b : bytes) {
                gVarA2 = gVarA2.a(b - 46, 4);
            }
            length = 3 + (bytes.length * 4);
            gVarA = gVarA2;
        }
        return new f(gVarA, this.a, 0, this.d + length);
    }

    f d(int i) {
        int i2 = this.c;
        return i2 == 0 ? this : new f(this.b.b(i - i2, i2), this.a, 0, this.d);
    }

    int e() {
        return this.c;
    }

    int f() {
        return this.d;
    }

    int g() {
        return this.a;
    }

    boolean h(f fVar) {
        int i = this.d + (d.d[this.a][fVar.a] >> 16);
        int i2 = this.c;
        int i3 = fVar.c;
        if (i2 < i3) {
            i += fVar.e - this.e;
        } else if (i2 > i3 && i3 > 0) {
            i += 10;
        }
        return i <= fVar.d;
    }

    f i(int i, int i2) {
        int i3 = this.d;
        g gVarA = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = d.d[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVarA = gVarA.a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new f(gVarA.a(i2, i8), i, 0, i3 + i8);
    }

    f j(int i, int i2) {
        g gVar = this.b;
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        return new f(gVar.a(d.f[i3][i], i4).a(i2, 5), this.a, 0, this.d + i4 + 5);
    }

    ce0.a k(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (g gVarD = d(bArr.length).b; gVarD != null; gVarD = gVarD.d()) {
            arrayList.add(gVarD);
        }
        ce0.a aVar = new ce0.a();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((g) arrayList.get(size)).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.c[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
