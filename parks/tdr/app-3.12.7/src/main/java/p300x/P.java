package p300x;

import android.util.Size;
import androidx.p013lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.Executor;
import p261u.q0;

/* JADX INFO: compiled from: ForwardingCameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class P implements InterfaceC5676y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC5676y f59946a;

    public P(InterfaceC5676y interfaceC5676y) {
        this.f59946a = interfaceC5676y;
    }

    @Override // p261u.InterfaceC5142n
    public int a() {
        return this.f59946a.a();
    }

    @Override // p300x.InterfaceC5676y
    public String b() {
        return this.f59946a.b();
    }

    @Override // p300x.InterfaceC5676y
    public void c(Executor executor, AbstractC5660h abstractC5660h) {
        this.f59946a.c(executor, abstractC5660h);
    }

    @Override // p261u.InterfaceC5142n
    public int d() {
        return this.f59946a.d();
    }

    @Override // p300x.InterfaceC5676y
    public List<Size> e(int i10) {
        return this.f59946a.e(i10);
    }

    @Override // p300x.InterfaceC5676y
    public k0 f() {
        return this.f59946a.f();
    }

    @Override // p300x.InterfaceC5676y
    public List<Size> g(int i10) {
        return this.f59946a.g(i10);
    }

    @Override // p300x.InterfaceC5676y
    public void h(AbstractC5660h abstractC5660h) {
        this.f59946a.h(abstractC5660h);
    }

    @Override // p300x.InterfaceC5676y
    public InterfaceC5676y i() {
        return this.f59946a.i();
    }

    @Override // p261u.InterfaceC5142n
    public String j() {
        return this.f59946a.j();
    }

    @Override // p261u.InterfaceC5142n
    public int k(int i10) {
        return this.f59946a.k(i10);
    }

    @Override // p261u.InterfaceC5142n
    public LiveData<q0> l() {
        return this.f59946a.l();
    }
}
