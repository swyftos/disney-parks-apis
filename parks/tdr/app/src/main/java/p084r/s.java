package p084r;

import A.n;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import p066n.T;

/* JADX INFO: compiled from: RequestMonitor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f<Void>> f19651b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: compiled from: RequestMonitor.java */
    static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<Void> f19652a = c.a(new c.InterfaceC0083c() { // from class: r.r
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return s.a.a(this.f19649a, aVar);
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c.a<Void> f19653b;

        a() {
        }

        public static /* synthetic */ Object a(a aVar, c.a aVar2) {
            aVar.f19653b = aVar2;
            return "RequestCompleteListener[" + aVar + "]";
        }

        private void b() {
            c.a<Void> aVar = this.f19653b;
            if (aVar != null) {
                aVar.c(null);
                this.f19653b = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i5) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i5, long j5) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j5, long j6) {
            b();
        }
    }

    public s(boolean z4) {
        this.f19650a = z4;
    }

    public static /* synthetic */ void a(s sVar, a aVar, f fVar) {
        sVar.getClass();
        Log.d("RequestMonitor", "RequestListener " + aVar + " done " + sVar);
        sVar.f19651b.remove(fVar);
    }

    public static /* synthetic */ Void b(List list) {
        return null;
    }

    private CameraCaptureSession.CaptureCallback c() {
        final a aVar = new a();
        final f<Void> fVar = aVar.f19652a;
        this.f19651b.add(fVar);
        Log.d("RequestMonitor", "RequestListener " + aVar + " monitoring " + this);
        fVar.b(new Runnable() { // from class: r.p
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f19646a, aVar, fVar);
            }
        }, p122z.a.a());
        return aVar;
    }

    public CameraCaptureSession.CaptureCallback d(CameraCaptureSession.CaptureCallback captureCallback) {
        return f() ? T.b(c(), captureCallback) : captureCallback;
    }

    public f<Void> e() {
        return this.f19651b.isEmpty() ? n.p(null) : n.s(n.x(n.w(new ArrayList(this.f19651b)), new p051k.a() { // from class: r.q
            @Override // p051k.a
            public final Object apply(Object obj) {
                return s.b((List) obj);
            }
        }, p122z.a.a()));
    }

    public boolean f() {
        return this.f19650a;
    }

    public void g() {
        LinkedList linkedList = new LinkedList(this.f19651b);
        while (!linkedList.isEmpty()) {
            f fVar = (f) linkedList.poll();
            Objects.requireNonNull(fVar);
            fVar.cancel(true);
        }
    }
}
