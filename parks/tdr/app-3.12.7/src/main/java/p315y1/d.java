package p315y1;

import M0.C1466a;
import M0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.O;
import p042d1.r;
import p042d1.u;

/* JADX INFO: compiled from: OggExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements InterfaceC3281p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f60834d = new u() { // from class: y1.c
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return d.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f60835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f60836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f60837c;

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new d()};
    }

    private static v f(v vVar) {
        vVar.U(0);
        return vVar;
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    private boolean g(InterfaceC3282q interfaceC3282q) throws IOException {
        f fVar = new f();
        if (fVar.a(interfaceC3282q, true) && (fVar.f60844b & 2) == 2) {
            int iMin = Math.min(fVar.f60851i, 8);
            v vVar = new v(iMin);
            interfaceC3282q.o(vVar.e(), 0, iMin);
            if (b.p(f(vVar))) {
                this.f60836b = new b();
            } else if (j.r(f(vVar))) {
                this.f60836b = new j();
            } else if (h.o(f(vVar))) {
                this.f60836b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        i iVar = this.f60836b;
        if (iVar != null) {
            iVar.m(j10, j11);
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f60835a = rVar;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        C1466a.i(this.f60835a);
        if (this.f60836b == null) {
            if (!g(interfaceC3282q)) {
                throw ParserException.a("Failed to determine bitstream type", null);
            }
            interfaceC3282q.f();
        }
        if (!this.f60837c) {
            O oS = this.f60835a.s(0, 1);
            this.f60835a.n();
            this.f60836b.d(this.f60835a, oS);
            this.f60837c = true;
        }
        return this.f60836b.g(interfaceC3282q, i10);
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        try {
            return g(interfaceC3282q);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
