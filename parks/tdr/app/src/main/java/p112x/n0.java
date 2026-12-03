package p112x;

import B.e;
import androidx.camera.core.impl.f;
import androidx.p005lifecycle.LiveData;
import androidx.p005lifecycle.t;
import p098u.q0;
import p117y.o;

/* JADX INFO: compiled from: RestrictedCameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n0 extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1463y f21235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q0 f21236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f21239f;

    public n0(InterfaceC1463y interfaceC1463y, f fVar) {
        super(interfaceC1463y);
        this.f21237d = false;
        this.f21238e = false;
        this.f21235b = interfaceC1463y;
        this.f21239f = fVar;
        this.f21236c = fVar.A(null);
        o(fVar.N());
        n(fVar.T());
    }

    @Override // p112x.P, p112x.InterfaceC1463y
    public InterfaceC1463y i() {
        return this.f21235b;
    }

    @Override // p112x.P, p098u.InterfaceC1393n
    public LiveData<q0> l() {
        return !o.a(this.f21236c, 0) ? new t(e.e(1.0f, 1.0f, 1.0f, 0.0f)) : this.f21235b.l();
    }

    public f m() {
        return this.f21239f;
    }

    public void n(boolean z4) {
        this.f21238e = z4;
    }

    public void o(boolean z4) {
        this.f21237d = z4;
    }
}
