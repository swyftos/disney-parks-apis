package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.CameraControl;
import java.util.Collections;
import java.util.List;
import p098u.G;
import p108w.InterfaceC1414j;
import p112x.C1449j;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface CameraControlInternal extends CameraControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CameraControlInternal f7383a = new b();

    public static final class CameraControlException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private C1449j f7384a;

        public CameraControlException(C1449j c1449j) {
            this.f7384a = c1449j;
        }
    }

    class a implements InterfaceC1414j {
        a() {
        }

        @Override // p108w.InterfaceC1414j
        public com.google.common.util.concurrent.f<Void> a() {
            return A.n.p(null);
        }

        @Override // p108w.InterfaceC1414j
        public com.google.common.util.concurrent.f<Void> b() {
            return A.n.p(null);
        }
    }

    public interface c {
        void a();

        void b(List<i> list);
    }

    void a(w.b bVar);

    com.google.common.util.concurrent.f<List<Void>> b(List<i> list, int i5, int i6);

    Rect d();

    void e(int i5);

    k f();

    void h(k kVar);

    default com.google.common.util.concurrent.f<InterfaceC1414j> i(int i5, int i6) {
        return A.n.p(new a());
    }

    void j();

    class b implements CameraControlInternal {
        b() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public com.google.common.util.concurrent.f<List<Void>> b(List<i> list, int i5, int i6) {
            return A.n.p(Collections.EMPTY_LIST);
        }

        @Override // androidx.camera.core.CameraControl
        public com.google.common.util.concurrent.f<Void> c(float f5) {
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
        public void e(int i5) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void h(k kVar) {
        }
    }

    default void g(G.i iVar) {
    }
}
