package K1;

import java.io.IOException;
import p023e1.C1147b;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;

/* JADX INFO: renamed from: K1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Extractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0407b implements InterfaceC1161p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p023e1.u f2321d = new p023e1.u() { // from class: K1.a
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return C0407b.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0408c f2322a = new C0408c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N0.v f2323b = new N0.v(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2324c;

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new C0407b()};
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f2324c = false;
        this.f2322a.b();
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        N0.v vVar = new N0.v(10);
        int i5 = 0;
        while (true) {
            interfaceC1162q.o(vVar.e(), 0, 10);
            vVar.U(0);
            if (vVar.K() != 4801587) {
                break;
            }
            vVar.V(3);
            int iG = vVar.G();
            i5 += iG + 10;
            interfaceC1162q.k(iG);
        }
        interfaceC1162q.g();
        interfaceC1162q.k(i5);
        int i6 = 0;
        int i7 = i5;
        while (true) {
            interfaceC1162q.o(vVar.e(), 0, 6);
            vVar.U(0);
            if (vVar.N() != 2935) {
                interfaceC1162q.g();
                i7++;
                if (i7 - i5 >= 8192) {
                    return false;
                }
                interfaceC1162q.k(i7);
                i6 = 0;
            } else {
                i6++;
                if (i6 >= 4) {
                    return true;
                }
                int iG2 = C1147b.g(vVar.e());
                if (iG2 == -1) {
                    return false;
                }
                interfaceC1162q.k(iG2 - 6);
            }
        }
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, p023e1.I i5) throws IOException {
        int iC = interfaceC1162q.c(this.f2323b.e(), 0, 2786);
        if (iC == -1) {
            return -1;
        }
        this.f2323b.U(0);
        this.f2323b.T(iC);
        if (!this.f2324c) {
            this.f2322a.f(0L, 4);
            this.f2324c = true;
        }
        this.f2322a.c(this.f2323b);
        return 0;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        this.f2322a.d(rVar, new K.d(0, 1));
        rVar.n();
        rVar.q(new e1.J.b(-9223372036854775807L));
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
