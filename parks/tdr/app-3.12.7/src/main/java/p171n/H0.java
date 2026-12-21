package p171n;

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
import p146l0.h;
import p261u.O;
import p300x.AbstractC5660h;
import p300x.C5662j;
import p300x.l0;
import p300x.r0;
import p300x.w0;

/* JADX INFO: compiled from: Camera2RequestProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class H0 implements l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C4563a1 f48138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<r0> f48139c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile w f48141e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f48137a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f48140d = false;

    /* JADX INFO: compiled from: Camera2RequestProcessor.java */
    private class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l0.a f48142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l0.b f48143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f48144c;

        a(l0.b bVar, l0.a aVar, boolean z10) {
            this.f48142a = aVar;
            this.f48143b = bVar;
            this.f48144c = z10;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
            this.f48142a.onCaptureBufferLost(this.f48143b, j10, H0.this.h(surface));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            this.f48142a.onCaptureCompleted(this.f48143b, new C4576f(totalCaptureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            this.f48142a.onCaptureFailed(this.f48143b, new C4573e(C5662j.a.ERROR, captureFailure));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            this.f48142a.onCaptureProgressed(this.f48143b, new C4576f(captureResult));
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            if (this.f48144c) {
                this.f48142a.onCaptureSequenceAborted(i10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            if (this.f48144c) {
                this.f48142a.onCaptureSequenceCompleted(i10, j10);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            this.f48142a.onCaptureStarted(this.f48143b, j11, j10);
        }
    }

    public H0(C4563a1 c4563a1, List<r0> list) {
        h.b(c4563a1.f48405i == C4563a1.c.OPENED, "CaptureSession state must be OPENED. Current state:" + c4563a1.f48405i);
        this.f48138b = c4563a1;
        this.f48139c = Collections.unmodifiableList(new ArrayList(list));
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

    private DeferrableSurface i(int i10) {
        synchronized (this.f48137a) {
            try {
                List<r0> list = this.f48139c;
                if (list == null) {
                    return null;
                }
                for (r0 r0Var : list) {
                    if (r0Var.q() == i10) {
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

    @Override // p300x.l0
    public void a() {
        C4563a1 c4563a1;
        synchronized (this.f48137a) {
            try {
                if (!this.f48140d && (c4563a1 = this.f48138b) != null) {
                    c4563a1.A();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.l0
    public void b() {
        C4563a1 c4563a1;
        synchronized (this.f48137a) {
            try {
                if (!this.f48140d && (c4563a1 = this.f48138b) != null) {
                    c4563a1.n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.l0
    public int c(l0.b bVar, l0.a aVar) {
        return d(Arrays.asList(bVar), aVar);
    }

    @Override // p300x.l0
    public int d(List<l0.b> list, l0.a aVar) {
        synchronized (this.f48137a) {
            try {
                if (!this.f48140d && f(list) && this.f48138b != null) {
                    ArrayList arrayList = new ArrayList();
                    boolean z10 = true;
                    for (l0.b bVar : list) {
                        i.a aVar2 = new i.a();
                        aVar2.u(bVar.getTemplateId());
                        aVar2.r(bVar.getParameters());
                        aVar2.c(S0.f(new a(bVar, aVar, z10)));
                        Iterator<Integer> it = bVar.getTargetOutputConfigIds().iterator();
                        while (it.hasNext()) {
                            aVar2.f(i(it.next().intValue()));
                        }
                        arrayList.add(aVar2.h());
                        z10 = false;
                    }
                    return this.f48138b.w(arrayList);
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.l0
    public int e(l0.b bVar, l0.a aVar) {
        synchronized (this.f48137a) {
            try {
                if (!this.f48140d && j(bVar) && this.f48138b != null) {
                    w.b bVar2 = new w.b();
                    bVar2.w(bVar.getTemplateId());
                    bVar2.s(bVar.getParameters());
                    bVar2.e(S0.f(new a(bVar, aVar, true)));
                    if (this.f48141e != null) {
                        Iterator<AbstractC5660h> it = this.f48141e.j().iterator();
                        while (it.hasNext()) {
                            bVar2.e(it.next());
                        }
                        w0 w0VarJ = this.f48141e.k().j();
                        for (String str : w0VarJ.e()) {
                            bVar2.n(str, w0VarJ.d(str));
                        }
                    }
                    Iterator<Integer> it2 = bVar.getTargetOutputConfigIds().iterator();
                    while (it2.hasNext()) {
                        bVar2.l(i(it2.next().intValue()));
                    }
                    return this.f48138b.y(bVar2.o());
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g() {
        synchronized (this.f48137a) {
            this.f48140d = true;
            this.f48138b = null;
            this.f48141e = null;
            this.f48139c = null;
        }
    }

    int h(Surface surface) {
        synchronized (this.f48137a) {
            try {
                List<r0> list = this.f48139c;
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
        synchronized (this.f48137a) {
            this.f48141e = wVar;
        }
    }
}
