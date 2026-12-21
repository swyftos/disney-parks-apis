package p171n;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p183o.b;
import p183o.d;

/* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class S1 extends H1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<H1.c> f48313a;

    S1(List<H1.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f48313a = arrayList;
        arrayList.addAll(list);
    }

    static H1.c w(H1.c... cVarArr) {
        return new S1(Arrays.asList(cVarArr));
    }

    @Override // n.H1.c
    public void o(H1 h10) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().o(h10);
        }
    }

    @Override // n.H1.c
    public void p(H1 h10) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().p(h10);
        }
    }

    @Override // n.H1.c
    public void q(H1 h10) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().q(h10);
        }
    }

    @Override // n.H1.c
    public void r(H1 h10) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().r(h10);
        }
    }

    @Override // n.H1.c
    public void s(H1 h10) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().s(h10);
        }
    }

    @Override // n.H1.c
    public void t(H1 h10) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().t(h10);
        }
    }

    @Override // n.H1.c
    void u(H1 h10) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().u(h10);
        }
    }

    @Override // n.H1.c
    public void v(H1 h10, Surface surface) {
        Iterator<H1.c> it = this.f48313a.iterator();
        while (it.hasNext()) {
            it.next().v(h10, surface);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
    static class a extends H1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f48314a;

        a(CameraCaptureSession.StateCallback stateCallback) {
            this.f48314a = stateCallback;
        }

        @Override // n.H1.c
        public void o(H1 h10) {
            this.f48314a.onActive(h10.k().c());
        }

        @Override // n.H1.c
        public void p(H1 h10) {
            d.a(this.f48314a, h10.k().c());
        }

        @Override // n.H1.c
        public void q(H1 h10) {
            this.f48314a.onClosed(h10.k().c());
        }

        @Override // n.H1.c
        public void r(H1 h10) {
            this.f48314a.onConfigureFailed(h10.k().c());
        }

        @Override // n.H1.c
        public void s(H1 h10) {
            this.f48314a.onConfigured(h10.k().c());
        }

        @Override // n.H1.c
        public void t(H1 h10) {
            this.f48314a.onReady(h10.k().c());
        }

        @Override // n.H1.c
        public void v(H1 h10, Surface surface) {
            b.a(this.f48314a, h10.k().c(), surface);
        }

        a(List<CameraCaptureSession.StateCallback> list) {
            this(L0.a(list));
        }

        @Override // n.H1.c
        void u(H1 h10) {
        }
    }
}
