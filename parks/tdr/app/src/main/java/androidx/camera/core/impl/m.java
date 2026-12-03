package androidx.camera.core.impl;

import android.graphics.Rect;
import java.util.List;
import p098u.G;
import p108w.InterfaceC1414j;

/* JADX INFO: compiled from: ForwardingCameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m implements CameraControlInternal {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraControlInternal f7496b;

    public m(CameraControlInternal cameraControlInternal) {
        this.f7496b = cameraControlInternal;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(w.b bVar) {
        this.f7496b.a(bVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> b(List<i> list, int i5, int i6) {
        return this.f7496b.b(list, i5, i6);
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> c(float f5) {
        return this.f7496b.c(f5);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Rect d() {
        return this.f7496b.d();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void e(int i5) {
        this.f7496b.e(i5);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public k f() {
        return this.f7496b.f();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void g(G.i iVar) {
        this.f7496b.g(iVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void h(k kVar) {
        this.f7496b.h(kVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<InterfaceC1414j> i(int i5, int i6) {
        return this.f7496b.i(i5, i6);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void j() {
        this.f7496b.j();
    }
}
