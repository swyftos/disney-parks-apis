package A1;

import java.io.IOException;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: SubtitleTranscodingExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class s implements InterfaceC3281p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3281p f85a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f86b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f87c;

    public s(InterfaceC3281p interfaceC3281p, r.a aVar) {
        this.f85a = interfaceC3281p;
        this.f86b = aVar;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
        this.f85a.a();
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        t tVar = this.f87c;
        if (tVar != null) {
            tVar.a();
        }
        this.f85a.b(j10, j11);
    }

    @Override // p042d1.InterfaceC3281p
    public void c(p042d1.r rVar) {
        t tVar = new t(rVar, this.f86b);
        this.f87c = tVar;
        this.f85a.c(tVar);
    }

    @Override // p042d1.InterfaceC3281p
    public InterfaceC3281p e() {
        return this.f85a;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        return this.f85a.i(interfaceC3282q, i10);
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return this.f85a.k(interfaceC3282q);
    }
}
