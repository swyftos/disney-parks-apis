package K1;

import N0.C0574a;
import p023e1.O;

/* JADX INFO: compiled from: Id3Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r implements InterfaceC0418m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f2542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2543c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2546f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0.v f2541a = new N0.v(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2544d = -9223372036854775807L;

    @Override // K1.InterfaceC0418m
    public void b() {
        this.f2543c = false;
        this.f2544d = -9223372036854775807L;
    }

    @Override // K1.InterfaceC0418m
    public void c(N0.v vVar) {
        C0574a.i(this.f2542b);
        if (this.f2543c) {
            int iA = vVar.a();
            int i5 = this.f2546f;
            if (i5 < 10) {
                int iMin = Math.min(iA, 10 - i5);
                System.arraycopy(vVar.e(), vVar.f(), this.f2541a.e(), this.f2546f, iMin);
                if (this.f2546f + iMin == 10) {
                    this.f2541a.U(0);
                    if (73 != this.f2541a.H() || 68 != this.f2541a.H() || 51 != this.f2541a.H()) {
                        N0.m.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f2543c = false;
                        return;
                    } else {
                        this.f2541a.V(3);
                        this.f2545e = this.f2541a.G() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f2545e - this.f2546f);
            this.f2542b.e(vVar, iMin2);
            this.f2546f += iMin2;
        }
    }

    @Override // K1.InterfaceC0418m
    public void d(p023e1.r rVar, K.d dVar) {
        dVar.a();
        O oS = rVar.s(dVar.c(), 5);
        this.f2542b = oS;
        oS.a(new K0.r.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // K1.InterfaceC0418m
    public void e(boolean z4) {
        int i5;
        C0574a.i(this.f2542b);
        if (this.f2543c && (i5 = this.f2545e) != 0 && this.f2546f == i5) {
            C0574a.g(this.f2544d != -9223372036854775807L);
            this.f2542b.b(this.f2544d, 1, this.f2545e, 0, null);
            this.f2543c = false;
        }
    }

    @Override // K1.InterfaceC0418m
    public void f(long j5, int i5) {
        if ((i5 & 4) == 0) {
            return;
        }
        this.f2543c = true;
        this.f2544d = j5;
        this.f2545e = 0;
        this.f2546f = 0;
    }
}
