package K;

import androidx.camera.core.impl.CameraControlInternal;
import java.util.Collection;
import p098u.o0;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p112x.c0;
import p117y.p;

/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class h implements InterfaceC1464z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1464z f1507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f1508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f1509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o0.b f1510d;

    h(InterfaceC1464z interfaceC1464z, o0.b bVar, e.a aVar) {
        this.f1507a = interfaceC1464z;
        this.f1510d = bVar;
        this.f1508b = new n(interfaceC1464z.d(), aVar);
        this.f1509c = new o(interfaceC1464z.k());
    }

    @Override // u.o0.b
    public void c(o0 o0Var) {
        p.a();
        this.f1510d.c(o0Var);
    }

    @Override // p112x.InterfaceC1464z
    public CameraControlInternal d() {
        return this.f1508b;
    }

    @Override // u.o0.b
    public void g(o0 o0Var) {
        p.a();
        this.f1510d.g(o0Var);
    }

    @Override // u.o0.b
    public void h(o0 o0Var) {
        p.a();
        this.f1510d.h(o0Var);
    }

    @Override // p112x.InterfaceC1464z
    public void i(Collection<o0> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p112x.InterfaceC1464z
    public void j(Collection<o0> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p112x.InterfaceC1464z
    public InterfaceC1463y k() {
        return this.f1509c;
    }

    @Override // p112x.InterfaceC1464z
    public c0<InterfaceC1464z.a> n() {
        return this.f1507a.n();
    }

    @Override // u.o0.b
    public void o(o0 o0Var) {
        p.a();
        this.f1510d.o(o0Var);
    }

    @Override // p112x.InterfaceC1464z
    public boolean p() {
        return false;
    }

    void r(int i5) {
        this.f1509c.m(i5);
    }
}
