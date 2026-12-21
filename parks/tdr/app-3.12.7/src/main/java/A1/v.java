package A1;

import J0.InterfaceC0890i;
import J0.y;
import M0.C1466a;
import M0.G;
import M0.InterfaceC1472g;
import java.io.EOFException;
import java.io.IOException;
import p042d1.O;

/* JADX INFO: compiled from: SubtitleTranscodingTrackOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class v implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f94a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f95b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J0.r f102i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f96c = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f98e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f99f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f100g = G.f7404f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M0.v f97d = new M0.v();

    public v(O o10, r.a aVar) {
        this.f94a = o10;
        this.f95b = aVar;
    }

    private void h(int i10) {
        int length = this.f100g.length;
        int i11 = this.f99f;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f98e;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f100g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f98e, bArr2, 0, i12);
        this.f98e = 0;
        this.f99f = i12;
        this.f100g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(e eVar, long j10, int i10) {
        C1466a.i(this.f102i);
        byte[] bArrA = this.f96c.a(eVar.f54a, eVar.f56c);
        this.f97d.R(bArrA);
        this.f94a.d(this.f97d, bArrA.length);
        long j11 = eVar.f55b;
        if (j11 == -9223372036854775807L) {
            C1466a.g(this.f102i.f3468s == Long.MAX_VALUE);
        } else {
            long j12 = this.f102i.f3468s;
            j10 = j12 == Long.MAX_VALUE ? j10 + j11 : j11 + j12;
        }
        this.f94a.c(j10, i10, bArrA.length, 0, null);
    }

    @Override // p042d1.O
    public void a(M0.v vVar, int i10, int i11) {
        if (this.f101h == null) {
            this.f94a.a(vVar, i10, i11);
            return;
        }
        h(i10);
        vVar.l(this.f100g, this.f99f, i10);
        this.f99f += i10;
    }

    @Override // p042d1.O
    public int b(InterfaceC0890i interfaceC0890i, int i10, boolean z10, int i11) throws IOException {
        if (this.f101h == null) {
            return this.f94a.b(interfaceC0890i, i10, z10, i11);
        }
        h(i10);
        int iC = interfaceC0890i.c(this.f100g, this.f99f, i10);
        if (iC != -1) {
            this.f99f += iC;
            return iC;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p042d1.O
    public void c(final long j10, final int i10, int i11, int i12, O.a aVar) {
        if (this.f101h == null) {
            this.f94a.c(j10, i10, i11, i12, aVar);
            return;
        }
        C1466a.b(aVar == null, "DRM on subtitles is not supported");
        int i13 = (this.f99f - i12) - i11;
        this.f101h.d(this.f100g, i13, i11, r.b.b(), new InterfaceC1472g() { // from class: A1.u
            @Override // M0.InterfaceC1472g
            public final void accept(Object obj) {
                this.f91a.i((e) obj, j10, i10);
            }
        });
        int i14 = i13 + i11;
        this.f98e = i14;
        if (i14 == this.f99f) {
            this.f98e = 0;
            this.f99f = 0;
        }
    }

    @Override // p042d1.O
    public void f(J0.r rVar) {
        C1466a.e(rVar.f3463n);
        C1466a.a(y.i(rVar.f3463n) == 3);
        if (!rVar.equals(this.f102i)) {
            this.f102i = rVar;
            this.f101h = this.f95b.c(rVar) ? this.f95b.d(rVar) : null;
        }
        if (this.f101h == null) {
            this.f94a.f(rVar);
        } else {
            this.f94a.f(rVar.a().o0("application/x-media3-cues").O(rVar.f3463n).s0(Long.MAX_VALUE).S(this.f95b.e(rVar)).K());
        }
    }

    public void j() {
        r rVar = this.f101h;
        if (rVar != null) {
            rVar.b();
        }
    }
}
