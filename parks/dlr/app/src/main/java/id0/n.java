package id0;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class n implements i {
    private final int[] a;
    private final int b;

    private static final class b {
        private final char a;
        private final int b;
        private final b c;
        private final int d;

        boolean e() {
            return this.a == 1000;
        }

        private b(char c, h hVar, int i, b bVar, int i2) {
            char c2 = c == i2 ? (char) 1000 : c;
            this.a = c2;
            this.b = i;
            this.c = bVar;
            int length = c2 == 1000 ? 1 : hVar.b(c, i).length;
            length = (bVar == null ? 0 : bVar.b) != i ? length + 3 : length;
            this.d = bVar != null ? length + bVar.d : length;
        }
    }

    public n(String str, Charset charset, int i) {
        this.b = i;
        h hVar = new h(str, charset, i);
        if (hVar.g() != 1) {
            this.a = e(str, hVar, i);
            return;
        }
        this.a = new int[str.length()];
        for (int i2 = 0; i2 < this.a.length; i2++) {
            char cCharAt = str.charAt(i2);
            int[] iArr = this.a;
            if (cCharAt == i) {
                cCharAt = 1000;
            }
            iArr[i2] = cCharAt;
        }
    }

    static void c(b[][] bVarArr, int i, b bVar) {
        if (bVarArr[i][bVar.b] == null || bVarArr[i][bVar.b].d > bVar.d) {
            bVarArr[i][bVar.b] = bVar;
        }
    }

    static void d(String str, h hVar, b[][] bVarArr, int i, b bVar, int i2) {
        int i3;
        int iF;
        h hVar2;
        b bVar2;
        int i4;
        char cCharAt = str.charAt(i);
        int iG = hVar.g();
        if (hVar.f() < 0 || !(cCharAt == i2 || hVar.a(cCharAt, hVar.f()))) {
            i3 = iG;
            iF = 0;
        } else {
            iF = hVar.f();
            i3 = iF + 1;
        }
        int i5 = iF;
        while (i5 < i3) {
            if (cCharAt == i2 || hVar.a(cCharAt, i5)) {
                hVar2 = hVar;
                bVar2 = bVar;
                i4 = i2;
                c(bVarArr, i + 1, new b(cCharAt, hVar2, i5, bVar2, i4));
            } else {
                hVar2 = hVar;
                bVar2 = bVar;
                i4 = i2;
            }
            i5++;
            hVar = hVar2;
            bVar = bVar2;
            i2 = i4;
        }
    }

    static int[] e(String str, h hVar, int i) {
        int length = str.length();
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, hVar.g());
        d(str, hVar, bVarArr, 0, null, i);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < hVar.g(); i3++) {
                b bVar = bVarArr[i2][i3];
                if (bVar != null && i2 < length) {
                    d(str, hVar, bVarArr, i2, bVar, i);
                }
            }
            for (int i4 = 0; i4 < hVar.g(); i4++) {
                bVarArr[i2 - 1][i4] = null;
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < hVar.g(); i7++) {
            b bVar2 = bVarArr[length][i7];
            if (bVar2 != null && bVar2.d < i6) {
                i6 = bVar2.d;
                i5 = i7;
            }
        }
        if (i5 < 0) {
            throw new IllegalStateException("Failed to encode \"" + str + "\"");
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 = bVarArr[length][i5]; bVar3 != null; bVar3 = bVar3.c) {
            if (bVar3.e()) {
                arrayList.add(0, Integer.valueOf(com.google.protobuf.p.c.EDITION_2023_VALUE));
            } else {
                byte[] bArrB = hVar.b(bVar3.a, bVar3.b);
                for (int length2 = bArrB.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bArrB[length2] & 255));
                }
            }
            if ((bVar3.c == null ? 0 : bVar3.c.b) != bVar3.b) {
                arrayList.add(0, Integer.valueOf(hVar.e(bVar3.b) + 256));
            }
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = ((Integer) arrayList.get(i8)).intValue();
        }
        return iArr;
    }

    @Override // id0.i
    public int a(int i) {
        if (i < 0 || i >= length()) {
            throw new IndexOutOfBoundsException("" + i);
        }
        if (b(i)) {
            return this.a[i] - 256;
        }
        throw new IllegalArgumentException("value at " + i + " is not an ECI but a character");
    }

    @Override // id0.i
    public boolean b(int i) {
        if (i >= 0 && i < length()) {
            int i2 = this.a[i];
            return i2 > 255 && i2 <= 999;
        }
        throw new IndexOutOfBoundsException("" + i);
    }

    @Override // id0.i
    public char charAt(int i) {
        if (i < 0 || i >= length()) {
            throw new IndexOutOfBoundsException("" + i);
        }
        if (!b(i)) {
            return (char) (h(i) ? this.b : this.a[i]);
        }
        throw new IllegalArgumentException("value at " + i + " is not a character but an ECI");
    }

    public int f() {
        return this.b;
    }

    public boolean g(int i, int i2) {
        if ((i + i2) - 1 >= this.a.length) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (b(i + i3)) {
                return false;
            }
        }
        return true;
    }

    public boolean h(int i) {
        if (i >= 0 && i < length()) {
            return this.a[i] == 1000;
        }
        throw new IndexOutOfBoundsException("" + i);
    }

    @Override // id0.i
    public int length() {
        return this.a.length;
    }

    @Override // id0.i
    public CharSequence subSequence(int i, int i2) {
        if (i < 0 || i > i2 || i2 > length()) {
            throw new IndexOutOfBoundsException("" + i);
        }
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            if (b(i)) {
                throw new IllegalArgumentException("value at " + i + " is not a character but an ECI");
            }
            sb.append(charAt(i));
            i++;
        }
        return sb;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (b(i)) {
                sb.append("ECI(");
                sb.append(a(i));
                sb.append(')');
            } else if (charAt(i) < 128) {
                sb.append('\'');
                sb.append(charAt(i));
                sb.append('\'');
            } else {
                sb.append((int) charAt(i));
            }
        }
        return sb.toString();
    }
}
