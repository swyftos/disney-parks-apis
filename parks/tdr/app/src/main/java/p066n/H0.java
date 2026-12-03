package p066n;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import p062m0.h;
import p098u.O;
import p112x.AbstractC1447h;
import p112x.C1449j;
import p112x.l0;
import p112x.r0;
import p112x.w0;

/* JADX INFO: compiled from: Camera2RequestProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class H0 implements l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C1217a1 f18390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<r0> f18391c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile w f18393e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18389a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f18392d = false;

    /* JADX INFO: compiled from: Camera2RequestProcessor.java */
    private class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l0.a f18394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l0.b f18395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f18396c;

        a(l0.b bVar, l0.a aVar, boolean z4) {
            this.f18394a = aVar;
            this.f18395b = bVar;
            this.f18396c = z4;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j5) {
            this.f18394a.onCaptureBufferLost(this.f18395b, j5, H0.this.h(surface));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.f18394a.onCaptureCompleted(this.f18395b, new C1230f(totalCaptureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            this.f18394a.onCaptureFailed(this.f18395b, new C1227e(C1449j.a.ERROR, captureFailure));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            this.f18394a.onCaptureProgressed(this.f18395b, new C1230f(captureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i5) {
            if (this.f18396c) {
                this.f18394a.onCaptureSequenceAborted(i5);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i5, long j5) {
            if (this.f18396c) {
                this.f18394a.onCaptureSequenceCompleted(i5, j5);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j5, long j6) {
            this.f18394a.onCaptureStarted(this.f18395b, j6, j5);
        }
    }

    public H0(C1217a1 c1217a1, List<r0> list) {
        h.b(c1217a1.f18657i == C1217a1.c.OPENED, "CaptureSession state must be OPENED. Current state:" + c1217a1.f18657i);
        this.f18390b = c1217a1;
        this.f18391c = Collections.unmodifiableList(new ArrayList(list));
    }

    private boolean f(List<l0.b> list) {
        Iterator<l0.b> it = list.iterator();
        while (it.hasNext()) {
            if (!j(it.next())) {
                return false;
            }
        }
        return true;
    }

    private DeferrableSurface i(int i5) {
        synchronized (this.f18389a) {
            try {
                List<r0> list = this.f18391c;
                if (list == null) {
                    return null;
                }
                for (r0 r0Var : list) {
                    if (r0Var.q() == i5) {
                        return r0Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean j(l0.b bVar) {
        if (bVar.getTargetOutputConfigIds().isEmpty()) {
            O.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: empty targetOutputConfigIds");
            return false;
        }
        for (Integer num : bVar.getTargetOutputConfigIds()) {
            if (i(num.intValue()) == null) {
                O.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: targetOutputConfigId(" + num + ") is not a valid id");
                return false;
            }
        }
        return true;
    }

    @Override // p112x.l0
    public void a() {
        C1217a1 c1217a1;
        synchronized (this.f18389a) {
            try {
                if (!this.f18392d && (c1217a1 = this.f18390b) != null) {
                    c1217a1.A();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.l0
    public void b() {
        C1217a1 c1217a1;
        synchronized (this.f18389a) {
            try {
                if (!this.f18392d && (c1217a1 = this.f18390b) != null) {
                    c1217a1.n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.l0
    public int c(l0.b bVar, l0.a aVar) {
        return d(Arrays.asList(bVar), aVar);
    }

    @Override // p112x.l0
    public int d(List<l0.b> list, l0.a aVar) {
        synchronized (this.f18389a) {
            try {
                if (!this.f18392d && f(list) && this.f18390b != null) {
                    ArrayList arrayList = new ArrayList();
                    boolean z4 = true;
                    for (l0.b bVar : list) {
                        i.a aVar2 = new i.a();
                        aVar2.u(bVar.getTemplateId());
                        aVar2.r(bVar.getParameters());
                        aVar2.c(S0.f(new a(bVar, aVar, z4)));
                        Iterator<Integer> it = bVar.getTargetOutputConfigIds().iterator();
                        while (it.hasNext()) {
                            aVar2.f(i(it.next().intValue()));
                        }
                        arrayList.add(aVar2.h());
                        z4 = false;
                    }
                    return this.f18390b.w(arrayList);
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.l0
    public int e(l0.b bVar, l0.a aVar) {
        synchronized (this.f18389a) {
            try {
                if (!this.f18392d && j(bVar) && this.f18390b != null) {
                    w.b bVar2 = new w.b();
                    bVar2.w(bVar.getTemplateId());
                    bVar2.s(bVar.getParameters());
                    bVar2.e(S0.f(new a(bVar, aVar, true)));
                    if (this.f18393e != null) {
                        Iterator<AbstractC1447h> it = this.f18393e.j().iterator();
                        while (it.hasNext()) {
                            bVar2.e(it.next());
                        }
                        w0 w0VarJ = this.f18393e.k().j();
                        for (String str : w0VarJ.e()) {
                            bVar2.n(str, w0VarJ.d(str));
                        }
                    }
                    Iterator<Integer> it2 = bVar.getTargetOutputConfigIds().iterator();
                    while (it2.hasNext()) {
                        bVar2.l(i(it2.next().intValue()));
                    }
                    return this.f18390b.y(bVar2.o());
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g() {
        synchronized (this.f18389a) {
            this.f18392d = true;
            this.f18390b = null;
            this.f18393e = null;
            this.f18391c = null;
        }
    }

    int h(Surface surface) {
        synchronized (this.f18389a) {
            try {
                List<r0> list = this.f18391c;
                if (list == null) {
                    return -1;
                }
                Iterator<r0> it = list.iterator();
                while (it.hasNext()) {
                    r0 next = it.next();
                    try {
                        if (next.j().get() == surface) {
                            return next.q();
                        }
                        continue;
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(w wVar) {
        synchronized (this.f18389a) {
            this.f18393e = wVar;
        }
    }
}
