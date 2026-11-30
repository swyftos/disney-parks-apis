package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.view.CameraViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a extends CameraViewGroup.a {
    public final /* synthetic */ RecognizerRunnerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(RecognizerRunnerView recognizerRunnerView) {
        super(recognizerRunnerView);
        this.c = recognizerRunnerView;
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup.a, com.microblink.blinkcard.view.BaseCameraView.c, gg0.b
    public final void a(gg0.a aVar) {
        super.a(aVar);
        if (this.c.O == null || aVar == gg0.a.ORIENTATION_UNKNOWN || !this.c.D(aVar) || !this.c.U || this.c.S == null) {
            return;
        }
        this.c.Q(aVar);
        this.c.P.setScanningRegion(this.c.T);
    }
}
