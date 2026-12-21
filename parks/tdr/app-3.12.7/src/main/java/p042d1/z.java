package p042d1;

import java.io.IOException;

/* JADX INFO: compiled from: ForwardingExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class z implements InterfaceC3282q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3282q f32690a;

    public z(InterfaceC3282q interfaceC3282q) {
        this.f32690a = interfaceC3282q;
    }

    @Override // p042d1.InterfaceC3282q
    public int a(int i10) throws IOException {
        return this.f32690a.a(i10);
    }

    @Override // p042d1.InterfaceC3282q
    public long b() {
        return this.f32690a.b();
    }

    @Override // p042d1.InterfaceC3282q, J0.InterfaceC0890i
    public int c(byte[] bArr, int i10, int i11) throws IOException {
        return this.f32690a.c(bArr, i10, i11);
    }

    @Override // p042d1.InterfaceC3282q
    public boolean d(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f32690a.d(bArr, i10, i11, z10);
    }

    @Override // p042d1.InterfaceC3282q
    public void f() {
        this.f32690a.f();
    }

    @Override // p042d1.InterfaceC3282q
    public boolean g(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f32690a.g(bArr, i10, i11, z10);
    }

    @Override // p042d1.InterfaceC3282q
    public long getPosition() {
        return this.f32690a.getPosition();
    }

    @Override // p042d1.InterfaceC3282q
    public long j() {
        return this.f32690a.j();
    }

    @Override // p042d1.InterfaceC3282q
    public void k(int i10) throws IOException {
        this.f32690a.k(i10);
    }

    @Override // p042d1.InterfaceC3282q
    public int l(byte[] bArr, int i10, int i11) throws IOException {
        return this.f32690a.l(bArr, i10, i11);
    }

    @Override // p042d1.InterfaceC3282q
    public void m(int i10) throws IOException {
        this.f32690a.m(i10);
    }

    @Override // p042d1.InterfaceC3282q
    public boolean n(int i10, boolean z10) throws IOException {
        return this.f32690a.n(i10, z10);
    }

    @Override // p042d1.InterfaceC3282q
    public void o(byte[] bArr, int i10, int i11) throws IOException {
        this.f32690a.o(bArr, i10, i11);
    }

    @Override // p042d1.InterfaceC3282q
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f32690a.readFully(bArr, i10, i11);
    }
}
