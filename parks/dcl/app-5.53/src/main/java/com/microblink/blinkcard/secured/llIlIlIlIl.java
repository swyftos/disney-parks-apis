package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import com.microblink.blinkcard.hardware.SuccessCallback;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIlIlIlIl extends CameraCaptureSession.CaptureCallback {
    public final /* synthetic */ IIlIlIIlll llIIlIlIIl;

    public llIlIlIlIl(IIlIlIIlll iIlIlIIlll) {
        this.llIIlIlIIl = iIlIlIIlll;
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
        Log.v(this.llIIlIlIIl, "Capture completed", new Object[0]);
        IlIlllIIII ilIlllIIII = this.llIIlIlIIl.IllIIIIllI;
        if (ilIlllIIII.IlIllIlIIl.get() != null) {
            int iIncrementAndGet = ilIlllIIII.llIIIlllll.incrementAndGet();
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
            Log.d(ilIlllIIII, "Torch state is {}", num);
            if (num == null || num.intValue() == 2) {
                if (!ilIlllIIII.IllIIIllII.get()) {
                    ((SuccessCallback) ilIlllIIII.IlIllIlIIl.getAndSet(null)).onOperationDone(true);
                } else if (iIncrementAndGet > 30) {
                    SuccessCallback successCallback = (SuccessCallback) ilIlllIIII.IlIllIlIIl.getAndSet(null);
                    ilIlllIIII.IllIIIllII.set(true);
                    successCallback.onOperationDone(false);
                }
            } else if (num.intValue() == 3) {
                if (ilIlllIIII.IllIIIllII.get()) {
                    ((SuccessCallback) ilIlllIIII.IlIllIlIIl.getAndSet(null)).onOperationDone(true);
                } else if (iIncrementAndGet > 30) {
                    SuccessCallback successCallback2 = (SuccessCallback) ilIlllIIII.IlIllIlIIl.getAndSet(null);
                    ilIlllIIII.IllIIIllII.set(false);
                    successCallback2.onOperationDone(false);
                }
            }
        }
        IIlIlIIlll iIlIlIIlll = this.llIIlIlIIl;
        IllIIIIllI illIIIIllI = iIlIlIIlll.llIIlIIlll;
        IlllllIIIl illlllIIIl = iIlIlIIlll.lllIIIlIlI;
        llllllllIl llllllllil = iIlIlIIlll.lIlIIIIlIl;
        illIIIIllI.getClass();
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (num2 == null) {
            Log.wtf(illIIIIllI, "Focus state is null! This is a bug in device!", new Object[0]);
            z = false;
        } else {
            switch (num2.intValue()) {
                case 0:
                    Log.v(illIIIIllI, "Focus state: Focus is currently inactive", new Object[0]);
                    int i3 = illIIIIllI.IllIIIllII;
                    if (i3 == 3 || i3 == 1) {
                        illlllIIIl.onAutofocusStopped(llllllllil.IllIIIIllI);
                    }
                    z = false;
                    break;
                case 1:
                    Log.v(illIIIIllI, "Focus state: Focus in progress...", new Object[0]);
                    i = illIIIIllI.IllIIIllII;
                    if (i != 3 && i != 1) {
                        illlllIIIl.onAutofocusStarted(llllllllil.IllIIIIllI);
                    }
                    z = false;
                    break;
                case 2:
                    Log.v(illIIIIllI, "Focus state: Focused", new Object[0]);
                    i2 = illIIIIllI.IllIIIllII;
                    if (i2 != 3 || i2 == 1) {
                        illlllIIIl.onAutofocusStopped(llllllllil.IllIIIIllI);
                    }
                    z = false;
                    break;
                case 3:
                    Log.v(illIIIIllI, "Focus state: Active scan in progress...", new Object[0]);
                    Log.v(illIIIIllI, "Focus state: Focus in progress...", new Object[0]);
                    i = illIIIIllI.IllIIIllII;
                    if (i != 3) {
                        illlllIIIl.onAutofocusStarted(llllllllil.IllIIIIllI);
                    }
                    z = false;
                    break;
                case 4:
                    Log.v(illIIIIllI, "Focus state: Focus locked", new Object[0]);
                    if (!illIIIIllI.llIIIlllll.get()) {
                        if (illIIIIllI.IllIIIllII != 4) {
                            illlllIIIl.onAutofocusStopped(llllllllil.IllIIIIllI);
                        }
                        z = true;
                    }
                    Log.v(illIIIIllI, "Focus state: Focused", new Object[0]);
                    i2 = illIIIIllI.IllIIIllII;
                    if (i2 != 3) {
                        illlllIIIl.onAutofocusStopped(llllllllil.IllIIIIllI);
                    } else {
                        illlllIIIl.onAutofocusStopped(llllllllil.IllIIIIllI);
                    }
                    z = false;
                    break;
                case 5:
                case 6:
                    Log.v(illIIIIllI, "Focus state: Unfocused", new Object[0]);
                    int i4 = illIIIIllI.IllIIIllII;
                    if (i4 == 3 || i4 == 1) {
                        illlllIIIl.onAutofocusStopped(llllllllil.IllIIIIllI);
                        illlllIIIl.onAutofocusFailed();
                    }
                    if (!illIIIIllI.llIIIlllll.get()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                default:
                    z = false;
                    break;
            }
            illIIIIllI.IllIIIllII = num2.intValue();
        }
        if (z) {
            IIlIlIIlll iIlIlIIlll2 = this.llIIlIlIIl;
            iIlIlIIlll2.getClass();
            try {
                iIlIlIIlll2.IlIlllllII.set(CaptureRequest.CONTROL_AF_MODE, 4);
                iIlIlIIlll2.lIlllIlIlI();
                iIlIlIIlll2.llIIlIIlll.llIIIlllll.set(true);
            } catch (Exception e) {
                Log.w(iIlIlIIlll2, e, "Failed to resume continuous autofocus", new Object[0]);
            }
        }
        if (Log.getCurrentLogLevel().ordinal() < Log.LogLevel.LOG_VERBOSE.ordinal()) {
            return;
        }
        Integer num3 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        if (num3 != null) {
            int iIntValue = num3.intValue();
            if (iIntValue == 0) {
                Log.v(IIlIlIIlll.class, "AE inactive", new Object[0]);
            } else if (iIntValue == 1) {
                Log.v(IIlIlIIlll.class, "AE searching", new Object[0]);
            } else if (iIntValue == 2) {
                Log.v(IIlIlIIlll.class, "AE converged", new Object[0]);
            } else if (iIntValue == 3) {
                Log.v(IIlIlIIlll.class, "AE locked", new Object[0]);
            } else if (iIntValue == 4) {
                Log.v(IIlIlIIlll.class, "AE flash required", new Object[0]);
            } else if (iIntValue == 5) {
                Log.v(IIlIlIIlll.class, "AE precapture", new Object[0]);
            }
        } else {
            Log.v(IIlIlIIlll.class, "AE null", new Object[0]);
        }
        Log.v(IIlIlIIlll.class, "ISO: {}", totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY));
        Log.v(IIlIlIIlll.class, "Exposure time: {}", totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME));
        Log.v(IIlIlIIlll.class, "Frame duration: {}", totalCaptureResult.get(CaptureResult.SENSOR_FRAME_DURATION));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
        Log.v(this.llIIlIlIIl, "Capture started", new Object[0]);
        if (this.llIIlIlIIl.IlIlIlIIlI.compareAndSet(false, true)) {
            this.llIIlIlIIl.IlIllIlllI.llIIlIlIIl();
        }
    }
}
