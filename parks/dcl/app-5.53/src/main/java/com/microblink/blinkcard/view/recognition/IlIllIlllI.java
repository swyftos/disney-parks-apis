package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import com.microblink.blinkcard.secured.IIlIlIlIlI;
import com.microblink.blinkcard.secured.IIllIlIIII;
import com.microblink.blinkcard.secured.llllllIlll;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIllIlllI implements IIlIlIlIlI, IIllIlIIII, llllllIlll {
    public final /* synthetic */ RecognizerRunnerView llIIlIlIIl;

    public IlIllIlllI(RecognizerRunnerView recognizerRunnerView) {
        this.llIIlIlIIl = recognizerRunnerView;
    }

    @Override // com.microblink.blinkcard.secured.llllllIlll
    public final void onLicenseInformation(String str) {
        this.llIIlIlIIl.lIIIIIllIl.set(true);
        this.llIIlIlIIl.llIIlIlIIl(new lllIIIlIlI(this, str));
    }

    @Override // com.microblink.blinkcard.secured.IIlIlIlIlI
    public final void onRecognitionDone(RecognitionSuccessType recognitionSuccessType) {
        if (this.llIIlIlIIl.lIIIIIllIl.get()) {
            return;
        }
        Log.v(this.llIIlIlIIl, "recognition done", new Object[0]);
        boolean z = recognitionSuccessType == RecognitionSuccessType.PARTIAL;
        RecognizerRunnerView recognizerRunnerView = this.llIIlIlIIl;
        Log.v(recognizerRunnerView, "Is camera active: {}, Should start timer: {}", Boolean.valueOf(recognizerRunnerView.isCameraActive()), Boolean.valueOf(z));
        if (this.llIIlIlIIl.isCameraActive() && z) {
            RecognizerRunnerView recognizerRunnerView2 = this.llIIlIlIIl;
            recognizerRunnerView2.setRecognitionTimeout(recognizerRunnerView2.IlllllIIIl.getNumMsBeforeTimeout());
        } else {
            RecognizerRunnerView.llIIIlllll(this.llIIlIlIIl);
        }
        if (this.llIIlIlIIl.IIllllIIlI != null) {
            this.llIIlIlIIl.IIllllIIlI.onFrameRecognitionDone(recognitionSuccessType);
        }
        if (this.llIIlIlIIl.IlllllIIIl.getRecognitionDebugMode() != RecognizerBundle.RecognitionDebugMode.RECOGNITION) {
            RecognizerRunnerView.llIIlIlIIl(this.llIIlIlIIl, true);
            this.llIIlIlIIl.lllIlIlIIl();
        } else if (recognitionSuccessType == RecognitionSuccessType.SUCCESSFUL) {
            RecognizerRunnerView.llIIlIlIIl(this.llIIlIlIIl, recognitionSuccessType);
        } else {
            this.llIIlIlIIl.lllIlIlIIl();
        }
    }

    @Override // com.microblink.blinkcard.secured.IIlIlIlIlI
    public final void onRecognitionDoneWithTimeout(RecognitionSuccessType recognitionSuccessType) {
        if (this.llIIlIlIIl.lIIIIIllIl.get()) {
            return;
        }
        Log.d(this.llIIlIlIIl, "recognition done with timeout", new Object[0]);
        if (this.llIIlIlIIl.IlllllIIIl.getRecognitionDebugMode() == RecognizerBundle.RecognitionDebugMode.RECOGNITION) {
            RecognizerRunnerView.llIIlIlIIl(this.llIIlIlIIl, recognitionSuccessType);
        } else {
            RecognizerRunnerView.llIIlIlIIl(this.llIIlIlIIl, true);
            this.llIIlIlIIl.lllIlIlIIl();
        }
    }

    @Override // com.microblink.blinkcard.secured.IIllIlIIII
    public final void onRecognizerError(Throwable th) {
        this.llIIlIlIIl.llIIlIlIIl(new lIIIIIllll(this, th));
    }
}
