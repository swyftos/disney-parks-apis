package p112x;

import android.util.Size;
import androidx.p005lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.Executor;
import p098u.q0;

/* JADX INFO: compiled from: ForwardingCameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class P implements InterfaceC1463y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1463y f21151a;

    public P(InterfaceC1463y interfaceC1463y) {
        this.f21151a = interfaceC1463y;
    }

    @Override // p098u.InterfaceC1393n
    public int a() {
        return this.f21151a.a();
    }

    @Override // p112x.InterfaceC1463y
    public String b() {
        return this.f21151a.b();
    }

    @Override // p112x.InterfaceC1463y
    public void c(Executor executor, AbstractC1447h abstractC1447h) {
        this.f21151a.c(executor, abstractC1447h);
    }

    @Override // p098u.InterfaceC1393n
    public int d() {
        return this.f21151a.d();
    }

    @Override // p112x.InterfaceC1463y
    public List<Size> e(int i5) {
        return this.f21151a.e(i5);
    }

    @Override // p112x.InterfaceC1463y
    public k0 f() {
        return this.f21151a.f();
    }

    @Override // p112x.InterfaceC1463y
    public List<Size> g(int i5) {
        return this.f21151a.g(i5);
    }

    @Override // p112x.InterfaceC1463y
    public void h(AbstractC1447h abstractC1447h) {
        this.f21151a.h(abstractC1447h);
    }

    @Override // p112x.InterfaceC1463y
    public InterfaceC1463y i() {
        return this.f21151a.i();
    }

    @Override // p098u.InterfaceC1393n
    public String j() {
        return this.f21151a.j();
    }

    @Override // p098u.InterfaceC1393n
    public int k(int i5) {
        return this.f21151a.k(i5);
    }

    @Override // p098u.InterfaceC1393n
    public LiveData<q0> l() {
        return this.f21151a.l();
    }
}
