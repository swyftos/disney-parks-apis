package com.microblink.blinkcard.view.recognition;

import android.graphics.RectF;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.view.BaseCameraView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j implements BaseCameraView.e {
    public final /* synthetic */ RecognizerRunnerView a;

    public j(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView.e
    public final void a(RectF rectF) {
        if (this.a.h0 != null) {
            if (RecognizerRunnerView.U(this.a)) {
                this.a.P.setVisiblePartRelativeDestination(Rectangle.a(rectF));
            } else {
                this.a.P.setVisiblePartRelativeDestination(null);
            }
        }
    }
}
