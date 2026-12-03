package p112x;

import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.f;
import java.util.Collection;
import p098u.InterfaceC1388i;
import p098u.InterfaceC1393n;
import p098u.o0;

/* JADX INFO: renamed from: x.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraInternal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface InterfaceC1464z extends InterfaceC1388i, o0.b {

    /* JADX INFO: renamed from: x.z$a */
    /* JADX INFO: compiled from: CameraInternal.java */
    public enum a {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f21312a;

        a(boolean z4) {
            this.f21312a = z4;
        }

        boolean b() {
            return this.f21312a;
        }
    }

    @Override // p098u.InterfaceC1388i
    default CameraControl a() {
        return d();
    }

    @Override // p098u.InterfaceC1388i
    default InterfaceC1393n b() {
        return k();
    }

    CameraControlInternal d();

    default f e() {
        return C1460v.a();
    }

    void i(Collection<o0> collection);

    void j(Collection<o0> collection);

    InterfaceC1463y k();

    default boolean l() {
        return b().d() == 0;
    }

    c0<a> n();

    default boolean p() {
        return true;
    }

    default void f(boolean z4) {
    }

    default void m(f fVar) {
    }

    default void q(boolean z4) {
    }
}
