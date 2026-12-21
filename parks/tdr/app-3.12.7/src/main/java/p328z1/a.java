package p328z1;

import java.io.IOException;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.L;
import p042d1.r;

/* JADX INFO: compiled from: PngExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements InterfaceC3281p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L f61249a = new L(35152, 2, "image/png");

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f61249a.b(j10, j11);
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f61249a.c(rVar);
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        return this.f61249a.i(interfaceC3282q, i10);
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return this.f61249a.k(interfaceC3282q);
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
