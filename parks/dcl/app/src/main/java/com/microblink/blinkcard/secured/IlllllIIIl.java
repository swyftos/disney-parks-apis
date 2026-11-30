package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.camera.AutofocusListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface IlllllIIIl extends AutofocusListener {
    boolean canReceiveFrame();

    void onCameraFrame(llllllIllI llllllilli);

    void onHighResFrame(llllllIllI llllllilli);
}
