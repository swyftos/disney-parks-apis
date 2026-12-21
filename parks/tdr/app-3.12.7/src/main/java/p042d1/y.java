package p042d1;

import J0.r;
import J0.x;
import M0.G;
import M0.u;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlacStreamMetadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f32683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f32685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f32686k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final x f32687l;

    /* JADX INFO: compiled from: FlacStreamMetadata.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f32688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f32689b;

        public a(long[] jArr, long[] jArr2) {
            this.f32688a = jArr;
            this.f32689b = jArr2;
        }
    }

    public y(byte[] bArr, int i10) {
        u uVar = new u(bArr);
        uVar.p(i10 * 8);
        this.f32676a = uVar.h(16);
        this.f32677b = uVar.h(16);
        this.f32678c = uVar.h(24);
        this.f32679d = uVar.h(24);
        int iH = uVar.h(20);
        this.f32680e = iH;
        this.f32681f = j(iH);
        this.f32682g = uVar.h(3) + 1;
        int iH2 = uVar.h(5) + 1;
        this.f32683h = iH2;
        this.f32684i = e(iH2);
        this.f32685j = uVar.j(36);
        this.f32686k = null;
        this.f32687l = null;
    }

    private static int e(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    private static int j(int i10) {
        switch (i10) {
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

    public y a(List<p198p1.a> list) {
        return new y(this.f32676a, this.f32677b, this.f32678c, this.f32679d, this.f32680e, this.f32682g, this.f32683h, this.f32685j, this.f32686k, h(new x(list)));
    }

    public y b(a aVar) {
        return new y(this.f32676a, this.f32677b, this.f32678c, this.f32679d, this.f32680e, this.f32682g, this.f32683h, this.f32685j, aVar, this.f32687l);
    }

    public y c(List<String> list) {
        return new y(this.f32676a, this.f32677b, this.f32678c, this.f32679d, this.f32680e, this.f32682g, this.f32683h, this.f32685j, this.f32686k, h(S.d(list)));
    }

    public long d() {
        long j10;
        long j11;
        int i10 = this.f32679d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f32678c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f32676a;
            j10 = ((((i11 != this.f32677b || i11 <= 0) ? 4096L : i11) * ((long) this.f32682g)) * ((long) this.f32683h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public long f() {
        long j10 = this.f32685j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f32680e);
    }

    public r g(byte[] bArr, x xVar) {
        bArr[4] = -128;
        int i10 = this.f32679d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new r.b().o0("audio/flac").f0(i10).N(this.f32682g).p0(this.f32680e).i0(G.d0(this.f32683h)).b0(Collections.singletonList(bArr)).h0(h(xVar)).K();
    }

    public x h(x xVar) {
        x xVar2 = this.f32687l;
        return xVar2 == null ? xVar : xVar2.b(xVar);
    }

    public long i(long j10) {
        return G.p((j10 * ((long) this.f32680e)) / 1000000, 0L, this.f32685j - 1);
    }

    private y(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, x xVar) {
        this.f32676a = i10;
        this.f32677b = i11;
        this.f32678c = i12;
        this.f32679d = i13;
        this.f32680e = i14;
        this.f32681f = j(i14);
        this.f32682g = i15;
        this.f32683h = i16;
        this.f32684i = e(i16);
        this.f32685j = j10;
        this.f32686k = aVar;
        this.f32687l = xVar;
    }
}
