package dg0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: loaded from: classes8.dex */
public final class t4 extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ j0 a;

    public t4(j0 j0Var) {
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
        com.microblink.blinkcard.util.b.k(this.a, "Capture completed", new Object[0]);
        s1 s1Var = this.a.e;
        if (s1Var.b.get() != null) {
            int iIncrementAndGet = s1Var.d.incrementAndGet();
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
            com.microblink.blinkcard.util.b.a(s1Var, "Torch state is {}", num);
            if (num == null || num.intValue() == 2) {
                if (!s1Var.c.get()) {
                    ((jf0.a) s1Var.b.getAndSet(null)).a(true);
                } else if (iIncrementAndGet > 30) {
                    jf0.a aVar = (jf0.a) s1Var.b.getAndSet(null);
                    s1Var.c.set(true);
                    aVar.a(false);
                }
            } else if (num.intValue() == 3) {
                if (s1Var.c.get()) {
                    ((jf0.a) s1Var.b.getAndSet(null)).a(true);
                } else if (iIncrementAndGet > 30) {
                    jf0.a aVar2 = (jf0.a) s1Var.b.getAndSet(null);
                    s1Var.c.set(false);
                    aVar2.a(false);
                }
            }
        }
        j0 j0Var = this.a;
        v1 v1Var = j0Var.g;
        l2 l2Var = j0Var.j;
        m6 m6Var = j0Var.f;
        v1Var.getClass();
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (num2 == null) {
            com.microblink.blinkcard.util.b.n(v1Var, "Focus state is null! This is a bug in device!", new Object[0]);
            z = false;
        } else {
            switch (num2.intValue()) {
                case 0:
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Focus is currently inactive", new Object[0]);
                    int i3 = v1Var.c;
                    if (i3 == 3 || i3 == 1) {
                        l2Var.f(m6Var.e);
                    }
                    z = false;
                    break;
                case 1:
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Focus in progress...", new Object[0]);
                    i = v1Var.c;
                    if (i != 3 && i != 1) {
                        l2Var.b(m6Var.e);
                    }
                    z = false;
                    break;
                case 2:
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Focused", new Object[0]);
                    i2 = v1Var.c;
                    if (i2 != 3 || i2 == 1) {
                        l2Var.f(m6Var.e);
                    }
                    z = false;
                    break;
                case 3:
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Active scan in progress...", new Object[0]);
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Focus in progress...", new Object[0]);
                    i = v1Var.c;
                    if (i != 3) {
                        l2Var.b(m6Var.e);
                    }
                    z = false;
                    break;
                case 4:
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Focus locked", new Object[0]);
                    if (!v1Var.d.get()) {
                        if (v1Var.c != 4) {
                            l2Var.f(m6Var.e);
                        }
                        z = true;
                    }
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Focused", new Object[0]);
                    i2 = v1Var.c;
                    if (i2 != 3) {
                        l2Var.f(m6Var.e);
                    } else {
                        l2Var.f(m6Var.e);
                    }
                    z = false;
                    break;
                case 5:
                case 6:
                    com.microblink.blinkcard.util.b.k(v1Var, "Focus state: Unfocused", new Object[0]);
                    int i4 = v1Var.c;
                    if (i4 == 3 || i4 == 1) {
                        l2Var.f(m6Var.e);
                        l2Var.a();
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
                com.microblink.blinkcard.util.b.m(j0Var2, e, "Failed to resume continuous autofocus", new Object[0]);
            }
        }
        if (com.microblink.blinkcard.util.b.d().ordinal() < com.microblink.blinkcard.util.b.a.LOG_VERBOSE.ordinal()) {
            return;
        }
        Integer num3 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        if (num3 != null) {
            int iIntValue = num3.intValue();
            if (iIntValue == 0) {
                com.microblink.blinkcard.util.b.k(j0.class, "AE inactive", new Object[0]);
            } else if (iIntValue == 1) {
                com.microblink.blinkcard.util.b.k(j0.class, "AE searching", new Object[0]);
            } else if (iIntValue == 2) {
                com.microblink.blinkcard.util.b.k(j0.class, "AE converged", new Object[0]);
            } else if (iIntValue == 3) {
                com.microblink.blinkcard.util.b.k(j0.class, "AE locked", new Object[0]);
            } else if (iIntValue == 4) {
                com.microblink.blinkcard.util.b.k(j0.class, "AE flash required", new Object[0]);
            } else if (iIntValue == 5) {
                com.microblink.blinkcard.util.b.k(j0.class, "AE precapture", new Object[0]);
            }
        } else {
            com.microblink.blinkcard.util.b.k(j0.class, "AE null", new Object[0]);
        }
        com.microblink.blinkcard.util.b.k(j0.class, "ISO: {}", totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY));
        com.microblink.blinkcard.util.b.k(j0.class, "Exposure time: {}", totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME));
        com.microblink.blinkcard.util.b.k(j0.class, "Frame duration: {}", totalCaptureResult.get(CaptureResult.SENSOR_FRAME_DURATION));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
        com.microblink.blinkcard.util.b.k(this.a, "Capture started", new Object[0]);
        if (this.a.y.compareAndSet(false, true)) {
            this.a.k.b();
        }
    }
}
