package p081g1;

import M0.v;
import java.io.IOException;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.L;
import p042d1.r;

/* JADX INFO: compiled from: AvifExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements InterfaceC3281p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f33446a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f33447b = new L(-1, -1, "image/avif");

    private boolean d(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        this.f33446a.Q(4);
        interfaceC3282q.o(this.f33446a.e(), 0, 4);
        return this.f33446a.J() == ((long) i10);
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f33447b.b(j10, j11);
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f33447b.c(rVar);
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        return this.f33447b.i(interfaceC3282q, i10);
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.k(4);
        return d(interfaceC3282q, 1718909296) && d(interfaceC3282q, 1635150182);
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
