package com.microblink.blinkcard.view;

import android.graphics.Rect;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class lIlIIIIlIl implements Runnable {
    public final /* synthetic */ BaseCameraView.BaseCameraListener IlIllIlIIl;
    public final /* synthetic */ Rect[] llIIlIlIIl;

    public lIlIIIIlIl(BaseCameraView.BaseCameraListener baseCameraListener, Rect[] rectArr) {
        this.IlIllIlIIl = baseCameraListener;
        this.llIIlIlIIl = rectArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.IlIllIlIIl.llIIlIlIIl.llIIlIlIIl.onAutofocusStarted(BaseCameraView.llIIlIlIIl(this.IlIllIlIIl.llIIlIlIIl, this.llIIlIlIIl));
    }
}
