package p023e1;

import K0.r;
import K0.x;
import N0.G;
import N0.u;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlacStreamMetadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f17177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f17178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f17179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final x f17180l;

    /* JADX INFO: compiled from: FlacStreamMetadata.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f17181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f17182b;

        public a(long[] jArr, long[] jArr2) {
            this.f17181a = jArr;
            this.f17182b = jArr2;
        }
    }

    public y(byte[] bArr, int i5) {
        u uVar = new u(bArr);
        uVar.p(i5 * 8);
        this.f17169a = uVar.h(16);
        this.f17170b = uVar.h(16);
        this.f17171c = uVar.h(24);
        this.f17172d = uVar.h(24);
        int iH = uVar.h(20);
        this.f17173e = iH;
        this.f17174f = j(iH);
        this.f17175g = uVar.h(3) + 1;
        int iH2 = uVar.h(5) + 1;
        this.f17176h = iH2;
        this.f17177i = e(iH2);
        this.f17178j = uVar.j(36);
        this.f17179k = null;
        this.f17180l = null;
    }

    private static int e(int i5) {
        if (i5 == 8) {
            return 1;
        }
        if (i5 == 12) {
            return 2;
        }
        if (i5 == 16) {
            return 4;
        }
        if (i5 != 20) {
            return i5 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int j(int i5) {
        switch (i5) {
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

    public y a(List<p081q1.a> list) {
        return new y(this.f17169a, this.f17170b, this.f17171c, this.f17172d, this.f17173e, this.f17175g, this.f17176h, this.f17178j, this.f17179k, h(new x(list)));
    }

    public y b(a aVar) {
        return new y(this.f17169a, this.f17170b, this.f17171c, this.f17172d, this.f17173e, this.f17175g, this.f17176h, this.f17178j, aVar, this.f17180l);
    }

    public y c(List<String> list) {
        return new y(this.f17169a, this.f17170b, this.f17171c, this.f17172d, this.f17173e, this.f17175g, this.f17176h, this.f17178j, this.f17179k, h(S.d(list)));
    }

    public long d() {
        long j5;
        long j6;
        int i5 = this.f17172d;
        if (i5 > 0) {
            j5 = (((long) i5) + ((long) this.f17171c)) / 2;
            j6 = 1;
        } else {
            int i6 = this.f17169a;
            j5 = ((((i6 != this.f17170b || i6 <= 0) ? 4096L : i6) * ((long) this.f17175g)) * ((long) this.f17176h)) / 8;
            j6 = 64;
        }
        return j5 + j6;
    }

    public long f() {
        long j5 = this.f17178j;
        if (j5 == 0) {
            return -9223372036854775807L;
        }
        return (j5 * 1000000) / ((long) this.f17173e);
    }

    public r g(byte[] bArr, x xVar) {
        bArr[4] = -128;
        int i5 = this.f17172d;
        if (i5 <= 0) {
            i5 = -1;
        }
        return new r.b().o0("audio/flac").f0(i5).N(this.f17175g).p0(this.f17173e).i0(G.d0(this.f17176h)).b0(Collections.singletonList(bArr)).h0(h(xVar)).K();
    }

    public x h(x xVar) {
        x xVar2 = this.f17180l;
        return xVar2 == null ? xVar : xVar2.b(xVar);
    }

    public long i(long j5) {
        return G.p((j5 * ((long) this.f17173e)) / 1000000, 0L, this.f17178j - 1);
    }

    private y(int i5, int i6, int i7, int i8, int i9, int i10, int i11, long j5, a aVar, x xVar) {
        this.f17169a = i5;
        this.f17170b = i6;
        this.f17171c = i7;
        this.f17172d = i8;
        this.f17173e = i9;
        this.f17174f = j(i9);
        this.f17175g = i10;
        this.f17176h = i11;
        this.f17177i = e(i11);
        this.f17178j = j5;
        this.f17179k = aVar;
        this.f17180l = xVar;
    }
}
