package p042d1;

import J0.r;
import M0.C1466a;
import M0.v;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: SingleSampleExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class L implements InterfaceC3281p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f32511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f32514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f32515g;

    public L(int i10, int i11, String str) {
        this.f32509a = i10;
        this.f32510b = i11;
        this.f32511c = str;
    }

    @RequiresNonNull({"this.extractorOutput"})
    private void d(String str) {
        O oS = this.f32514f.s(1024, 4);
        this.f32515g = oS;
        oS.f(new r.b().o0(str).K());
        this.f32514f.n();
        this.f32514f.k(new M(-9223372036854775807L));
        this.f32513e = 1;
    }

    private void f(InterfaceC3282q interfaceC3282q) throws IOException {
        int iE = ((O) C1466a.e(this.f32515g)).e(interfaceC3282q, 1024, true);
        if (iE != -1) {
            this.f32512d += iE;
            return;
        }
        this.f32513e = 2;
        this.f32515g.c(0L, 1, this.f32512d, 0, null);
        this.f32512d = 0;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        if (j10 == 0 || this.f32513e == 1) {
            this.f32513e = 1;
            this.f32512d = 0;
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f32514f = rVar;
        d(this.f32511c);
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        int i11 = this.f32513e;
        if (i11 == 1) {
            f(interfaceC3282q);
            return 0;
        }
        if (i11 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        C1466a.g((this.f32509a == -1 || this.f32510b == -1) ? false : true);
        v vVar = new v(this.f32510b);
        interfaceC3282q.o(vVar.e(), 0, this.f32510b);
        return vVar.N() == this.f32509a;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
