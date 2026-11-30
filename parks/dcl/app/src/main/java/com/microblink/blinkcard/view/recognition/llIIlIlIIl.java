package com.microblink.blinkcard.view.recognition;

import android.graphics.RectF;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.view.BaseCameraView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
