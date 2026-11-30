package com.microblink.blinkcard.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import dg0.l3;
import dg0.q4;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class FrameAnalyzers {
    public final long a;
    public RecognizerBundle b;

    static {
        l3.a();
    }

    public FrameAnalyzers(RecognizerBundle recognizerBundle, double d) {
        this.a = 0L;
        this.b = null;
        l3.b();
        this.a = initializeNativeFrameSupport(NativeRecognizerWrapper.llIIlIlIIl(recognizerBundle.l()), recognizerBundle.i().ordinal(), q4.c, d);
        this.b = recognizerBundle;
    }

    private static native long initializeNativeFrameSupport(long[] jArr, int i, int i2, double d);

    private static native void terminateNativeFrameSupport(long j);

    private static native void updateNativeFrameSupport(long j, long[] jArr, int i, int i2);

    public final void a() {
        terminateNativeFrameSupport(this.a);
        this.b = null;
    }

    public final void b(RecognizerBundle recognizerBundle) {
        if (recognizerBundle.equals(this.b)) {
            return;
        }
        updateNativeFrameSupport(this.a, NativeRecognizerWrapper.llIIlIlIIl(recognizerBundle.l()), recognizerBundle.i().ordinal(), q4.c);
        this.b = recognizerBundle;
    }
}
