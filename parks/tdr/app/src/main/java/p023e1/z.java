package p023e1;

import java.io.IOException;

/* JADX INFO: compiled from: ForwardingExtractorInput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class z implements InterfaceC1162q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1162q f17183a;

    public z(InterfaceC1162q interfaceC1162q) {
        this.f17183a = interfaceC1162q;
    }

    @Override // p023e1.InterfaceC1162q
    public int a(int i5) throws IOException {
        return this.f17183a.a(i5);
    }

    @Override // p023e1.InterfaceC1162q
    public long b() {
        return this.f17183a.b();
    }

    @Override // p023e1.InterfaceC1162q, K0.InterfaceC0402i
    public int c(byte[] bArr, int i5, int i6) throws IOException {
        return this.f17183a.c(bArr, i5, i6);
    }

    @Override // p023e1.InterfaceC1162q
    public boolean e(byte[] bArr, int i5, int i6, boolean z4) throws IOException {
        return this.f17183a.e(bArr, i5, i6, z4);
    }

    @Override // p023e1.InterfaceC1162q
    public void g() {
        this.f17183a.g();
    }

    @Override // p023e1.InterfaceC1162q
    public long getPosition() {
        return this.f17183a.getPosition();
    }

    @Override // p023e1.InterfaceC1162q
    public boolean i(byte[] bArr, int i5, int i6, boolean z4) throws IOException {
        return this.f17183a.i(bArr, i5, i6, z4);
    }

    @Override // p023e1.InterfaceC1162q
    public long j() {
        return this.f17183a.j();
    }

    @Override // p023e1.InterfaceC1162q
    public void k(int i5) throws IOException {
        this.f17183a.k(i5);
    }

    @Override // p023e1.InterfaceC1162q
    public int l(byte[] bArr, int i5, int i6) throws IOException {
        return this.f17183a.l(bArr, i5, i6);
    }

    @Override // p023e1.InterfaceC1162q
    public void m(int i5) throws IOException {
        this.f17183a.m(i5);
    }

    @Override // p023e1.InterfaceC1162q
    public boolean n(int i5, boolean z4) throws IOException {
        return this.f17183a.n(i5, z4);
    }

    @Override // p023e1.InterfaceC1162q
    public void o(byte[] bArr, int i5, int i6) throws IOException {
        this.f17183a.o(bArr, i5, i6);
    }

    @Override // p023e1.InterfaceC1162q
    public void readFully(byte[] bArr, int i5, int i6) throws IOException {
        this.f17183a.readFully(bArr, i5, i6);
    }
}
