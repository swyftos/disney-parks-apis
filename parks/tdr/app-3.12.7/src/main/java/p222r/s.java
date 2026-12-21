package p222r;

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
import p171n.T;

/* JADX INFO: compiled from: RequestMonitor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f<Void>> f50929b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: compiled from: RequestMonitor.java */
    static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<Void> f50930a = c.a(new c.InterfaceC0199c() { // from class: r.r
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return s.a.a(this.f50927a, aVar);
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c.a<Void> f50931b;

        a() {
        }

        public static /* synthetic */ Object a(a aVar, c.a aVar2) {
            aVar.f50931b = aVar2;
            return "RequestCompleteListener[" + aVar + "]";
        }

        private void b() {
            c.a<Void> aVar = this.f50931b;
            if (aVar != null) {
                aVar.c(null);
                this.f50931b = null;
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
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
            b();
        }
    }

    public s(boolean z10) {
        this.f50928a = z10;
    }

    public static /* synthetic */ void a(s sVar, a aVar, f fVar) {
        sVar.getClass();
        Log.d("RequestMonitor", "RequestListener " + aVar + " done " + sVar);
        sVar.f50929b.remove(fVar);
    }

    public static /* synthetic */ Void b(List list) {
        return null;
    }

    private CameraCaptureSession.CaptureCallback c() {
        final a aVar = new a();
        final f<Void> fVar = aVar.f50930a;
        this.f50929b.add(fVar);
        Log.d("RequestMonitor", "RequestListener " + aVar + " monitoring " + this);
        fVar.i(new Runnable() { // from class: r.p
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f50924a, aVar, fVar);
            }
        }, p326z.a.a());
        return aVar;
    }

    public CameraCaptureSession.CaptureCallback d(CameraCaptureSession.CaptureCallback captureCallback) {
        return f() ? T.b(c(), captureCallback) : captureCallback;
    }

    public f<Void> e() {
        return this.f50929b.isEmpty() ? n.p(null) : n.s(n.x(n.w(new ArrayList(this.f50929b)), new p131k.a() { // from class: r.q
            @Override // p131k.a
            public final Object apply(Object obj) {
                return s.b((List) obj);
            }
        }, p326z.a.a()));
    }

    public boolean f() {
        return this.f50928a;
    }

    public void g() {
        LinkedList linkedList = new LinkedList(this.f50929b);
        while (!linkedList.isEmpty()) {
            f fVar = (f) linkedList.poll();
            Objects.requireNonNull(fVar);
            fVar.cancel(true);
        }
    }
}
