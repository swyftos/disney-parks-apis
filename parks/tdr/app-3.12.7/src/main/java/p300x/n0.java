package p300x;

import B.e;
import androidx.camera.core.impl.f;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.t;
import p261u.q0;
import p313y.o;

/* JADX INFO: compiled from: RestrictedCameraInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n0 extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC5676y f60030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q0 f60031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f60032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f60033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f60034f;

    public n0(InterfaceC5676y interfaceC5676y, f fVar) {
        super(interfaceC5676y);
        this.f60032d = false;
        this.f60033e = false;
        this.f60030b = interfaceC5676y;
        this.f60034f = fVar;
        this.f60031c = fVar.A(null);
        o(fVar.N());
        n(fVar.T());
    }

    @Override // p300x.P, p300x.InterfaceC5676y
    public InterfaceC5676y i() {
        return this.f60030b;
    }

    @Override // p300x.P, p261u.InterfaceC5142n
    public LiveData<q0> l() {
        return !o.a(this.f60031c, 0) ? new t(e.e(1.0f, 1.0f, 1.0f, 0.0f)) : this.f60030b.l();
    }

    public f m() {
        return this.f60034f;
    }

    public void n(boolean z10) {
        this.f60033e = z10;
    }

    public void o(boolean z10) {
        this.f60032d = z10;
    }
}
