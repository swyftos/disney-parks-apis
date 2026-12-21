package J1;

import M0.C1466a;
import p042d1.O;

/* JADX INFO: compiled from: Id3Reader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r implements InterfaceC0906m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f4097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4098c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4101f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M0.v f4096a = new M0.v(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f4099d = -9223372036854775807L;

    @Override // J1.InterfaceC0906m
    public void a(M0.v vVar) {
        C1466a.i(this.f4097b);
        if (this.f4098c) {
            int iA = vVar.a();
            int i10 = this.f4101f;
            if (i10 < 10) {
                int iMin = Math.min(iA, 10 - i10);
                System.arraycopy(vVar.e(), vVar.f(), this.f4096a.e(), this.f4101f, iMin);
                if (this.f4101f + iMin == 10) {
                    this.f4096a.U(0);
                    if (73 != this.f4096a.H() || 68 != this.f4096a.H() || 51 != this.f4096a.H()) {
                        M0.m.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f4098c = false;
                        return;
                    } else {
                        this.f4096a.V(3);
                        this.f4100e = this.f4096a.G() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f4100e - this.f4101f);
            this.f4097b.d(vVar, iMin2);
            this.f4101f += iMin2;
        }
    }

    @Override // J1.InterfaceC0906m
    public void c() {
        this.f4098c = false;
        this.f4099d = -9223372036854775807L;
    }

    @Override // J1.InterfaceC0906m
    public void d(boolean z10) {
        int i10;
        C1466a.i(this.f4097b);
        if (this.f4098c && (i10 = this.f4100e) != 0 && this.f4101f == i10) {
            C1466a.g(this.f4099d != -9223372036854775807L);
            this.f4097b.c(this.f4099d, 1, this.f4100e, 0, null);
            this.f4098c = false;
        }
    }

    @Override // J1.InterfaceC0906m
    public void e(p042d1.r rVar, K.d dVar) {
        dVar.a();
        O oS = rVar.s(dVar.c(), 5);
        this.f4097b = oS;
        oS.f(new J0.r.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // J1.InterfaceC0906m
    public void f(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f4098c = true;
        this.f4099d = j10;
        this.f4100e = 0;
        this.f4101f = 0;
    }
}
