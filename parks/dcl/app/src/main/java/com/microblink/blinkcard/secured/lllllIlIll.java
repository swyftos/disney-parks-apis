package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.os.Looper;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.microblink.blinkcard.hardware.SuccessCallback;
import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;
import com.microblink.blinkcard.hardware.camera.AutoFocusRequiredButNotSupportedException;
import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import com.microblink.blinkcard.hardware.camera.CameraResolutionTooSmallException;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class lllllIlIll implements llIlIIIIIl {
    public lIIIIIllIl IIlIIIllIl;
    public IlIllIlIIl IlIllIlIIl;
    public lllIIlIlII IlIlllllII;
    public final IlIlIlIIlI IllIIIIllI;
    public IlllllIIIl IllIIIllII;
    public com.microblink.blinkcard.view.IllIIIIllI lIllIIlIIl;
    public ShakeCallback lllIIIlIlI;
    public llIIllllIl lllIlIlIIl;
    public final llIlIlllll lllllIlIll;
    public Camera llIIlIlIIl = null;
    public lIIlllIIlI llIIIlllll = null;
    public volatile boolean lIlIIIIlIl = false;
    public IlllIIIllI llIIlIIlll = null;
    public ShakeCallback lIIIIIllll = null;
    public Boolean IlIllIlllI = null;
    public boolean IllIIlIIII = false;
    public llllIIIllI lIIIIIlIlI = null;
    public Camera.Size llIIlIIIll = null;
    public CameraType IlIIlllIIl = null;
    public int llIllIIlll = 0;
    public final AtomicBoolean lIlllIlIlI = new AtomicBoolean(false);
    public Boolean lllIIlIIlI = null;
    public int IlIIlIIIII = -1;
    public boolean IlllIIIllI = false;
    public volatile int IlIlIlIIlI = 1;
    public final llIIlIIIll IlIIIIIlll = new llIIlIIIll(this);
    public final IlIIlllIIl IIIIIIIIII = new IlIIlllIIl(this);

    public lllllIlIll(IlIllIlIIl ilIllIlIIl, lllIIlIlII llliililii, IlllllIIIl illlllIIIl, lIIIIIllIl liiiiillil) {
        this.IlIllIlIIl = null;
        this.IllIIIllII = null;
        this.IIlIIIllIl = null;
        this.IlIlllllII = null;
        this.IlIllIlIIl = ilIllIlIIl;
        llIIllllIl lliillllilIllIIIllII = llIIllllIl.IllIIIllII();
        this.lllIlIlIIl = lliillllilIllIIIllII;
        if (lliillllilIllIIIllII.llIIlIlIIl == null) {
            throw new IllegalArgumentException("Provided device manager must have device lists loaded!");
        }
        this.IllIIIllII = illlllIIIl;
        this.IIlIIIllIl = liiiiillil;
        this.IlIlllllII = llliililii;
        IlIllIlIIl ilIllIlIIl2 = this.IlIllIlIIl;
        if (ilIllIlIIl2 == null) {
            throw new NullPointerException("Camera manager requires accelerometer manager and camera strategy factory to be non-null");
        }
        if (illlllIIIl == null) {
            throw new NullPointerException("Camera delegate can't be null.");
        }
        if (liiiiillil == null) {
            this.IIlIIIllIl = new lIIIIIllIl();
        }
        ilIllIlIIl2.IlIllIlIIl = new llIllIIlll(this);
        this.lllIIIlIlI = liiiiillil.llIIIlllll;
        llIlIlllll llililllll = llllllllll.INSTANCE.llIIlIlIIl;
        this.lllllIlIll = llililllll;
        this.IllIIIIllI = new IlIlIlIIlI(lliillllilIllIIIllII, llililllll, new IlIlllllII(this));
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void IIlIIIllIl() {
        this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lllIlIlIIl();
            }
        });
    }

    public final void IlIIlllIIl() {
        Camera camera;
        Boolean bool;
        if (this.lIlIIIIlIl) {
            Log.w(this, "Preview is already active", new Object[0]);
            return;
        }
        try {
            IlIlIlIIlI ilIlIlIIlI = this.IllIIIIllI;
            boolean z = true;
            try {
                if (ilIlIlIIlI.lIlIIIIlIl != null || ilIlIlIIlI.llIIlIIlll != null) {
                    if (ilIlIlIIlI.llIIIlllll > 0 && ilIlIlIIlI.IllIIIIllI > 0 && !this.lIlIIIIlIl && (camera = this.llIIlIlIIl) != null) {
                        ilIlIlIIlI.llIIlIlIIl(camera);
                        lIlIllIIlI lililliili = new lIlIllIIlI(this.llIIlIlIIl);
                        if (this.llIIlIIIll == null) {
                            llIIlIlIIl(ilIlIlIIlI);
                        }
                        com.microblink.blinkcard.view.IllIIIIllI illIIIIllI = this.lIllIIlIIl;
                        Camera.Size size = this.llIIlIIIll;
                        illIIIIllI.llIIlIlIIl(size.width, size.height);
                        Log.d(this, "Resuming camera with preview size {}x{}", Integer.valueOf(this.llIIlIIIll.width), Integer.valueOf(this.llIIlIIIll.height));
                        Camera.Size size2 = this.llIIlIIIll;
                        lililliili.llIIlIlIIl.setPreviewSize(size2.width, size2.height);
                        lililliili.llIIlIlIIl(this.lllIlIlIIl.llIIlIlIIl(this.IIlIIIllIl.lIlIIIIlIl));
                        this.lIIIIIlIlI = llIIlIlIIl(lililliili);
                        try {
                            Log.v(this, "Setting following parameters to camera: {}", lililliili.llIIlIlIIl.flatten());
                            this.llIIlIlIIl.setParameters(lililliili.llIIlIlIIl);
                        } catch (RuntimeException e) {
                            Log.e(this, e, "Setting camera parameters failed!", new Object[0]);
                            Log.e(this, "Preview width: {} height: {}", Integer.valueOf(this.llIIlIIIll.width), Integer.valueOf(this.llIIlIIIll.height));
                        }
                        Camera.Size size3 = this.llIIlIIIll;
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(lililliili.llIIlIlIIl.getPreviewFormat());
                        if (bitsPerPixel == -1) {
                            bitsPerPixel = 24;
                        }
                        int i = ((size3.width * size3.height) * bitsPerPixel) / 8;
                        this.llIIlIlIIl.setPreviewCallbackWithBuffer(this.IIIIIIIIII);
                        int i2 = llIIllllIl.IllIIIllII == 1 ? 1 : 3;
                        Camera.Size size4 = this.llIIlIIIll;
                        this.llIIlIIlll = new IlllIIIllI(size4.width, size4.height, i, i2, this, this.IIlIIIllIl.lIIIIIllll);
                        Camera1Frame[] camera1FrameArr = new Camera1Frame[i2];
                        for (int i3 = 0; i3 < i2; i3++) {
                            camera1FrameArr[i3] = (Camera1Frame) this.llIIlIIlll.llIIlIlIIl.llIIlIlIIl();
                        }
                        for (int i4 = 0; i4 < i2; i4++) {
                            camera1FrameArr[i4].IlIllIlIIl();
                        }
                        llllIIIllI lllliiilli = this.lIIIIIlIlI;
                        Log.v(this, "Focus manager: {}", lllliiilli);
                        if (lllliiilli == null) {
                            throw new IllegalStateException("Method prepareCameraParametersAndFocusManager did not prepare focus manager!");
                        }
                        lllliiilli.llIIlIlIIl(this.llIIlIlIIl);
                        lllliiilli.IIlIIIllIl();
                        this.llIIlIlIIl.startPreview();
                        this.lIlIIIIlIl = true;
                        if (this.llIIlIlIIl != null) {
                            lIlIllIIlI lililliili2 = new lIlIllIIlI(this.llIIlIlIIl);
                            List<String> supportedFlashModes = lililliili2.llIIlIlIIl.getSupportedFlashModes();
                            if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
                                Log.i(lililliili2, "Camera does not support torch!", new Object[0]);
                                bool = Boolean.FALSE;
                            } else {
                                Log.i(lililliili2, "Camera supports torch!", new Object[0]);
                                bool = Boolean.TRUE;
                            }
                            this.lllIIlIIlI = bool;
                        }
                        int i5 = this.llIIIlllll.IllIIIllII;
                        if (i5 > 0) {
                            llIlIlllll llililllll = this.lllllIlIll;
                            Runnable runnable = new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda9
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.lIIIIIlIlI();
                                }
                            };
                            long j = i5;
                            llililllll.llIIIlllll();
                            if (llililllll.IllIIIIllI.get()) {
                                Log.w(llililllll, "Processing queue {} is exiting, unable to post job to it", llililllll.llIIIlllll);
                            } else {
                                llililllll.llIIlIlIIl.postDelayed(runnable, j);
                            }
                        } else {
                            IlIllIlIIl ilIllIlIIl = this.IlIllIlIIl;
                            if (ilIllIlIIl != null) {
                                ilIllIlIIl.llIIlIlIIl();
                            }
                        }
                        this.lIllIIlIIl.llIIlIlIIl();
                        return;
                    }
                }
                Log.d(this, "Camera still hasn't got surface or preview already active or camera is null (due to error). Cannot start preview!", new Object[0]);
                IlIlIlIIlI ilIlIlIIlI2 = this.IllIIIIllI;
                if ((ilIlIlIIlI2.lIlIIIIlIl == null && ilIlIlIIlI2.llIIlIIlll == null) || ilIlIlIIlI2.llIIIlllll <= 0 || ilIlIlIIlI2.IllIIIIllI <= 0) {
                    z = false;
                }
                Log.d(this, "surface sane: {}; previewActive: {}, camera: {}", Boolean.valueOf(z), Boolean.valueOf(this.lIlIIIIlIl), this.llIIlIlIIl);
            } catch (Throwable th) {
                th = th;
                if (this.lIlllIlIlI.get()) {
                    return;
                }
                this.lIllIIlIIl.llIIlIlIIl(th);
                this.lIlIIIIlIl = false;
                this.llIIlIlIIl.release();
                this.llIIlIlIIl = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void IlIllIlIIl(final int i) {
        this.llIllIIlll = i;
        if (this.lIlIIIIlIl) {
            this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.llIIlIlIIl(i);
                }
            });
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean IlIllIlllI() {
        Boolean bool = this.lllIIlIIlI;
        if (bool != null) {
            return bool.booleanValue();
        }
        Log.e(this, "Camera not yet initialized. Unable to determine if torch is supported!", new Object[0]);
        return false;
    }

    public final /* synthetic */ void IlIlllllII() {
        Log.d(this, "Triggering autofocus", new Object[0]);
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        if (lllliiilli == null || lllliiilli.llIIlIIlll()) {
            return;
        }
        lllliiilli.llIIlIlIIl(true);
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final llIllIlIlI IllIIIIllI() {
        return this.IllIIIIllI;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final int IllIIIllII() {
        return this.IlIIlIIIII;
    }

    public final void IllIIlIIII() {
        IlllIIIllI illlIIIllI = this.llIIlIIlll;
        if (illlIIIllI != null) {
            IlIIlIIIII ilIIlIIIII = illlIIIllI.llIIlIlIIl;
            HashMap map = ilIIlIIIII.IllIIIIllI;
            if (map != null) {
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    ((Camera1Frame) ilIIlIIIII.IllIIIIllI.get((byte[]) it.next())).lIlIIIIlIl();
                }
                ilIIlIIIII.IllIIIIllI.clear();
            }
            ilIIlIIIII.IllIIIIllI = null;
            illlIIIllI.llIIlIlIIl = null;
        }
        this.llIIlIIlll = null;
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        if (lllliiilli != null) {
            lllliiilli.dispose();
        }
        this.lIIIIIlIlI = null;
        this.IlIllIlIIl = null;
        this.IIlIIIllIl = null;
        this.IllIIIllII = null;
        this.IlIlllllII = null;
        this.lIIIIIllll = null;
        this.llIIlIIIll = null;
        this.IlIIlllIIl = null;
        this.lllIlIlIIl = null;
        this.lIllIIlIIl = null;
        this.lllIIIlIlI = null;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void dispose() {
        if (this.lIlllIlIlI.compareAndSet(false, true)) {
            this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.IllIIlIIII();
                }
            });
        }
    }

    public final void finalize() throws Throwable {
        dispose();
        super.finalize();
    }

    public final /* synthetic */ void lIIIIIlIlI() {
        IlIllIlIIl ilIllIlIIl = this.IlIllIlIIl;
        if (ilIllIlIIl != null) {
            ilIllIlIIl.llIIlIlIIl();
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void lIIIIIllll() {
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        if (lllliiilli == null || lllliiilli.llIIlIIlll()) {
            return;
        }
        this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIlllllII();
            }
        });
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final CameraType lIlIIIIlIl() {
        return this.IlIIlllIIl;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean llIIIlllll() {
        return this.IlIIlIIIII == 270;
    }

    public final void llIIlIIIll() {
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        if (lllliiilli != null) {
            Log.i(this, "Pausing focus manager", new Object[0]);
            lllliiilli.llIIIlllll();
        }
        IlIllIlIIl ilIllIlIIl = this.IlIllIlIIl;
        if (ilIllIlIIl != null) {
            Log.i(this, "Pausing accelerometer", new Object[0]);
            Log.v(ilIllIlIIl, "Unregistering accelerometer sensor listener {}", ilIllIlIIl);
            Timer timer = ilIllIlIIl.IIlIIIllIl;
            if (timer != null) {
                timer.cancel();
                ilIllIlIIl.IIlIIIllIl = null;
            }
            ilIllIlIIl.IllIIIIllI.unregisterListener(ilIllIlIIl);
        }
        Camera camera = this.llIIlIlIIl;
        if (camera != null) {
            camera.setPreviewCallbackWithBuffer(null);
            Log.i(this, "Stopping camera preview", new Object[0]);
            this.lIlIIIIlIl = false;
            this.llIIlIlIIl.stopPreview();
            if (!this.lIlllIlIlI.get()) {
                this.lIllIIlIIl.IlIllIlIIl();
            }
            Log.i(this, "Releasing camera", new Object[0]);
            this.llIIlIlIIl.release();
            Log.i(this, "Camera released", new Object[0]);
            this.llIIlIlIIl = null;
            this.lllIIlIIlI = null;
            this.IlIllIlllI = null;
        }
        this.llIIIlllll = null;
        this.IllIIlIIII = false;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final Boolean llIIlIIlll() {
        return this.IlIllIlllI;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(ShakeCallback shakeCallback) {
        this.lIIIIIllll = shakeCallback;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void lllIIIlIlI() {
        if (!this.IlllIIIllI) {
            Log.i(this, "Stop preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        this.IlllIIIllI = false;
        Log.i(this, "Camera1Manager.stopPreview", new Object[0]);
        this.IllIIlIIII = true;
        this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIIIll();
            }
        });
    }

    public final /* synthetic */ void lllIlIlIIl() {
        if (this.llIIlIlIIl == null || this.IlIlIlIIlI == 2 || !this.lIlIIIIlIl) {
            return;
        }
        this.IlIlIlIIlI = 2;
        this.llIIlIlIIl.takePicture(null, null, this.IlIIIIIlll);
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(final Context context, final lIIIIIllIl liiiiillil, com.microblink.blinkcard.view.IllIIIIllI illIIIIllI) {
        if (this.IlllIIIllI) {
            Log.i(this, "Start preview has already been called. Ignoring this call!", new Object[0]);
            return;
        }
        Log.i(this, "Camera1Manager.startPreview", new Object[0]);
        this.IlllIIIllI = true;
        this.lIllIIlIIl = illIIIIllI;
        this.IIlIIIllIl = liiiiillil;
        this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl(liiiiillil, context);
            }
        });
    }

    public final void IlIllIlIIl(float f) {
        if (this.llIIlIlIIl != null) {
            try {
                this.llIIlIlIIl.setParameters(new lIlIllIIlI(this.llIIlIlIIl).llIIlIlIIl(this.lllIlIlIIl.llIIlIlIIl(f)).llIIlIlIIl);
            } catch (RuntimeException unused) {
                Log.e(this, "Failed to set zoom level to {}", Float.valueOf(f));
            }
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean IlIllIlIIl() {
        return this.IlIllIlIIl.IllIIIllII.get();
    }

    public final void llIIlIlIIl(lIIIIIllIl liiiiillil, Context context) {
        try {
            Log.i(this, "Opening camera...", new Object[0]);
            Camera cameraLlIIlIlIIl = llIIlIlIIl(liiiiillil.IllIIIIllI);
            this.llIIlIlIIl = cameraLlIIlIlIIl;
            lIIlllIIlI liillliiliLlIIlIlIIl = this.IlIlllllII.llIIlIlIIl(context, cameraLlIIlIlIIl, liiiiillil);
            this.llIIIlllll = liillliiliLlIIlIlIIl;
            Log.i(this, "Camera strategy: {}", liillliiliLlIIlIlIIl);
            Log.i(this, "Camera sensor orientation is {}", Integer.valueOf(this.IlIIlIIIII));
            if (this.IlIIlIIIII == 0) {
                CameraType cameraType = this.IlIIlllIIl;
                if (cameraType == CameraType.CAMERA_BACKFACE) {
                    this.IlIIlIIIII = 90;
                } else if (cameraType == CameraType.CAMERA_FRONTFACE) {
                    this.IlIIlIIIII = 270;
                }
            }
            int i = this.llIllIIlll;
            if (i != 0) {
                Log.i(this, "Rotating camera preview by {} degrees!", Integer.valueOf(i));
                IllIllIllI.llIIlIlIIl(this.llIIlIlIIl, this.llIllIIlll, this.IlIIlIIIII, this.IlIIlllIIl == CameraType.CAMERA_FRONTFACE);
            }
            IlIIlllIIl();
        } catch (Throwable th) {
            Camera camera = this.llIIlIlIIl;
            if (camera != null) {
                camera.release();
                this.llIIlIlIIl = null;
            }
            if (this.lIlllIlIlI.get()) {
                return;
            }
            this.lIllIIlIIl.llIIlIlIIl(th);
        }
    }

    public final /* synthetic */ void IlIllIlIIl(Rect[] rectArr) {
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        if (lllliiilli != null) {
            lllliiilli.llIIlIlIIl(rectArr);
        }
    }

    public final /* synthetic */ void llIIlIlIIl(int i) {
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        if (lllliiilli.llIIlIIlll()) {
            lllliiilli.IllIIIllII();
        }
        Log.i(this, "Rotating camera preview by {} degrees!", Integer.valueOf(i));
        IllIllIllI.llIIlIlIIl(this.llIIlIlIIl, i, this.IlIIlIIIII, this.IlIIlllIIl == CameraType.CAMERA_FRONTFACE);
        this.llIllIIlll = i;
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final boolean llIIlIlIIl() {
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        return lllliiilli != null && lllliiilli.IlIllIlIIl();
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(final boolean z, final SuccessCallback successCallback) {
        if (!IlIllIlllI()) {
            Log.e(this, "Camera does not support torch! Cannot change torch state!", new Object[0]);
            if (successCallback != null) {
                successCallback.onOperationDone(false);
                return;
            }
            return;
        }
        this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl(successCallback, z);
            }
        });
    }

    public final void llIIlIlIIl(SuccessCallback successCallback, boolean z) {
        if (this.llIIlIlIIl == null) {
            Log.e(this, "Camera not yet initialized. Unable to change torch state!", new Object[0]);
            if (successCallback != null) {
                successCallback.onOperationDone(false);
            }
        }
        llllIIIllI lllliiilli = this.lIIIIIlIlI;
        if (lllliiilli != null && lllliiilli.llIIlIIlll()) {
            lllliiilli.IllIIIllII();
        }
        try {
            lIlIllIIlI lililliili = new lIlIllIIlI(this.llIIlIlIIl);
            if (!lililliili.llIIlIlIIl(z)) {
                new Exception("FLASH_MODE_OFF not supported");
            }
            this.llIIlIlIIl.setParameters(lililliili.llIIlIlIIl);
            lIIIIIllll();
            if (successCallback != null) {
                successCallback.onOperationDone(true);
            }
        } catch (RuntimeException unused) {
            if (successCallback != null) {
                successCallback.onOperationDone(false);
            }
        }
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(final float f) {
        this.lllllIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl(f);
            }
        });
    }

    @Override // com.microblink.blinkcard.secured.llIlIIIIIl
    public final void llIIlIlIIl(final Rect[] rectArr) {
        llIIllllIl lliillllil = this.lllIlIlIIl;
        lllllIIIlI llllliiiliIlIllIlIIl = lliillllil.IlIllIlIIl();
        if (!(llllliiiliIlIllIlIIl == null ? false : lliillllil.llIIlIlIIl(llllliiiliIlIllIlIIl.IlIllIlllI))) {
            llIlIlllll llililllll = this.lllllIlIll;
            if (llililllll == null || this.lIIIIIlIlI == null) {
                return;
            }
            llililllll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.IlIllIlIIl(rectArr);
                }
            });
            return;
        }
        Log.e(this, "Setting metering areas not supported on this device", new Object[0]);
    }

    public final llllIIIllI llIIlIlIIl(lIlIllIIlI lililliili) {
        String strLlIIlIlIIl;
        llllIIIllI liliiiilil;
        lIIIIIllIl liiiiillil = this.IIlIIIllIl;
        boolean z = liiiiillil.IlIllIlIIl;
        if (z && liiiiillil.lIlIIIIlIl == 0.0f) {
            liiiiillil.lIlIIIIlIl = 0.2f;
        }
        if (z) {
            Log.i(this, "Optimizing camera parameters for near scanning", new Object[0]);
            strLlIIlIlIIl = lililliili.llIIlIlIIl(lIlIllIIlI.IlIllIlIIl);
        } else {
            strLlIIlIlIIl = lililliili.llIIlIlIIl(lIlIllIIlI.IllIIIllII);
        }
        llIIllllIl lliillllil = this.lllIlIlIIl;
        lIIIIIllIl liiiiillil2 = this.IIlIIIllIl;
        IlllllIIIl illlllIIIl = this.IllIIIllII;
        strLlIIlIlIIl.getClass();
        switch (strLlIIlIlIIl) {
            case "auto":
                Log.v(null, "Activated autofocus", new Object[0]);
                liliiiilil = new lIlIIIIlIl(illlllIIIl, lliillllil);
                break;
            case "macro":
                Log.v(null, "Activated macro focus mode", new Object[0]);
                liliiiilil = new lIlIIIIlIl(illlllIIIl, lliillllil);
                break;
            case "continuous-picture":
                Log.d(null, "Activated continous picture autofocus", new Object[0]);
                liliiiilil = new IIllIlIlII(illlllIIIl, lliillllil, z);
                break;
            default:
                Log.e(null, "Autofocus not supported", new Object[0]);
                if (!liiiiillil2.IllIIIllII) {
                    liliiiilil = new llIlIllIll();
                    break;
                } else {
                    throw new AutoFocusRequiredButNotSupportedException("Autofocus is required, but not supported on this camera");
                }
                break;
        }
        this.IlIllIlllI = Boolean.valueOf(liliiiilil.llIIlIlIIl());
        lililliili.llIIlIlIIl(false);
        String str = lililliili.llIIlIlIIl.get("phase-af-values");
        Log.i(lililliili, "Supported Phase AutoFocus modes: {}", str);
        if (str != null) {
            for (String str2 : str.split(AnalyticsConstants.ANALYTICS_DELIMITER)) {
                if ("on".equals(str2)) {
                    Log.i(lililliili, "Activating Phase Autofocus!", new Object[0]);
                    lililliili.llIIlIlIIl.set("phase-af", "on");
                }
            }
        }
        lililliili.IlIllIlIIl();
        lililliili.llIIlIlIIl();
        lililliili.IllIIIIllI();
        int i = llIIllllIl.IllIIIllII;
        String str3 = Build.MODEL;
        if ("Nexus 4".equals(str3)) {
            lililliili.llIIIlllll();
        } else if (str3.contains("Glass")) {
            lililliili.IllIIIllII();
        } else {
            lililliili.llIIlIlIIl.setPreviewFrameRate(30);
        }
        Log.v(this, "Final parameters: {}", lililliili.llIIlIlIIl.flatten());
        return liliiiilil;
    }

    public final Camera llIIlIlIIl(CameraType cameraType) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        boolean z = false;
        boolean z2 = false;
        for (int i5 = 0; i5 < numberOfCameras; i5++) {
            Camera.getCameraInfo(i5, cameraInfo);
            int i6 = cameraInfo.facing;
            if (i6 == 1) {
                if (i2 == -1) {
                    i4 = cameraInfo.orientation;
                    Log.i(this, "Front facing orientation: {}", Integer.valueOf(i4));
                    Camera cameraOpen = Camera.open(i5);
                    boolean zContains = new lIlIllIIlI(cameraOpen).llIIlIlIIl.getSupportedFocusModes().contains(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE);
                    cameraOpen.release();
                    z = zContains;
                    i2 = i5;
                } else if (!z) {
                    Camera cameraOpen2 = Camera.open(i5);
                    boolean zContains2 = new lIlIllIIlI(cameraOpen2).llIIlIlIIl.getSupportedFocusModes().contains(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE);
                    cameraOpen2.release();
                    if (zContains2) {
                        i4 = cameraInfo.orientation;
                        Log.i(this, "Front facing orientation: {}", Integer.valueOf(i4));
                        i2 = i5;
                        z = true;
                    }
                } else {
                    Log.w(this, "Handling multiple front cameras with autofocus currently not supported! Will use the first found '{}'", Integer.valueOf(i2));
                }
            } else if (i6 == 0) {
                if (i == -1) {
                    i3 = cameraInfo.orientation;
                    Log.i(this, "Back facing orientation: {}", Integer.valueOf(i3));
                    Camera cameraOpen3 = Camera.open(i5);
                    boolean zContains3 = new lIlIllIIlI(cameraOpen3).llIIlIlIIl.getSupportedFocusModes().contains(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE);
                    cameraOpen3.release();
                    z2 = zContains3;
                    i = i5;
                } else if (!z2) {
                    Camera cameraOpen4 = Camera.open(i5);
                    boolean zContains4 = new lIlIllIIlI(cameraOpen4).llIIlIlIIl.getSupportedFocusModes().contains(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE);
                    cameraOpen4.release();
                    if (zContains4) {
                        i3 = cameraInfo.orientation;
                        i = i5;
                        z2 = true;
                    }
                } else {
                    Log.w(this, "Handling multiple back cameras with autofocus currently not supported. Will use the first found '{}'", Integer.valueOf(i));
                }
            }
        }
        CameraType cameraType2 = CameraType.CAMERA_BACKFACE;
        if (cameraType == cameraType2) {
            if (i > -1) {
                this.IlIIlllIIl = cameraType2;
                this.IlIIlIIIII = i3;
                return Camera.open(i);
            }
            throw new RuntimeException("Device does not have back facing camera!");
        }
        CameraType cameraType3 = CameraType.CAMERA_FRONTFACE;
        if (cameraType == cameraType3) {
            if (i2 > -1) {
                this.IlIIlllIIl = cameraType3;
                this.IlIIlIIIII = i4;
                return Camera.open(i2);
            }
            throw new RuntimeException("Device does not have front facing camera!");
        }
        if (i > -1) {
            this.IlIIlllIIl = cameraType2;
            this.IlIIlIIIII = i3;
            return Camera.open(i);
        }
        if (i2 > -1) {
            this.IlIIlllIIl = cameraType3;
            this.IlIIlIIIII = i4;
            return Camera.open(i2);
        }
        throw new RuntimeException("Device does not have cameras!");
    }

    public final void llIIlIlIIl(IlIlIlIIlI ilIlIlIIlI) {
        Camera.Size sizeLlIIlIlIIl = this.llIIIlllll.llIIlIlIIl(ilIlIlIIlI.llIIIlllll, ilIlIlIIlI.IllIIIIllI, this.IlIIlllIIl);
        this.llIIlIIIll = sizeLlIIlIlIIl;
        if (sizeLlIIlIlIIl != null) {
            Log.i(this, "For surface size {}x{} and preset {}, selected preview size is {}x{}", Integer.valueOf(ilIlIlIIlI.llIIIlllll), Integer.valueOf(ilIlIlIIlI.IllIIIIllI), this.IIlIIIllIl.llIIlIlIIl, Integer.valueOf(this.llIIlIIIll.width), Integer.valueOf(this.llIIlIIIll.height));
            return;
        }
        throw new CameraResolutionTooSmallException("Camera preview size could not be chosen!");
    }

    public final void llIIlIlIIl(final Camera1Frame camera1Frame) {
        Runnable runnable = new Runnable() { // from class: com.microblink.blinkcard.secured.lllllIlIll$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl(camera1Frame);
            }
        };
        if (this.lllllIlIll != null) {
            Looper looperMyLooper = Looper.myLooper();
            llIlIlllll llililllll = this.lllllIlIll;
            llililllll.llIIIlllll();
            if (looperMyLooper == llililllll.llIIlIlIIl.getLooper()) {
                runnable.run();
            } else {
                this.lllllIlIll.llIIlIlIIl(runnable);
            }
        }
    }

    public final void llIIlIlIIl(lIIIIIlIlI liiiiilili) {
        Camera camera = this.llIIlIlIIl;
        if (camera != null && !this.IllIIlIIII) {
            byte[] bArr = liiiiilili.llIIlIlIIl;
            if (bArr != null) {
                camera.addCallbackBuffer(bArr);
            }
            llllIIIllI lllliiilli = this.lIIIIIlIlI;
            if (lllliiilli != null) {
                lllliiilli.IllIIIIllI();
                return;
            }
            return;
        }
        Log.w(this, "Camera is released, cannot request another frame", new Object[0]);
    }
}
