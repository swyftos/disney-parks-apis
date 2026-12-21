package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.camera.AutofocusListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface IlllllIIIl extends AutofocusListener {
    boolean canReceiveFrame();

    void onCameraFrame(llllllIllI llllllilli);

    void onHighResFrame(llllllIllI llllllilli);
}
