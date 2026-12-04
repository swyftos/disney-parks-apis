package p066n;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p070o.b;
import p070o.d;

/* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class S1 extends H1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<H1.c> f18565a;

    S1(List<H1.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f18565a = arrayList;
        arrayList.addAll(list);
    }

    static H1.c w(H1.c... cVarArr) {
        return new S1(Arrays.asList(cVarArr));
    }

    @Override // n.H1.c
    public void o(H1 h5) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().o(h5);
        }
    }

    @Override // n.H1.c
    public void p(H1 h5) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().p(h5);
        }
    }

    @Override // n.H1.c
    public void q(H1 h5) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().q(h5);
        }
    }

    @Override // n.H1.c
    public void r(H1 h5) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().r(h5);
        }
    }

    @Override // n.H1.c
    public void s(H1 h5) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().s(h5);
        }
    }

    @Override // n.H1.c
    public void t(H1 h5) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().t(h5);
        }
    }

    @Override // n.H1.c
    void u(H1 h5) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().u(h5);
        }
    }

    @Override // n.H1.c
    public void v(H1 h5, Surface surface) {
        Iterator<H1.c> it = this.f18565a.iterator();
        while (it.hasNext()) {
            it.next().v(h5, surface);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
    static class a extends H1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f18566a;

        a(CameraCaptureSession.StateCallback stateCallback) {
            this.f18566a = stateCallback;
        }

        @Override // n.H1.c
        public void o(H1 h5) {
            this.f18566a.onActive(h5.k().c());
        }

        @Override // n.H1.c
        public void p(H1 h5) {
            d.a(this.f18566a, h5.k().c());
        }

        @Override // n.H1.c
        public void q(H1 h5) {
            this.f18566a.onClosed(h5.k().c());
        }

        @Override // n.H1.c
        public void r(H1 h5) {
            this.f18566a.onConfigureFailed(h5.k().c());
        }

        @Override // n.H1.c
        public void s(H1 h5) {
            this.f18566a.onConfigured(h5.k().c());
        }

        @Override // n.H1.c
        public void t(H1 h5) {
            this.f18566a.onReady(h5.k().c());
        }

        @Override // n.H1.c
        public void v(H1 h5, Surface surface) {
            b.a(this.f18566a, h5.k().c(), surface);
        }

        a(List<CameraCaptureSession.StateCallback> list) {
            this(L0.a(list));
        }

        @Override // n.H1.c
        void u(H1 h5) {
        }
    }
}
