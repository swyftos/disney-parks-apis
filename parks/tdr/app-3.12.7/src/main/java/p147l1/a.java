package p147l1;

import java.io.IOException;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.L;
import p042d1.r;

/* JADX INFO: compiled from: JpegExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements InterfaceC3281p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3281p f47329a;

    public a(int i10) {
        if ((i10 & 1) != 0) {
            this.f47329a = new L(65496, 2, "image/jpeg");
        } else {
            this.f47329a = new b();
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
        this.f47329a.a();
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f47329a.b(j10, j11);
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f47329a.c(rVar);
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        return this.f47329a.i(interfaceC3282q, i10);
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return this.f47329a.k(interfaceC3282q);
    }
}
