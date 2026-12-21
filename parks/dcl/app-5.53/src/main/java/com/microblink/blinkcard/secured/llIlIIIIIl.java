package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.Rect;
import com.microblink.blinkcard.hardware.SuccessCallback;
import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;
import com.microblink.blinkcard.hardware.camera.CameraType;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface llIlIIIIIl {
    void IIlIIIllIl();

    boolean IlIllIlIIl();

    boolean IlIllIlllI();

    llIllIlIlI IllIIIIllI();

    int IllIIIllII();

    void dispose();

    void lIIIIIllll();

    CameraType lIlIIIIlIl();

    boolean llIIIlllll();

    Boolean llIIlIIlll();

    void llIIlIlIIl(float f);

    void llIIlIlIIl(Context context, lIIIIIllIl liiiiillil, com.microblink.blinkcard.view.IllIIIIllI illIIIIllI);

    void llIIlIlIIl(ShakeCallback shakeCallback);

    void llIIlIlIIl(boolean z, SuccessCallback successCallback);

    void llIIlIlIIl(Rect[] rectArr);

    boolean llIIlIlIIl();

    void lllIIIlIlI();
}
