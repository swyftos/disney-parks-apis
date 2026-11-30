package com.microblink.blinkcard.secured;

import android.hardware.Camera;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.microblink.blinkcard.hardware.camera.AutofocusListener;
import com.microblink.blinkcard.util.Log;
import java.util.List;
import java.util.Timer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIIlllll implements Camera.AutoFocusCallback {
    public final /* synthetic */ lIlIIIIlIl llIIlIlIIl;

    public llIIIlllll(lIlIIIIlIl liliiiilil) {
        this.llIIlIlIIl = liliiiilil;
    }

    public final void llIIlIlIIl(String str) {
        Camera camera = this.llIIlIlIIl.llIIlIlIIl;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            String focusMode = parameters.getFocusMode();
            if (supportedFocusModes == null || !supportedFocusModes.contains(str) || str.equals(focusMode)) {
                return;
            }
            parameters.setFocusMode(str);
            Log.d(this.llIIlIlIIl, "Setting focus mode to {}", str);
            try {
                this.llIIlIlIIl.llIIlIlIIl.setParameters(parameters);
            } catch (RuntimeException e) {
                Log.e(this.llIIlIlIIl, e, "Setting new camera parameters failed!", new Object[0]);
            }
        } catch (RuntimeException e2) {
            Log.w(this, e2, "Failed to get camera parameters! Cannot set focus mode!", new Object[0]);
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        AutofocusListener autofocusListener;
        Camera camera2;
        lIlIIIIlIl liliiiilil = this.llIIlIlIIl;
        AutofocusListener autofocusListener2 = liliiiilil.llIIlIIlll;
        if (autofocusListener2 != null) {
            autofocusListener2.onAutofocusStopped(liliiiilil.IIlIIIllIl);
        }
        this.llIIlIlIIl.IllIIIllII = false;
        this.llIIlIlIIl.lllIIIlIlI--;
        Log.i(this.llIIlIlIIl, "Autofocus request ended with {}. Request count: {}", Boolean.valueOf(z), Integer.valueOf(this.llIIlIlIIl.lllIIIlIlI));
        llIIllllIl lliillllil = this.llIIlIlIIl.lIIIIIllll;
        lllllIIIlI llllliiiliIlIllIlIIl = lliillllil.IlIllIlIIl();
        if (llllliiiliIlIllIlIIl == null ? false : lliillllil.llIIlIlIIl(llllliiiliIlIllIlIIl.lllIIIlIlI)) {
            Log.i(this.llIIlIlIIl, "This is a device with untrusty focus. We will assume that focus has succeeded!", new Object[0]);
            z = true;
        }
        this.llIIlIlIIl.IlIllIlIIl = z;
        boolean z2 = this.llIIlIlIIl.IlIllIlIIl;
        lIlIIIIlIl liliiiilil2 = this.llIIlIlIIl;
        int i = liliiiilil2.lIlIIIIlIl;
        if (z) {
            Timer timer = liliiiilil2.llIIIlllll;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            liliiiilil2.llIIIlllll = timer2;
            timer2.schedule(new IllIIIllII(liliiiilil2), 3000L);
            Log.v(liliiiilil2, "focus timer set", new Object[0]);
            this.llIIlIlIIl.lIlIIIIlIl = 0;
            return;
        }
        if (liliiiilil2.IllIIIIllI) {
            return;
        }
        lIlIIIIlIl liliiiilil3 = this.llIIlIlIIl;
        int i2 = liliiiilil3.lIlIIIIlIl + 1;
        liliiiilil3.lIlIIIIlIl = i2;
        if (i2 % 2 == 0 && (camera2 = liliiiilil3.llIIlIlIIl) != null) {
            try {
                String focusMode = camera2.getParameters().getFocusMode();
                if ("macro".equals(focusMode)) {
                    llIIlIlIIl(PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE);
                } else if (PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE.equals(focusMode)) {
                    llIIlIlIIl("macro");
                }
            } catch (RuntimeException e) {
                Log.w(this, e, "Failed to get camera parameters. Cannot toggle autofocus mode!", new Object[0]);
            }
        }
        lIlIIIIlIl liliiiilil4 = this.llIIlIlIIl;
        if (liliiiilil4.lIlIIIIlIl == 4 && (autofocusListener = liliiiilil4.llIIlIIlll) != null) {
            autofocusListener.onAutofocusFailed();
        }
        lIlIIIIlIl liliiiilil5 = this.llIIlIlIIl;
        Timer timer3 = liliiiilil5.llIIIlllll;
        if (timer3 != null) {
            timer3.cancel();
        }
        Timer timer4 = new Timer();
        liliiiilil5.llIIIlllll = timer4;
        timer4.schedule(new IllIIIllII(liliiiilil5), 3000L);
        Log.v(liliiiilil5, "focus timer set", new Object[0]);
    }
}
