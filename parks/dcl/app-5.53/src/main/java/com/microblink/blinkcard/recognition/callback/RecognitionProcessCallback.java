package com.microblink.blinkcard.recognition.callback;

import androidx.annotation.Keep;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.metadata.MetadataCallbacks;
import com.microblink.blinkcard.metadata.ocr.DisplayableOcrResult;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.results.ocr.OcrResult;
import com.microblink.blinkcard.secured.llllllIlll;
import java.util.Timer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Keep
public final class RecognitionProcessCallback extends BaseRecognitionProcessCallback {
    public RecognitionProcessCallback(llllllIlll llllllilll, MetadataCallbacks metadataCallbacks, Rectangle rectangle, RecognizerBundle.RecognitionDebugMode recognitionDebugMode) {
        super(llllllilll, rectangle, recognitionDebugMode);
        setMetadataCallbacks(metadataCallbacks);
    }

    private static native void nativeSetGlareCallback(long j, boolean z);

    private static native void nativeSetOcrCallback(long j, boolean z);

    @Keep
    public void onFirstSideResult() {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.mNativeRecognizerWrapper;
        if (nativeRecognizerWrapper != null) {
            Timer timer = nativeRecognizerWrapper.IllIIIllII;
            if (timer != null) {
                timer.cancel();
            }
            nativeRecognizerWrapper.IlIllIlIIl = false;
            nativeRecognizerWrapper.IllIIIllII = null;
        }
        if (this.mMetadataCallbacks.getFirstSideRecognitionCallback() != null) {
            this.mMetadataCallbacks.getFirstSideRecognitionCallback().onFirstSideRecognitionFinished();
        }
    }

    @Keep
    public void onGlare(boolean z) {
        this.mMetadataCallbacks.getGlareCallback().onGlare(z);
    }

    @Keep
    public void onOcrResult(float[] fArr, String str, long j) {
        this.mMetadataCallbacks.getOcrCallback().onOcrResult(new DisplayableOcrResult(new OcrResult(j, null), str, fArr));
    }

    @Override // com.microblink.blinkcard.recognition.callback.BaseRecognitionProcessCallback
    public void setMetadataCallbacks(MetadataCallbacks metadataCallbacks) {
        super.setMetadataCallbacks(metadataCallbacks);
        nativeSetOcrCallback(this.mNativeContext, metadataCallbacks.getOcrCallback() != null);
        nativeSetGlareCallback(this.mNativeContext, metadataCallbacks.getGlareCallback() != null);
    }
}
