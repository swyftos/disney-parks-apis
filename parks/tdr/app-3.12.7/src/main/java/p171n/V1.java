package p171n;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.t;
import java.util.Objects;
import java.util.concurrent.Executor;
import p183o.k;
import p222r.g;
import p313y.p;

/* JADX INFO: compiled from: TorchControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class V1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C4617t f48321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<Integer> f48322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f48323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f48324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f48325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c.a<Void> f48326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f48327g;

    V1(C4617t c4617t, k kVar, Executor executor) {
        this.f48321a = c4617t;
        this.f48324d = executor;
        Objects.requireNonNull(kVar);
        this.f48323c = g.a(new W(kVar));
        this.f48322b = new t<>(0);
        c4617t.u(new C4617t.c() { // from class: n.U1
            @Override // p171n.C4617t.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return V1.a(this.f48318a, totalCaptureResult);
            }
        });
    }

    public static /* synthetic */ boolean a(V1 v10, TotalCaptureResult totalCaptureResult) {
        if (v10.f48326f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == v10.f48327g) {
                v10.f48326f.c(null);
                v10.f48326f = null;
            }
        }
        return false;
    }

    private <T> void e(t<T> tVar, T t10) {
        if (p.c()) {
            tVar.p(t10);
        } else {
            tVar.m(t10);
        }
    }

    void b(c.a<Void> aVar, boolean z10) {
        if (!this.f48323c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.f48325e) {
                e(this.f48322b, 0);
                if (aVar != null) {
                    aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                    return;
                }
                return;
            }
            this.f48327g = z10;
            this.f48321a.x(z10);
            e(this.f48322b, Integer.valueOf(z10 ? 1 : 0));
            c.a<Void> aVar2 = this.f48326f;
            if (aVar2 != null) {
                aVar2.f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.f48326f = aVar;
        }
    }

    LiveData<Integer> c() {
        return this.f48322b;
    }

    void d(boolean z10) {
        if (this.f48325e == z10) {
            return;
        }
        this.f48325e = z10;
        if (z10) {
            return;
        }
        if (this.f48327g) {
            this.f48327g = false;
            this.f48321a.x(false);
            e(this.f48322b, 0);
        }
        c.a<Void> aVar = this.f48326f;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f48326f = null;
        }
    }
}
