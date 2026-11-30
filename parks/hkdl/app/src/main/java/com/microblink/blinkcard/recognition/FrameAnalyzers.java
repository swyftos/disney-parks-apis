package com.microblink.blinkcard.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import xg0.k3;
import xg0.p4;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class FrameAnalyzers {
    public final long a;
    public RecognizerBundle b;

    static {
        k3.a();
    }

    public FrameAnalyzers(RecognizerBundle recognizerBundle, double d) {
        this.a = 0L;
        this.b = null;
        k3.b();
        this.a = initializeNativeFrameSupport(NativeRecognizerWrapper.llIIlIlIIl(recognizerBundle.m()), recognizerBundle.j().ordinal(), p4.c, d);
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
        updateNativeFrameSupport(this.a, NativeRecognizerWrapper.llIIlIlIIl(recognizerBundle.m()), recognizerBundle.j().ordinal(), p4.c);
        this.b = recognizerBundle;
    }
}
