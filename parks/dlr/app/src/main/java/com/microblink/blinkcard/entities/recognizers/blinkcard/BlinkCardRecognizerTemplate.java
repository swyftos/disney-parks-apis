package com.microblink.blinkcard.entities.recognizers.blinkcard;

import dg0.z1;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class BlinkCardRecognizerTemplate extends z1 {

    public static class Result {
        private static native int issuerNativeGet(long j);

        public String toString() {
            return "BlinkCard Recognizer";
        }
    }

    private static native int[] anonymizationSettingsNativeGet(long j);

    private static native void anonymizationSettingsNativeSet(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z);

    private static native void livenessStatusCallbackNativeSet(long j, NativeLivenessStatusCallback nativeLivenessStatusCallback);
}
