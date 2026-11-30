package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.view.CameraViewGroup;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class a extends CameraViewGroup.a {
    public final /* synthetic */ RecognizerRunnerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(RecognizerRunnerView recognizerRunnerView) {
        super(recognizerRunnerView);
        this.c = recognizerRunnerView;
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup.a, com.microblink.blinkcard.view.BaseCameraView.c, mf0.b
    public final void a(mf0.a aVar) {
        super.a(aVar);
        if (this.c.O == null || aVar == mf0.a.ORIENTATION_UNKNOWN || !this.c.E(aVar) || !this.c.W || this.c.T == null) {
            return;
        }
        this.c.S(aVar);
        this.c.Q.setScanningRegion(this.c.V);
    }
}
