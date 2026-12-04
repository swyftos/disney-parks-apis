package p074p;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import p062m0.h;

/* JADX INFO: compiled from: OutputConfigurationCompatApi33Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o extends n {
    o(int i5, Surface surface) {
        this(new OutputConfiguration(i5, surface));
    }

    static o k(OutputConfiguration outputConfiguration) {
        return new o(outputConfiguration);
    }

    @Override // p074p.l, p074p.p, p.k.a
    public /* bridge */ /* synthetic */ Surface a() {
        return super.a();
    }

    @Override // p074p.p, p.k.a
    public void b(long j5) {
        if (j5 == -1) {
            return;
        }
        ((OutputConfiguration) h()).setStreamUseCase(j5);
    }

    @Override // p074p.m, p074p.p, p.k.a
    public /* bridge */ /* synthetic */ void c(Surface surface) {
        super.c(surface);
    }

    @Override // p074p.n, p074p.p, p.k.a
    public void d(long j5) {
        ((OutputConfiguration) h()).setDynamicRangeProfile(j5);
    }

    @Override // p074p.n, p074p.p, p.k.a
    public /* bridge */ /* synthetic */ void e(String str) {
        super.e(str);
    }

    @Override // p074p.p
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p074p.m, p074p.p, p.k.a
    public /* bridge */ /* synthetic */ void f() {
        super.f();
    }

    @Override // p074p.p, p.k.a
    public void g(int i5) {
        ((OutputConfiguration) h()).setMirrorMode(i5);
    }

    @Override // p074p.n, p074p.m, p074p.l, p074p.p, p.k.a
    public Object h() {
        h.a(this.f19265a instanceof OutputConfiguration);
        return this.f19265a;
    }

    @Override // p074p.p
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    o(Object obj) {
        super(obj);
    }
}
