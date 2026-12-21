package J1;

import java.io.IOException;
import p042d1.C3268c;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;

/* JADX INFO: renamed from: J1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C0898e implements InterfaceC3281p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p042d1.u f3893d = new p042d1.u() { // from class: J1.d
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return C0898e.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0899f f3894a = new C0899f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M0.v f3895b = new M0.v(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3896c;

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new C0898e()};
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f3896c = false;
        this.f3894a.c();
    }

    @Override // p042d1.InterfaceC3281p
    public void c(p042d1.r rVar) {
        this.f3894a.e(rVar, new K.d(0, 1));
        rVar.n();
        rVar.k(new d1.J.b(-9223372036854775807L));
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, p042d1.I i10) throws IOException {
        int iC = interfaceC3282q.c(this.f3895b.e(), 0, 16384);
        if (iC == -1) {
            return -1;
        }
        this.f3895b.U(0);
        this.f3895b.T(iC);
        if (!this.f3896c) {
            this.f3894a.f(0L, 4);
            this.f3896c = true;
        }
        this.f3894a.a(this.f3895b);
        return 0;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        M0.v vVar = new M0.v(10);
        int i10 = 0;
        while (true) {
            interfaceC3282q.o(vVar.e(), 0, 10);
            vVar.U(0);
            if (vVar.K() != 4801587) {
                break;
            }
            vVar.V(3);
            int iG = vVar.G();
            i10 += iG + 10;
            interfaceC3282q.k(iG);
        }
        interfaceC3282q.f();
        interfaceC3282q.k(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            interfaceC3282q.o(vVar.e(), 0, 7);
            vVar.U(0);
            int iN = vVar.N();
            if (iN == 44096 || iN == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iE = C3268c.e(vVar.e(), iN);
                if (iE == -1) {
                    return false;
                }
                interfaceC3282q.k(iE - 7);
            } else {
                interfaceC3282q.f();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC3282q.k(i12);
                i11 = 0;
            }
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
