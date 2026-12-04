package B1;

import K0.InterfaceC0402i;
import K0.y;
import N0.C0574a;
import N0.G;
import N0.InterfaceC0580g;
import java.io.EOFException;
import java.io.IOException;
import p023e1.O;

/* JADX INFO: compiled from: SubtitleTranscodingTrackOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class v implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f201b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private K0.r f208i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f202c = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f204e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f205f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f206g = G.f3057f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final N0.v f203d = new N0.v();

    public v(O o5, r.a aVar) {
        this.f200a = o5;
        this.f201b = aVar;
    }

    private void h(int i5) {
        int length = this.f206g.length;
        int i6 = this.f205f;
        if (length - i6 >= i5) {
            return;
        }
        int i7 = i6 - this.f204e;
        int iMax = Math.max(i7 * 2, i5 + i7);
        byte[] bArr = this.f206g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f204e, bArr2, 0, i7);
        this.f204e = 0;
        this.f205f = i7;
        this.f206g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(e eVar, long j5, int i5) {
        C0574a.i(this.f208i);
        byte[] bArrA = this.f202c.a(eVar.f160a, eVar.f162c);
        this.f203d.R(bArrA);
        this.f200a.e(this.f203d, bArrA.length);
        long j6 = eVar.f161b;
        if (j6 == -9223372036854775807L) {
            C0574a.g(this.f208i.f1913s == Long.MAX_VALUE);
        } else {
            long j7 = this.f208i.f1913s;
            j5 = j7 == Long.MAX_VALUE ? j5 + j6 : j6 + j7;
        }
        this.f200a.b(j5, i5, bArrA.length, 0, null);
    }

    @Override // p023e1.O
    public void a(K0.r rVar) {
        C0574a.e(rVar.f1908n);
        C0574a.a(y.i(rVar.f1908n) == 3);
        if (!rVar.equals(this.f208i)) {
            this.f208i = rVar;
            this.f207h = this.f201b.b(rVar) ? this.f201b.d(rVar) : null;
        }
        if (this.f207h == null) {
            this.f200a.a(rVar);
        } else {
            this.f200a.a(rVar.a().o0("application/x-media3-cues").O(rVar.f1908n).s0(Long.MAX_VALUE).S(this.f201b.c(rVar)).K());
        }
    }

    @Override // p023e1.O
    public void b(final long j5, final int i5, int i6, int i7, O.a aVar) {
        if (this.f207h == null) {
            this.f200a.b(j5, i5, i6, i7, aVar);
            return;
        }
        C0574a.b(aVar == null, "DRM on subtitles is not supported");
        int i8 = (this.f205f - i7) - i6;
        this.f207h.f(this.f206g, i8, i6, r.b.b(), new InterfaceC0580g() { // from class: B1.u
            @Override // N0.InterfaceC0580g
            public final void accept(Object obj) {
                this.f197a.i((e) obj, j5, i5);
            }
        });
        int i9 = i8 + i6;
        this.f204e = i9;
        if (i9 == this.f205f) {
            this.f204e = 0;
            this.f205f = 0;
        }
    }

    @Override // p023e1.O
    public void c(N0.v vVar, int i5, int i6) {
        if (this.f207h == null) {
            this.f200a.c(vVar, i5, i6);
            return;
        }
        h(i5);
        vVar.l(this.f206g, this.f205f, i5);
        this.f205f += i5;
    }

    @Override // p023e1.O
    public int d(InterfaceC0402i interfaceC0402i, int i5, boolean z4, int i6) throws IOException {
        if (this.f207h == null) {
            return this.f200a.d(interfaceC0402i, i5, z4, i6);
        }
        h(i5);
        int iC = interfaceC0402i.c(this.f206g, this.f205f, i5);
        if (iC != -1) {
            this.f205f += iC;
            return iC;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    public void j() {
        r rVar = this.f207h;
        if (rVar != null) {
            rVar.c();
        }
    }
}
