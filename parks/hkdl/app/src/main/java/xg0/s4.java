package xg0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import com.coroutines.InMobileRootLogCallback;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class s4 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ j0 a;

    public s4(j0 j0Var) {
        this.a = j0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0135  */
    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        boolean z;
        int i;
        int i2;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        zg0.e.k(this.a, "Capture completed", new Object[0]);
        s1 s1Var = this.a.e;
        if (s1Var.b.get() != null) {
            int iIncrementAndGet = s1Var.d.incrementAndGet();
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
            zg0.e.a(s1Var, "Torch state is {}", num);
            if (num == null || num.intValue() == 2) {
                if (!s1Var.c.get()) {
                    ((dg0.a) s1Var.b.getAndSet(null)).a(true);
                } else if (iIncrementAndGet > 30) {
                    dg0.a aVar = (dg0.a) s1Var.b.getAndSet(null);
                    s1Var.c.set(true);
                    aVar.a(false);
                }
            } else if (num.intValue() == 3) {
                if (s1Var.c.get()) {
                    ((dg0.a) s1Var.b.getAndSet(null)).a(true);
                } else if (iIncrementAndGet > 30) {
                    dg0.a aVar2 = (dg0.a) s1Var.b.getAndSet(null);
                    s1Var.c.set(false);
                    aVar2.a(false);
                }
            }
        }
        j0 j0Var = this.a;
        v1 v1Var = j0Var.g;
        k2 k2Var = j0Var.j;
        l6 l6Var = j0Var.f;
        v1Var.getClass();
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (num2 == null) {
            zg0.e.n(v1Var, "Focus state is null! This is a bug in device!", new Object[0]);
            z = false;
        } else {
            switch (num2.intValue()) {
                case InMobileRootLogCallback.f2004420442 /* 0 */:
                    zg0.e.k(v1Var, "Focus state: Focus is currently inactive", new Object[0]);
                    int i3 = v1Var.c;
                    if (i3 == 3 || i3 == 1) {
                        k2Var.e(l6Var.e);
                    }
                    z = false;
                    break;
                case 1:
                    zg0.e.k(v1Var, "Focus state: Focus in progress...", new Object[0]);
                    i = v1Var.c;
                    if (i != 3 && i != 1) {
                        k2Var.b(l6Var.e);
                    }
                    z = false;
                    break;
                case InMobileRootLogCallback.f210442 /* 2 */:
                    zg0.e.k(v1Var, "Focus state: Focused", new Object[0]);
                    i2 = v1Var.c;
                    if (i2 != 3 || i2 == 1) {
                        k2Var.e(l6Var.e);
                    }
                    z = false;
                    break;
                case 3:
                    zg0.e.k(v1Var, "Focus state: Active scan in progress...", new Object[0]);
                    zg0.e.k(v1Var, "Focus state: Focus in progress...", new Object[0]);
                    i = v1Var.c;
                    if (i != 3) {
                        k2Var.b(l6Var.e);
                    }
                    z = false;
                    break;
                case 4:
                    zg0.e.k(v1Var, "Focus state: Focus locked", new Object[0]);
                    if (!v1Var.d.get()) {
                        if (v1Var.c != 4) {
                            k2Var.e(l6Var.e);
                        }
                        z = true;
                    }
                    zg0.e.k(v1Var, "Focus state: Focused", new Object[0]);
                    i2 = v1Var.c;
                    if (i2 != 3) {
                        k2Var.e(l6Var.e);
                    } else {
                        k2Var.e(l6Var.e);
                    }
                    z = false;
                    break;
                case 5:
                case 6:
                    zg0.e.k(v1Var, "Focus state: Unfocused", new Object[0]);
                    int i4 = v1Var.c;
                    if (i4 == 3 || i4 == 1) {
                        k2Var.e(l6Var.e);
                        k2Var.a();
                    }
                    if (!v1Var.d.get()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                default:
                    z = false;
                    break;
            }
            v1Var.c = num2.intValue();
        }
        if (z) {
            j0 j0Var2 = this.a;
            j0Var2.getClass();
            try {
                j0Var2.o.set(CaptureRequest.CONTROL_AF_MODE, 4);
                j0Var2.u();
                j0Var2.g.d.set(true);
            } catch (Exception e) {
                zg0.e.m(j0Var2, e, "Failed to resume continuous autofocus", new Object[0]);
            }
        }
        if (zg0.e.d().ordinal() < zg0.e.a.LOG_VERBOSE.ordinal()) {
            return;
        }
        Integer num3 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        if (num3 != null) {
            int iIntValue = num3.intValue();
            if (iIntValue == 0) {
                zg0.e.k(j0.class, "AE inactive", new Object[0]);
            } else if (iIntValue == 1) {
                zg0.e.k(j0.class, "AE searching", new Object[0]);
            } else if (iIntValue == 2) {
                zg0.e.k(j0.class, "AE converged", new Object[0]);
            } else if (iIntValue == 3) {
                zg0.e.k(j0.class, "AE locked", new Object[0]);
            } else if (iIntValue == 4) {
                zg0.e.k(j0.class, "AE flash required", new Object[0]);
            } else if (iIntValue == 5) {
                zg0.e.k(j0.class, "AE precapture", new Object[0]);
            }
        } else {
            zg0.e.k(j0.class, "AE null", new Object[0]);
        }
        zg0.e.k(j0.class, "ISO: {}", totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY));
        zg0.e.k(j0.class, "Exposure time: {}", totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME));
        zg0.e.k(j0.class, "Frame duration: {}", totalCaptureResult.get(CaptureResult.SENSOR_FRAME_DURATION));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
        zg0.e.k(this.a, "Capture started", new Object[0]);
        if (this.a.y.compareAndSet(false, true)) {
            this.a.k.b();
        }
    }
}
