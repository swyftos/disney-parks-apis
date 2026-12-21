package K;

import androidx.camera.core.impl.CameraControlInternal;
import java.util.Collection;
import p261u.o0;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p300x.c0;
import p313y.p;

/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class h implements InterfaceC5677z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC5677z f4389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f4390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f4391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o0.b f4392d;

    h(InterfaceC5677z interfaceC5677z, o0.b bVar, e.a aVar) {
        this.f4389a = interfaceC5677z;
        this.f4392d = bVar;
        this.f4390b = new n(interfaceC5677z.d(), aVar);
        this.f4391c = new o(interfaceC5677z.k());
    }

    @Override // u.o0.b
    public void c(o0 o0Var) {
        p.a();
        this.f4392d.c(o0Var);
    }

    @Override // p300x.InterfaceC5677z
    public CameraControlInternal d() {
        return this.f4390b;
    }

    @Override // u.o0.b
    public void g(o0 o0Var) {
        p.a();
        this.f4392d.g(o0Var);
    }

    @Override // u.o0.b
    public void h(o0 o0Var) {
        p.a();
        this.f4392d.h(o0Var);
    }

    @Override // p300x.InterfaceC5677z
    public void i(Collection<o0> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p300x.InterfaceC5677z
    public void j(Collection<o0> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // p300x.InterfaceC5677z
    public InterfaceC5676y k() {
        return this.f4391c;
    }

    @Override // p300x.InterfaceC5677z
    public c0<InterfaceC5677z.a> n() {
        return this.f4389a.n();
    }

    @Override // u.o0.b
    public void o(o0 o0Var) {
        p.a();
        this.f4392d.o(o0Var);
    }

    @Override // p300x.InterfaceC5677z
    public boolean p() {
        return false;
    }

    void r(int i10) {
        this.f4391c.m(i10);
    }
}
