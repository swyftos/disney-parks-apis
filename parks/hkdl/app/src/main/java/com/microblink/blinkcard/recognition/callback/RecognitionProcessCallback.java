package com.microblink.blinkcard.recognition.callback;

import androidx.annotation.Keep;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.results.ocr.OcrResult;
import java.util.Timer;
import kg0.b;
import qg0.a;
import xg0.i6;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Keep
public final class RecognitionProcessCallback extends BaseRecognitionProcessCallback {
    public RecognitionProcessCallback(i6 i6Var, b bVar, Rectangle rectangle, RecognizerBundle.c cVar) {
        super(i6Var, rectangle, cVar);
        setMetadataCallbacks(bVar);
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
        if (this.mMetadataCallbacks.d() != null) {
            this.mMetadataCallbacks.d().a();
        }
    }

    @Keep
    public void onGlare(boolean z) {
        this.mMetadataCallbacks.e();
        throw null;
    }

    @Keep
    public void onOcrResult(float[] fArr, String str, long j) {
        this.mMetadataCallbacks.f().a(new a(new OcrResult(j, null), str, fArr));
    }

    @Override // com.microblink.blinkcard.recognition.callback.BaseRecognitionProcessCallback
    public void setMetadataCallbacks(b bVar) {
        super.setMetadataCallbacks(bVar);
        nativeSetOcrCallback(this.mNativeContext, bVar.f() != null);
        long j = this.mNativeContext;
        bVar.e();
        nativeSetGlareCallback(j, false);
    }
}
