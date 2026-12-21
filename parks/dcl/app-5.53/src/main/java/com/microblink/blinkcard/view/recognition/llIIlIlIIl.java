package com.microblink.blinkcard.view.recognition;

import android.graphics.RectF;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.view.BaseCameraView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIlIIl implements BaseCameraView.VisiblePartUpdateListener {
    public final /* synthetic */ RecognizerRunnerView llIIlIlIIl;

    public llIIlIlIIl(RecognizerRunnerView recognizerRunnerView) {
        this.llIIlIlIIl = recognizerRunnerView;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView.VisiblePartUpdateListener
    public final void onVisiblePartUpdated(RectF rectF) {
        if (this.llIIlIlIIl.IIllIllIII != null) {
            if (RecognizerRunnerView.IllIIIllII(this.llIIlIlIIl)) {
                this.llIIlIlIIl.IlIIlllIll.setVisiblePartRelativeDestination(Rectangle.fromRectF(rectF));
            } else {
                this.llIIlIlIIl.IlIIlllIll.setVisiblePartRelativeDestination(null);
            }
        }
    }
}
