package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.view.CameraViewGroup;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIlIIIllIl extends CameraViewGroup.CameraViewGroupOrientationChangeListener {
    public final /* synthetic */ RecognizerRunnerView IllIIIllII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IIlIIIllIl(RecognizerRunnerView recognizerRunnerView) {
        super(recognizerRunnerView);
        this.IllIIIllII = recognizerRunnerView;
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup.CameraViewGroupOrientationChangeListener, com.microblink.blinkcard.view.BaseCameraView.BaseOrientationChangeListener, com.microblink.blinkcard.hardware.orientation.OrientationChangeListener
    public final void onOrientationChange(Orientation orientation) {
        super.onOrientationChange(orientation);
        if (this.IllIIIllII.lllIIIllII == null || orientation == Orientation.ORIENTATION_UNKNOWN || !this.IllIIIllII.llIIlIlIIl(orientation) || !this.IllIIIllII.IIIlllIlII || this.IllIIIllII.IIllIIllll == null) {
            return;
        }
        this.IllIIIllII.IlIllIlIIl(orientation);
        this.IllIIIllII.IlIIlllIll.setScanningRegion(this.IllIIIllII.lIlIllIIlI);
    }
}
