package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.CameraControl;
import java.util.Collections;
import java.util.List;
import p261u.G;
import p287w.InterfaceC5422j;
import p300x.C5662j;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface CameraControlInternal extends CameraControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CameraControlInternal f16735a = new b();

    public static final class CameraControlException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C5662j f16736a;

        public CameraControlException(C5662j c5662j) {
            this.f16736a = c5662j;
        }
    }

    class a implements InterfaceC5422j {
        a() {
        }

        @Override // p287w.InterfaceC5422j
        public com.google.common.util.concurrent.f<Void> a() {
            return A.n.p(null);
        }

        @Override // p287w.InterfaceC5422j
        public com.google.common.util.concurrent.f<Void> b() {
            return A.n.p(null);
        }
    }

    public interface c {
        void a();

        void b(List<i> list);
    }

    void a(w.b bVar);

    com.google.common.util.concurrent.f<List<Void>> b(List<i> list, int i10, int i11);

    Rect d();

    void e(int i10);

    k f();

    void h(k kVar);

    default com.google.common.util.concurrent.f<InterfaceC5422j> i(int i10, int i11) {
        return A.n.p(new a());
    }

    void j();

    class b implements CameraControlInternal {
        b() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public com.google.common.util.concurrent.f<List<Void>> b(List<i> list, int i10, int i11) {
            return A.n.p(Collections.EMPTY_LIST);
        }

        @Override // androidx.camera.core.CameraControl
        public com.google.common.util.concurrent.f<Void> c(float f10) {
            return A.n.p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public Rect d() {
            return new Rect();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public k f() {
            return null;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void j() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void a(w.b bVar) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void e(int i10) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void h(k kVar) {
        }
    }

    default void g(G.i iVar) {
    }
}
