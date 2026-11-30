package com.microblink.blinkcard.view;

import android.graphics.Rect;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
