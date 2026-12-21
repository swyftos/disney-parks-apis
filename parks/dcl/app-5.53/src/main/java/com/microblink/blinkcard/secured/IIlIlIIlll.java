package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import com.microblink.blinkcard.hardware.SuccessCallback;
import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;
import com.microblink.blinkcard.hardware.camera.AutoFocusRequiredButNotSupportedException;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.Log;
import java.util.ArrayList;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIlIlIIlll implements llIlIIIIIl {
    public final IlIIlllIll IIIIIIIIII;
    public final IIllIllIIl IIlIIIllIl;
    public CaptureRequest IlIIlllIIl;
    public lIIIIIllIl IlIllIlIIl;
    public com.microblink.blinkcard.view.IllIIIIllI IlIllIlllI;
    public CaptureRequest.Builder IlIlllllII;
    public final IlIlllIIII IllIIIIllI;
    public final ShakeCallback IllIIlIIII;
    public CameraCaptureSession lIIIIIlIlI;
    public final IlllIlllll lIIIIIllll;
    public final llllllllIl lIlIIIIlIl;
    public IlIIlIIIll lIllIIlIIl;
    public llIlIlllll lIlllIlIlI;
    public final IIIIlIllIl llIIIlllll;
    public final lIlIIlIlll llIIlIIIll;
    public final IllIIIIllI llIIlIIlll;
    public IlIllIlIIl llIIlIlIIl;
    public final lIlIIlIlll llIllIIlll;
    public final IlllllIIIl lllIIIlIlI;
    public CaptureRequest lllllIlIll;
    public ShakeCallback lllIlIlIIl = ShakeCallback.EMPTY;
    public boolean lllIIlIIlI = false;
    public boolean IlIIlIIIII = false;
    public boolean IlllIIIllI = false;
    public AtomicBoolean IlIlIlIIlI = new AtomicBoolean(false);
    public boolean IlIIIIIlll = false;
    public final llIlIlIlIl IIlIlllIIl = new llIlIlIlIl(this);
    public llIIllllIl IllIIIllII = llIIllllIl.IllIIIllII();

    public IIlIlIIlll(Context context, IlIllIlIIl ilIllIlIIl, IlllllIIIl illlllIIIl, lIIIIIllIl liiiiillil) {
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = null;
        this.lllIIIlIlI = null;
        this.llIIlIlIIl = ilIllIlIIl;
        this.lllIIIlIlI = illlllIIIl;
        this.IlIllIlIIl = liiiiillil;
        this.IllIIlIIII = liiiiillil.llIIIlllll;
        if (illlllIIIl == null) {
            throw new NullPointerException("Camera delegate can't be null.");
        }
        ilIllIlIIl.IlIllIlIIl = new IlIlIIllll(this);
        llIlIlllll llililllll = new llIlIlllll("Camera2Control " + hashCode());
        this.lIlllIlIlI = llililllll;
        llililllll.start();
        this.lIllIIlIIl = new IlIIlIIIll();
        this.IIIIIIIIII = new IlIIlllIll(context, this.lIlllIlIlI);
        this.IllIIIIllI = new IlIlllIIII();
        llIIllllIl lliillllil = this.IllIIIllII;
        this.lIlIIIIlIl = new llllllllIl(lliillllil);
        this.llIIlIIlll = new IllIIIIllI();
        this.IIlIIIllIl = new IIllIllIIl();
        this.lIIIIIllll = new IlllIlllll(lliillllil);
        lIIllIIIll liilliiill = lIIllIIIll.INSTANCE;
        this.llIIlIIIll = new lIlIIlIlll(liilliiill.llIIlIlIIl, new lIIIlIIllI(this));
        this.llIllIIlll = new lIlIIlIlll(liilliiill.IlIllIlIIl, new IIIllIlIIl(this));
        this.llIIIlllll = new IIIIlIllIl(this.lIlllIlIlI, new IIlIlllIIl(this));
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void IIlIIIllIl() {
        llIIlIlIIl(this.lllllIlIll);
    }

    public final void IlIIlllIIl() {
        if (this.llIIlIlIIl != null) {
            Log.i(this, "Pausing accelerometer", new Object[0]);
            IlIllIlIIl ilIllIlIIl = this.llIIlIlIIl;
            ilIllIlIIl.getClass();
            Log.v(ilIllIlIIl, "Unregistering accelerometer sensor listener {}", ilIllIlIIl);
            Timer timer = ilIllIlIIl.IIlIIIllIl;
            if (timer != null) {
                timer.cancel();
                ilIllIlIIl.IIlIIIllIl = null;
            }
            ilIllIlIIl.IllIIIIllI.unregisterListener(ilIllIlIIl);
        }
        if (this.IIIIIIIIII.llIIlIlIIl != null) {
            if (this.lIIIIIlIlI != null) {
                Log.i(this, "Closing preview session", new Object[0]);
                this.lIIIIIlIlI.close();
                this.lIIIIIlIlI = null;
            }
            this.IlIllIlllI.IlIllIlIIl();
            lIlIIlIlll liliililll = this.llIIlIIIll;
            liliililll.lIlIIIIlIl.set(true);
            if (liliililll.IllIIIIllI.get() == 0) {
                liliililll.llIIlIlIIl();
            }
            lIlIIlIlll liliililll2 = this.llIllIIlll;
            liliililll2.lIlIIIIlIl.set(true);
            if (liliililll2.IllIIIIllI.get() == 0) {
                liliililll2.llIIlIlIIl();
            }
            Log.i(this, "Closing camera device", new Object[0]);
            this.IIIIIIIIII.llIIlIlIIl();
            Log.i(this, "Closed", new Object[0]);
        }
    }

    public final void IlIllIlIIl(boolean z, SuccessCallback successCallback) {
        CaptureRequest.Builder builder = this.IlIlllllII;
        if (builder == null || this.lIIIIIlIlI == null) {
            return;
        }
        this.IllIIIIllI.getClass();
        if (z) {
            builder.set(CaptureRequest.FLASH_MODE, 2);
        } else {
            builder.set(CaptureRequest.FLASH_MODE, 0);
        }
        try {
            lIlllIlIlI();
            IlIlllIIII ilIlllIIII = this.IllIIIIllI;
            ilIlllIIII.IllIIIllII.set(z);
            ilIlllIIII.IlIllIlIIl.set(successCallback);
            ilIlllIIII.llIIIlllll.set(0);
        } catch (CameraAccessException | IllegalStateException unused) {
            successCallback.onOperationDone(false);
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean IlIllIlllI() {
        return this.IllIIIIllI.llIIlIlIIl;
    }

    public final /* synthetic */ void IlIlllllII() {
        if (this.lIIIIIlIlI == null || this.IlIlllllII == null) {
            return;
        }
        try {
            lIlllIlIlI();
        } catch (CameraAccessException e) {
            Log.w(this, e, "Failed to set capture request with new parameters", new Object[0]);
        } catch (IllegalStateException e2) {
            Log.w(this, e2, "Failed to set capture request with new parameters - capture session is already closed", new Object[0]);
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final llIllIlIlI IllIIIIllI() {
        return this.llIIIlllll;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final int IllIIIllII() {
        return this.IIIIIIIIII.llIIIlllll.IlIllIlIIl;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void dispose() {
        if (this.IlllIIIllI) {
            return;
        }
        this.IlllIIIllI = true;
        this.lIlllIlIlI.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IIlIlIIlll$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lllIlIlIIl();
            }
        });
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void lIIIIIllll() {
        llIlIlllll llililllll;
        if (!this.llIIlIIlll.llIIlIlIIl) {
            Log.w(this, "Autofocus not supported, unable to trigger it", new Object[0]);
        } else if (this.IlIlllllII == null || this.lIIIIIlIlI == null || (llililllll = this.lIlllIlIlI) == null) {
            Log.w(this, "Cannot trigger autofocus. Camera session is closed!", new Object[0]);
        } else {
            llililllll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IIlIlIIlll$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lIIIIIlIlI();
                }
            });
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final CameraType lIlIIIIlIl() {
        return this.IIIIIIIIII.llIIIlllll.llIIlIlIIl;
    }

    public final void lIlllIlIlI() throws CameraAccessException {
        ImageReader imageReader = this.llIIlIIIll.llIIlIlIIl;
        Surface surface = imageReader == null ? null : imageReader.getSurface();
        if (surface != null) {
            this.IlIlllllII.addTarget(surface);
            this.IlIIlllIIl = this.IlIlllllII.build();
            this.IlIlllllII.removeTarget(surface);
        }
        ImageReader imageReader2 = this.llIllIIlll.llIIlIlIIl;
        Surface surface2 = imageReader2 != null ? imageReader2.getSurface() : null;
        if (surface2 != null) {
            this.IlIlllllII.addTarget(surface2);
            this.lllllIlIll = this.IlIlllllII.build();
            this.IlIlllllII.removeTarget(surface2);
        }
        CameraCaptureSession cameraCaptureSession = this.lIIIIIlIlI;
        CaptureRequest captureRequestBuild = this.IlIlllllII.build();
        llIlIlIlIl llilililil = this.IIlIlllIIl;
        llIlIlllll llililllll = this.lIlllIlIlI;
        llililllll.llIIIlllll();
        cameraCaptureSession.setRepeatingRequest(captureRequestBuild, llilililil, llililllll.llIIlIlIIl);
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean llIIIlllll() {
        return this.IIIIIIIIII.llIIIlllll.IlIllIlIIl == 270;
    }

    public final void llIIlIIIll() {
        try {
            lllllIlIll();
        } catch (Throwable th) {
            IlIIlllIll ilIIlllIll = this.IIIIIIIIII;
            ilIIlllIll.llIIIlllll.llIIlIlIIl = null;
            ilIIlllIll.llIIlIlIIl(1);
            this.IlIllIlllI.llIIlIlIIl(th);
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final Boolean llIIlIIlll() {
        if (this.IlIlIlIIlI.get()) {
            return Boolean.valueOf(this.llIIlIIlll.llIIlIlIIl);
        }
        return null;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(ShakeCallback shakeCallback) {
        if (shakeCallback == null) {
            this.lllIlIlIIl = ShakeCallback.EMPTY;
        } else {
            this.lllIlIlIIl = shakeCallback;
        }
    }

    /* JADX INFO: renamed from: llIllIIlll, reason: merged with bridge method [inline-methods] */
    public final void IllIIlIIII() {
        if (this.IlIIIIIlll) {
            Log.i(this, "Preview is already starting... Ignoring this call...", new Object[0]);
            return;
        }
        CameraDevice cameraDevice = this.IIIIIIIIII.llIIlIlIIl;
        if (cameraDevice != null) {
            IIIIlIllIl iIIIlIllIl = this.llIIIlllll;
            if ((iIIIlIllIl.IllIIIllII != null && iIIIlIllIl.llIIIlllll) || iIIIlIllIl.IllIIIIllI != null) {
                try {
                    this.IlIIIIIlll = true;
                    Surface surfaceIllIIIllII = iIIIlIllIl.IllIIIllII();
                    lIlIIlIlll liliililll = this.llIIlIIIll;
                    IlllIlllll illlIlllll = this.lIIIIIllll;
                    IIllllIIlI iIllllIIlI = this.IlIllIlIIl.lIIIIIllll;
                    liliililll.getClass();
                    Size size = illlIlllll.IllIIIllII;
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, 3);
                    liliililll.llIIlIlIIl = imageReaderNewInstance;
                    IllllIlIIl illllIlIIl = liliililll.IIlIIIllIl;
                    llIlIlllll llililllll = liliililll.IlIllIlIIl;
                    llililllll.llIIIlllll();
                    imageReaderNewInstance.setOnImageAvailableListener(illllIlIIl, llililllll.llIIlIlIIl);
                    liliililll.IllIIIllII = new IIIIIIIIII(3, iIllllIIlI);
                    lIIIIIllIl liiiiillil = this.IlIllIlIIl;
                    if (liiiiillil.lllIlIlIIl) {
                        lIlIIlIlll liliililll2 = this.llIllIIlll;
                        IlllIlllll illlIlllll2 = this.lIIIIIllll;
                        int i = liiiiillil.IlIllIlllI;
                        IIllllIIlI iIllllIIlI2 = liiiiillil.lIIIIIllll;
                        liliililll2.getClass();
                        Size size2 = illlIlllll2.llIIIlllll;
                        ImageReader imageReaderNewInstance2 = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), illlIlllll2.IllIIIIllI, i);
                        liliililll2.llIIlIlIIl = imageReaderNewInstance2;
                        IllllIlIIl illllIlIIl2 = liliililll2.IIlIIIllIl;
                        llIlIlllll llililllll2 = liliililll2.IlIllIlIIl;
                        llililllll2.llIIIlllll();
                        imageReaderNewInstance2.setOnImageAvailableListener(illllIlIIl2, llililllll2.llIIlIlIIl);
                        liliililll2.IllIIIllII = new IIIIIIIIII(i, iIllllIIlI2);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(surfaceIllIIIllII);
                    ImageReader imageReader = this.llIIlIIIll.llIIlIlIIl;
                    Surface surface = null;
                    Surface surface2 = imageReader == null ? null : imageReader.getSurface();
                    if (surface2 != null) {
                        arrayList.add(surface2);
                    }
                    ImageReader imageReader2 = this.llIllIIlll.llIIlIlIIl;
                    if (imageReader2 != null) {
                        surface = imageReader2.getSurface();
                    }
                    if (surface != null) {
                        arrayList.add(surface);
                    }
                    CaptureRequest.Builder builderIlIllIlIIl = this.IIIIIIIIII.IlIllIlIIl();
                    this.IlIlllllII = builderIlIllIlIIl;
                    builderIlIllIlIIl.addTarget(surfaceIllIIIllII);
                    this.lllIIlIIlI = false;
                    this.IIIIIIIIII.llIIlIlIIl(arrayList, new lIlIIlIIll(this));
                    return;
                } catch (CameraAccessException e) {
                    this.IlIIIIIlll = false;
                    this.IlIllIlllI.llIIlIlIIl(e);
                    return;
                } catch (IllegalStateException e2) {
                    this.IlIIIIIlll = false;
                    this.IlIllIlllI.llIIlIlIIl(e2);
                    return;
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(cameraDevice != null);
        IIIIlIllIl iIIIlIllIl2 = this.llIIIlllll;
        Log.w(this, "Cannot start preview. CameraDevice: {}, surface ready: {}, PreviewSize: {}", boolValueOf, Boolean.valueOf((iIIIlIllIl2.IllIIIllII != null && iIIIlIllIl2.llIIIlllll) || iIIIlIllIl2.IllIIIIllI != null), this.lIIIIIllll.IllIIIllII);
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void lllIIIlIlI() {
        if (!this.IlIIlIIIII) {
            Log.i(this, "Stop preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.IlIIlIIIII = false;
        IlIIlllIll ilIIlllIll = this.IIIIIIIIII;
        if (ilIIlllIll.llIIlIIlll == 2) {
            ilIIlllIll.llIIlIlIIl(4);
        } else {
            ilIIlllIll.llIIlIlIIl(3);
        }
        Log.i(this, "Camera2Manager.stopPreview", new Object[0]);
        this.lIlllIlIlI.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IIlIlIIlll$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIIlllIIl();
            }
        });
    }

    public final /* synthetic */ void lllIlIlIIl() {
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = null;
        this.lIllIIlIIl = null;
        this.IllIIIllII = null;
        this.llIIlIIIll.llIIlIlIIl();
        this.llIllIIlll.llIIlIlIIl();
        this.lIlllIlIlI.IllIIIllII();
        this.lIlllIlIlI = null;
    }

    public final void lllllIlIll() {
        IlIIlllIll ilIIlllIll = this.IIIIIIIIII;
        if (ilIIlllIll.llIIlIIlll != 1) {
            Log.i(this, "Camera is already being opened.", new Object[0]);
            return;
        }
        ilIIlllIll.llIIlIlIIl(2);
        try {
            CameraCharacteristics cameraCharacteristicsLlIIlIlIIl = this.IIIIIIIIII.llIIlIlIIl(this.IlIllIlIIl.IllIIIIllI, this.IlIllIlllI, new llIIllIlII() { // from class: com.microblink.blinkcard.secured.IIlIlIIlll$$ExternalSyntheticLambda5
                @Override // com.microblink.blinkcard.secured.llIIllIlII
                public final void llIIlIlIIl() {
                    this.f$0.IllIIlIIII();
                }
            });
            if (cameraCharacteristicsLlIIlIlIIl == null) {
                return;
            }
            this.llIIlIIlll.llIIlIlIIl(cameraCharacteristicsLlIIlIlIIl, this.IllIIIllII);
            if (!this.llIIlIIlll.llIIlIlIIl && this.IlIllIlIIl.IllIIIllII) {
                throw new AutoFocusRequiredButNotSupportedException("Autofocus is required, but not supported on this device");
            }
            this.IIlIIIllIl.llIIlIlIIl(cameraCharacteristicsLlIIlIlIIl);
            this.lIlIIIIlIl.llIIlIlIIl(cameraCharacteristicsLlIIlIlIIl);
            this.IllIIIIllI.llIIlIlIIl(cameraCharacteristicsLlIIlIlIIl);
            this.lIIIIIllll.llIIlIlIIl(cameraCharacteristicsLlIIlIlIIl, this.IlIllIlIIl);
            Size size = this.lIIIIIllll.IllIIIllII;
            this.IlIllIlllI.llIIlIlIIl(size.getWidth(), size.getHeight());
            this.llIIIlllll.llIIlIlIIl(this.lIIIIIllll.llIIlIlIIl(), this.lIllIIlIIl);
        } catch (CameraAccessException e) {
            this.IlIllIlllI.llIIlIlIIl(e);
        } catch (NullPointerException e2) {
            int i = llIIllllIl.IllIIIllII;
            Log.e(this, e2, "Camera2 API not supported on this device: {}", new lllllIIIlI(Build.DEVICE, Build.MODEL));
            this.IlIllIlllI.llIIlIlIIl(e2);
        } catch (SecurityException e3) {
            Log.e(this, e3, "User has not granted permission to use camera!", new Object[0]);
            this.IlIllIlllI.llIIlIlIIl(e3);
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(float f) {
        CaptureRequest.Builder builder = this.IlIlllllII;
        if (builder == null || this.lIIIIIlIlI == null) {
            return;
        }
        this.lIlIIIIlIl.llIIlIlIIl(builder, f);
        llIIlIlIIl(this.lIlIIIIlIl.IllIIIIllI);
    }

    public final void lIllIIlIIl() {
        IlIIlllIll ilIIlllIll = this.IIIIIIIIII;
        if (ilIIlllIll.llIIlIlIIl == null || ilIIlllIll.llIIlIIlll != 5 || this.lIIIIIlIlI == null) {
            return;
        }
        try {
            this.IlIlllllII.set(CaptureRequest.CONTROL_MODE, 1);
            this.llIIlIIlll.llIIlIlIIl(this.IlIlllllII);
            this.IlIlllllII.set(CaptureRequest.CONTROL_AE_MODE, 1);
            this.IlIlllllII.set(CaptureRequest.CONTROL_AWB_MODE, 1);
            this.IIlIIIllIl.llIIlIlIIl(this.IlIlllllII);
            lIIIIIllIl liiiiillil = this.IlIllIlIIl;
            if (liiiiillil.IlIllIlIIl && liiiiillil.lIlIIIIlIl == 0.0f) {
                liiiiillil.lIlIIIIlIl = 0.2f;
            }
            this.lIlIIIIlIl.llIIlIlIIl(this.IlIlllllII, liiiiillil.lIlIIIIlIl);
            lIlllIlIlI();
            IlIllIlIIl ilIllIlIIl = this.llIIlIlIIl;
            if (ilIllIlIIl != null) {
                ilIllIlIIl.llIIlIlIIl();
            }
            for (int i = 0; i < 3; i++) {
                llIIlIlIIl(this.IlIIlllIIl);
            }
        } catch (CameraAccessException e) {
            Log.e(this, e, "Failed to start capturing frames", new Object[0]);
            this.IlIllIlllI.llIIlIlIIl(e);
        } catch (IllegalStateException e2) {
            Log.wtf(this, e2, "Camera session was just created and is already invalid?!?", new Object[0]);
            this.IlIllIlllI.llIIlIlIIl(e2);
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(Context context, lIIIIIllIl liiiiillil, com.microblink.blinkcard.view.IllIIIIllI illIIIIllI) {
        if (this.IlIIlIIIII) {
            Log.i(this, "Start preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.llIIlIIIll.llIIlIlIIl();
        this.llIllIIlll.llIIlIlIIl();
        Log.i(this, "Camera2Manager.startPreview", new Object[0]);
        this.IlIIlIIIII = true;
        this.IlIllIlllI = illIIIIllI;
        this.IlIllIlIIl = liiiiillil;
        this.IlIlIlIIlI = new AtomicBoolean(false);
        lIlIIlIlll liliililll = this.llIIlIIIll;
        liliililll.getClass();
        liliililll.lIlIIIIlIl = new AtomicBoolean(false);
        lIlIIlIlll liliililll2 = this.llIllIIlll;
        liliililll2.getClass();
        liliililll2.lIlIIIIlIl = new AtomicBoolean(false);
        this.IlIIIIIlll = false;
        IlIlllIIII ilIlllIIII = this.IllIIIIllI;
        ilIlllIIII.getClass();
        ilIlllIIII.IllIIIllII = new AtomicBoolean(false);
        ilIlllIIII.llIIIlllll = new AtomicInteger(0);
        IllIIIIllI illIIIIllI2 = this.llIIlIIlll;
        illIIIIllI2.getClass();
        illIIIIllI2.llIIIlllll = new AtomicBoolean(true);
        illIIIIllI2.IllIIIllII = 0;
        this.lIlllIlIlI.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IIlIlIIlll$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIIIll();
            }
        });
    }

    public final void lIIIIIlIlI() {
        if (this.IlIlllllII == null || this.lIIIIIlIlI == null || this.lIlllIlIlI == null || !this.lllIIlIIlI) {
            Log.w(this, "Cannot trigger autofocus. Camera session is closed!", new Object[0]);
            return;
        }
        Log.d(this, "Triggering autofocus", new Object[0]);
        lIIIIIllIl liiiiillil = this.IlIllIlIIl;
        if (liiiiillil == null || !liiiiillil.IlIllIlIIl) {
            this.IlIlllllII.set(CaptureRequest.CONTROL_AF_MODE, 1);
        } else {
            this.IlIlllllII.set(CaptureRequest.CONTROL_AF_MODE, 2);
        }
        try {
            CaptureRequest.Builder builder = this.IlIlllllII;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
            builder.set(key, 0);
            lIlllIlIlI();
            this.llIIlIIlll.llIIIlllll.set(false);
            this.IlIlllllII.set(key, 1);
            CameraCaptureSession cameraCaptureSession = this.lIIIIIlIlI;
            CaptureRequest captureRequestBuild = this.IlIlllllII.build();
            llIlIlIlIl llilililil = this.IIlIlllIIl;
            llIlIlllll llililllll = this.lIlllIlIlI;
            llililllll.llIIIlllll();
            cameraCaptureSession.capture(captureRequestBuild, llilililil, llililllll.llIIlIlIIl);
            this.IlIlllllII.set(key, 0);
        } catch (Exception unused) {
            this.lllIIIlIlI.onAutofocusFailed();
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean IlIllIlIIl() {
        return this.llIIlIlIIl.IllIIIllII.get();
    }

    public final void llIIlIlIIl(CaptureRequest captureRequest) {
        try {
            CameraCaptureSession cameraCaptureSession = this.lIIIIIlIlI;
            if (cameraCaptureSession != null) {
                llIlIlllll llililllll = this.lIlllIlIlI;
                llililllll.llIIIlllll();
                cameraCaptureSession.capture(captureRequest, null, llililllll.llIIlIlIIl);
                return;
            }
            Log.v(this, "Session is already closed. Cannot capture another frame.", new Object[0]);
        } catch (Exception e) {
            Log.e(this, e, "Failed to capture frame", new Object[0]);
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(final boolean z, final SuccessCallback successCallback) {
        if (this.IlIlllllII == null || this.lIIIIIlIlI == null) {
            return;
        }
        this.lIlllIlIlI.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IIlIlIIlll$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl(z, successCallback);
            }
        });
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean llIIlIlIIl() {
        int i = this.llIIlIIlll.IllIIIllII;
        return i == 4 || i == 2;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(Rect[] rectArr) {
        if (this.IlIlllllII == null || this.lIIIIIlIlI == null) {
            return;
        }
        llIIllllIl lliillllil = this.IllIIIllII;
        lllllIIIlI llllliiiliIlIllIlIIl = lliillllil.IlIllIlIIl();
        if (llllliiiliIlIllIlIIl == null ? false : lliillllil.llIIlIlIIl(llllliiiliIlIllIlIIl.IlIllIlllI)) {
            return;
        }
        this.lIlIIIIlIl.llIIlIlIIl(this.IlIlllllII, rectArr);
        this.lIlllIlIlI.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IIlIlIIlll$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIlllllII();
            }
        });
    }
}
