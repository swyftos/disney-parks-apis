package md0;

import com.google.zxing.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class e {
    private static final e[] h = a();
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final c f;
    private final int g;

    static final class b {
        private final int a;
        private final int b;

        int a() {
            return this.a;
        }

        int b() {
            return this.b;
        }

        private b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private e(int i, int i2, int i3, int i4, int i5, c cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = cVar;
        int iB = cVar.b();
        int iA = 0;
        for (b bVar : cVar.a()) {
            iA += bVar.a() * (bVar.b() + iB);
        }
        this.g = iA;
    }

    private static e[] a() {
        int i = 1;
        int i2 = 5;
        e eVar = new e(1, 10, 10, 8, 8, new c(i2, new b(i, 3)));
        e eVar2 = new e(2, 12, 12, 10, 10, new c(7, new b(i, i2)));
        int i3 = 8;
        e eVar3 = new e(3, 14, 14, 12, 12, new c(10, new b(i, i3)));
        int i4 = 12;
        e eVar4 = new e(4, 16, 16, 14, 14, new c(i4, new b(i, i4)));
        int i5 = 18;
        e eVar5 = new e(5, 18, 18, 16, 16, new c(14, new b(i, i5)));
        e eVar6 = new e(6, 20, 20, 18, 18, new c(i5, new b(i, 22)));
        e eVar7 = new e(7, 22, 22, 20, 20, new c(20, new b(i, 30)));
        int i6 = 36;
        e eVar8 = new e(8, 24, 24, 22, 22, new c(24, new b(i, i6)));
        e eVar9 = new e(9, 26, 26, 24, 24, new c(28, new b(i, 44)));
        int i7 = 62;
        e eVar10 = new e(10, 32, 32, 14, 14, new c(i6, new b(i, i7)));
        int i8 = 42;
        e eVar11 = new e(11, 36, 36, 16, 16, new c(i8, new b(i, 86)));
        e eVar12 = new e(12, 40, 40, 18, 18, new c(48, new b(i, 114)));
        int i9 = 56;
        e eVar13 = new e(13, 44, 44, 20, 20, new c(i9, new b(i, 144)));
        int i10 = 68;
        e eVar14 = new e(14, 48, 48, 22, 22, new c(i10, new b(i, 174)));
        int i11 = 2;
        e eVar15 = new e(15, 52, 52, 24, 24, new c(i8, new b(i11, 102)));
        e eVar16 = new e(16, 64, 64, 14, 14, new c(i9, new b(i11, 140)));
        int i12 = 4;
        e eVar17 = new e(17, 72, 72, 16, 16, new c(i6, new b(i12, 92)));
        e eVar18 = new e(18, 80, 80, 18, 18, new c(48, new b(i12, 114)));
        e eVar19 = new e(19, 88, 88, 20, 20, new c(i9, new b(i12, 144)));
        e eVar20 = new e(20, 96, 96, 22, 22, new c(i10, new b(i12, 174)));
        int i13 = 6;
        e eVar21 = new e(21, 104, 104, 24, 24, new c(i9, new b(i13, 136)));
        e eVar22 = new e(22, 120, 120, 18, 18, new c(i10, new b(i13, 175)));
        e eVar23 = new e(23, 132, 132, 20, 20, new c(i7, new b(i3, 163)));
        e eVar24 = new e(24, 144, 144, 22, 22, new c(i7, new b(i3, 156), new b(i11, 155)));
        int i14 = 1;
        e eVar25 = new e(25, 8, 18, 6, 16, new c(7, new b(i14, 5)));
        e eVar26 = new e(26, 8, 32, 6, 14, new c(11, new b(i14, 10)));
        int i15 = 1;
        e eVar27 = new e(27, 12, 26, 10, 24, new c(14, new b(i15, 16)));
        e eVar28 = new e(28, 12, 36, 10, 16, new c(18, new b(i15, 22)));
        int i16 = 32;
        e eVar29 = new e(29, 16, 36, 14, 16, new c(24, new b(1, i16)));
        int i17 = 1;
        e eVar30 = new e(30, 16, 48, 14, 22, new c(28, new b(i17, 49)));
        e eVar31 = new e(31, 8, 48, 6, 22, new c(15, new b(i17, 18)));
        int i18 = 1;
        e eVar32 = new e(32, 8, 64, 6, 14, new c(18, new b(i18, 24)));
        e eVar33 = new e(33, 8, 80, 6, 18, new c(22, new b(i18, i16)));
        int i19 = 38;
        int i20 = 1;
        return new e[]{eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14, eVar15, eVar16, eVar17, eVar18, eVar19, eVar20, eVar21, eVar22, eVar23, eVar24, eVar25, eVar26, eVar27, eVar28, eVar29, eVar30, eVar31, eVar32, eVar33, new e(34, 8, 96, 6, 22, new c(28, new b(1, i19))), new e(35, 8, 120, 6, 18, new c(i16, new b(1, 49))), new e(36, 8, 144, 6, 22, new c(i6, new b(1, 63))), new e(37, 12, 64, 10, 14, new c(27, new b(1, 43))), new e(38, 12, 88, 10, 20, new c(i6, new b(i20, 64))), new e(39, 16, 64, 14, 14, new c(i6, new b(i20, i7))), new e(40, 20, 36, 18, 16, new c(28, new b(i20, 44))), new e(41, 20, 44, 18, 20, new c(34, new b(i20, i9))), new e(42, 20, 64, 18, 14, new c(42, new b(1, 84))), new e(43, 22, 48, 20, 22, new c(i19, new b(1, 72))), new e(44, 24, 48, 22, 22, new c(41, new b(1, 80))), new e(45, 24, 64, 22, 14, new c(46, new b(1, 108))), new e(46, 26, 40, 24, 18, new c(i19, new b(1, 70))), new e(47, 26, 48, 24, 22, new c(42, new b(1, 90))), new e(48, 26, 64, 24, 14, new c(50, new b(1, 118)))};
    }

    public static e h(int i, int i2) throws h {
        if ((i & 1) != 0 || (i2 & 1) != 0) {
            throw h.a();
        }
        for (e eVar : h) {
            if (eVar.b == i && eVar.c == i2) {
                return eVar;
            }
        }
        throw h.a();
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.d;
    }

    c d() {
        return this.f;
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.g;
    }

    public int i() {
        return this.a;
    }

    public String toString() {
        return String.valueOf(this.a);
    }

    static final class c {
        private final int a;
        private final b[] b;

        b[] a() {
            return this.b;
        }

        int b() {
            return this.a;
        }

        private c(int i, b bVar) {
            this.a = i;
            this.b = new b[]{bVar};
        }

        private c(int i, b bVar, b bVar2) {
            this.a = i;
            this.b = new b[]{bVar, bVar2};
        }
    }
}
