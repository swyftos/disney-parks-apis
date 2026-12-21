package com.microblink.blinkcard.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.llIIllllIl;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class FrameAnalyzers {
    public RecognizerBundle IlIllIlIIl;
    public final long llIIlIlIIl;

    static {
        lIlIIllIll.IlIllIlIIl();
    }

    public FrameAnalyzers(RecognizerBundle recognizerBundle, double d) {
        this.llIIlIlIIl = 0L;
        this.IlIllIlIIl = null;
        lIlIIllIll.llIIlIlIIl();
        this.llIIlIlIIl = initializeNativeFrameSupport(NativeRecognizerWrapper.llIIlIlIIl(recognizerBundle.getRecognizers()), recognizerBundle.getFrameQualityEstimationMode().ordinal(), llIIllllIl.IllIIIllII, d);
        this.IlIllIlIIl = recognizerBundle;
    }

    private static native long initializeNativeFrameSupport(long[] jArr, int i, int i2, double d);

    private static native void terminateNativeFrameSupport(long j);

    private static native void updateNativeFrameSupport(long j, long[] jArr, int i, int i2);

    public final void llIIlIlIIl(RecognizerBundle recognizerBundle) {
        if (recognizerBundle.equals(this.IlIllIlIIl)) {
            return;
        }
        updateNativeFrameSupport(this.llIIlIlIIl, NativeRecognizerWrapper.llIIlIlIIl(recognizerBundle.getRecognizers()), recognizerBundle.getFrameQualityEstimationMode().ordinal(), llIIllllIl.IllIIIllII);
        this.IlIllIlIIl = recognizerBundle;
    }

    public final void llIIlIlIIl() {
        terminateNativeFrameSupport(this.llIIlIlIIl);
        this.IlIllIlIIl = null;
    }
}
