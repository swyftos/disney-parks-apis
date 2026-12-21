package p300x;

import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.f;
import java.util.Collection;
import p261u.InterfaceC5137i;
import p261u.InterfaceC5142n;
import p261u.o0;

/* JADX INFO: renamed from: x.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraInternal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface InterfaceC5677z extends InterfaceC5137i, o0.b {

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
        private final boolean f60107a;

        a(boolean z10) {
            this.f60107a = z10;
        }

        boolean b() {
            return this.f60107a;
        }
    }

    @Override // p261u.InterfaceC5137i
    default CameraControl a() {
        return d();
    }

    @Override // p261u.InterfaceC5137i
    default InterfaceC5142n b() {
        return k();
    }

    CameraControlInternal d();

    default f e() {
        return C5673v.a();
    }

    void i(Collection<o0> collection);

    void j(Collection<o0> collection);

    InterfaceC5676y k();

    default boolean l() {
        return b().d() == 0;
    }

    c0<a> n();

    default boolean p() {
        return true;
    }

    default void f(boolean z10) {
    }

    default void m(f fVar) {
    }

    default void q(boolean z10) {
    }
}
