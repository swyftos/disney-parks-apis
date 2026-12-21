package p196p;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import p146l0.h;

/* JADX INFO: compiled from: OutputConfigurationCompatApi33Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o extends n {
    o(int i10, Surface surface) {
        this(new OutputConfiguration(i10, surface));
    }

    static o k(OutputConfiguration outputConfiguration) {
        return new o(outputConfiguration);
    }

    @Override // p196p.l, p196p.p, p.k.a
    public /* bridge */ /* synthetic */ Surface a() {
        return super.a();
    }

    @Override // p196p.p, p.k.a
    public void b(long j10) {
        if (j10 == -1) {
            return;
        }
        ((OutputConfiguration) h()).setStreamUseCase(j10);
    }

    @Override // p196p.m, p196p.p, p.k.a
    public /* bridge */ /* synthetic */ void c(Surface surface) {
        super.c(surface);
    }

    @Override // p196p.n, p196p.p, p.k.a
    public void d(long j10) {
        ((OutputConfiguration) h()).setDynamicRangeProfile(j10);
    }

    @Override // p196p.n, p196p.p, p.k.a
    public /* bridge */ /* synthetic */ void e(String str) {
        super.e(str);
    }

    @Override // p196p.p
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p196p.m, p196p.p, p.k.a
    public /* bridge */ /* synthetic */ void f() {
        super.f();
    }

    @Override // p196p.p, p.k.a
    public void g(int i10) {
        ((OutputConfiguration) h()).setMirrorMode(i10);
    }

    @Override // p196p.n, p196p.m, p196p.l, p196p.p, p.k.a
    public Object h() {
        h.a(this.f49816a instanceof OutputConfiguration);
        return this.f49816a;
    }

    @Override // p196p.p
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    o(Object obj) {
        super(obj);
    }
}
