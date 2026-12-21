package androidx.camera.core.impl;

import android.graphics.Rect;
import java.util.List;
import p261u.G;
import p287w.InterfaceC5422j;

/* JADX INFO: compiled from: ForwardingCameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class m implements CameraControlInternal {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraControlInternal f16848b;

    public m(CameraControlInternal cameraControlInternal) {
        this.f16848b = cameraControlInternal;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(w.b bVar) {
        this.f16848b.a(bVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> b(List<i> list, int i10, int i11) {
        return this.f16848b.b(list, i10, i11);
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> c(float f10) {
        return this.f16848b.c(f10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Rect d() {
        return this.f16848b.d();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void e(int i10) {
        this.f16848b.e(i10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public k f() {
        return this.f16848b.f();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void g(G.i iVar) {
        this.f16848b.g(iVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void h(k kVar) {
        this.f16848b.h(kVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<InterfaceC5422j> i(int i10, int i11) {
        return this.f16848b.i(i10, i11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void j() {
        this.f16848b.j();
    }
}
