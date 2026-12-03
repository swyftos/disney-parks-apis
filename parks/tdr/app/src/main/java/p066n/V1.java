package p066n;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import androidx.p005lifecycle.LiveData;
import androidx.p005lifecycle.t;
import java.util.Objects;
import java.util.concurrent.Executor;
import p070o.k;
import p084r.g;
import p117y.p;

/* JADX INFO: compiled from: TorchControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class V1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1271t f18573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<Integer> f18574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f18576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c.a<Void> f18578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f18579g;

    V1(C1271t c1271t, k kVar, Executor executor) {
        this.f18573a = c1271t;
        this.f18576d = executor;
        Objects.requireNonNull(kVar);
        this.f18575c = g.a(new W(kVar));
        this.f18574b = new t<>(0);
        c1271t.u(new C1271t.c() { // from class: n.U1
            @Override // p066n.C1271t.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return V1.a(this.f18570a, totalCaptureResult);
            }
        });
    }

    public static /* synthetic */ boolean a(V1 v4, TotalCaptureResult totalCaptureResult) {
        if (v4.f18578f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == v4.f18579g) {
                v4.f18578f.c(null);
                v4.f18578f = null;
            }
        }
        return false;
    }

    private <T> void e(t<T> tVar, T t5) {
        if (p.c()) {
            tVar.p(t5);
        } else {
            tVar.m(t5);
        }
    }

    void b(c.a<Void> aVar, boolean z4) {
        if (!this.f18575c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.f18577e) {
                e(this.f18574b, 0);
                if (aVar != null) {
                    aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                    return;
                }
                return;
            }
            this.f18579g = z4;
            this.f18573a.x(z4);
            e(this.f18574b, Integer.valueOf(z4 ? 1 : 0));
            c.a<Void> aVar2 = this.f18578f;
            if (aVar2 != null) {
                aVar2.f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.f18578f = aVar;
        }
    }

    LiveData<Integer> c() {
        return this.f18574b;
    }

    void d(boolean z4) {
        if (this.f18577e == z4) {
            return;
        }
        this.f18577e = z4;
        if (z4) {
            return;
        }
        if (this.f18579g) {
            this.f18579g = false;
            this.f18573a.x(false);
            e(this.f18574b, 0);
        }
        c.a<Void> aVar = this.f18578f;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f18578f = null;
        }
    }
}
