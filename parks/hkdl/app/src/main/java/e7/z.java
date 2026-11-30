package e7;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final a k;
    private final x5.u l;

    public static class a {
        public final long[] a;
        public final long[] b;

        public a(long[] jArr, long[] jArr2) {
            this.a = jArr;
            this.b = jArr2;
        }
    }

    public z(byte[] bArr, int i) {
        z5.d0 d0Var = new z5.d0(bArr);
        d0Var.p(i * 8);
        this.a = d0Var.h(16);
        this.b = d0Var.h(16);
        this.c = d0Var.h(24);
        this.d = d0Var.h(24);
        int iH = d0Var.h(20);
        this.e = iH;
        this.f = j(iH);
        this.g = d0Var.h(3) + 1;
        int iH2 = d0Var.h(5) + 1;
        this.h = iH2;
        this.i = e(iH2);
        this.j = d0Var.j(36);
        this.k = null;
        this.l = null;
    }

    private static int e(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    private static int j(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public z a(List<q7.a> list) {
        return new z(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, h(new x5.u(list)));
    }

    public z b(a aVar) {
        return new z(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, aVar, this.l);
    }

    public z c(List<String> list) {
        return new z(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, h(x0.d(list)));
    }

    public long d() {
        long j;
        long j2;
        int i = this.d;
        if (i > 0) {
            j = (((long) i) + ((long) this.c)) / 2;
            j2 = 1;
        } else {
            int i2 = this.a;
            j = ((((i2 != this.b || i2 <= 0) ? 4096L : i2) * ((long) this.g)) * ((long) this.h)) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    public long f() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.e);
    }

    public androidx.media3.common.a g(byte[] bArr, x5.u uVar) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        return new androidx.media3.common.a.b().y0("audio/flac").o0(i).T(this.g).z0(this.e).s0(z5.t0.k0(this.h)).k0(Collections.singletonList(bArr)).r0(h(uVar)).P();
    }

    public x5.u h(x5.u uVar) {
        x5.u uVar2 = this.l;
        return uVar2 == null ? uVar : uVar2.b(uVar);
    }

    public long i(long j) {
        return z5.t0.p((j * ((long) this.e)) / 1000000, 0L, this.j - 1);
    }

    z(int i, int i2, int i3, int i4, int i5, int i10, int i11, long j, a aVar, x5.u uVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = j(i5);
        this.g = i10;
        this.h = i11;
        this.i = e(i11);
        this.j = j;
        this.k = aVar;
        this.l = uVar;
    }
}
