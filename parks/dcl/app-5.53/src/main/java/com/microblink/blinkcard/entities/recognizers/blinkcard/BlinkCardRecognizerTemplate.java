package com.microblink.blinkcard.entities.recognizers.blinkcard;

import android.os.Parcel;
import com.microblink.blinkcard.entities.recognizers.blinkid.CombinedResult;
import com.microblink.blinkcard.secured.IllIIlllIl;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class BlinkCardRecognizerTemplate extends IllIIlllIl {
    private NativeLivenessStatusCallback llIIlIlIIl;

    /* JADX INFO: compiled from: line */
    public static class Result {
        private static native int issuerNativeGet(long j);

        public Issuer getIssuer() {
            int iIssuerNativeGet = issuerNativeGet(0L);
            if (iIssuerNativeGet == -1) {
                return null;
            }
            return Issuer.values()[iIssuerNativeGet];
        }

        public String toString() {
            return "BlinkCard Recognizer";
        }
    }

    private static native int[] anonymizationSettingsNativeGet(long j);

    private static native void anonymizationSettingsNativeSet(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z);

    private static native void livenessStatusCallbackNativeSet(long j, NativeLivenessStatusCallback nativeLivenessStatusCallback);

    public BlinkCardAnonymizationSettings getAnonymizationSettings() {
        int[] iArrAnonymizationSettingsNativeGet = anonymizationSettingsNativeGet(0L);
        BlinkCardAnonymizationSettings blinkCardAnonymizationSettings = new BlinkCardAnonymizationSettings();
        if (iArrAnonymizationSettingsNativeGet.length == 7) {
            blinkCardAnonymizationSettings.setCardNumberAnonymizationSettings(new CardNumberAnonymizationSettings(BlinkCardAnonymizationMode.values()[iArrAnonymizationSettingsNativeGet[0]], iArrAnonymizationSettingsNativeGet[1], iArrAnonymizationSettingsNativeGet[2]));
            blinkCardAnonymizationSettings.setCardNumberPrefixAnonymizationMode(BlinkCardAnonymizationMode.values()[iArrAnonymizationSettingsNativeGet[3]]);
            blinkCardAnonymizationSettings.setCvvAnonymizationMode(BlinkCardAnonymizationMode.values()[iArrAnonymizationSettingsNativeGet[4]]);
            blinkCardAnonymizationSettings.setIbanAnonymizationMode(BlinkCardAnonymizationMode.values()[iArrAnonymizationSettingsNativeGet[5]]);
            blinkCardAnonymizationSettings.setOwnerAnonymizationMode(BlinkCardAnonymizationMode.values()[iArrAnonymizationSettingsNativeGet[6]]);
        }
        return blinkCardAnonymizationSettings;
    }

    public CombinedResult getCombinedResult() {
        return null;
    }

    public void setAnonymizationSettings(BlinkCardAnonymizationSettings blinkCardAnonymizationSettings) {
        anonymizationSettingsNativeSet(0L, blinkCardAnonymizationSettings.getCardNumberAnonymizationSettings().anonymizationMode.ordinal(), blinkCardAnonymizationSettings.getCardNumberAnonymizationSettings().prefixDigitsVisible, blinkCardAnonymizationSettings.getCardNumberAnonymizationSettings().suffixDigitsVisible, blinkCardAnonymizationSettings.getCardNumberPrefixAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getCvvAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getIbanAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getOwnerAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getFallbackAnonymization());
    }

    public void setLivenessStatusCallback(LivenessStatusCallback livenessStatusCallback) {
        NativeLivenessStatusCallback nativeLivenessStatusCallback = this.llIIlIlIIl;
        if (nativeLivenessStatusCallback != null) {
            nativeLivenessStatusCallback.llIIlIlIIl = livenessStatusCallback;
            return;
        }
        NativeLivenessStatusCallback nativeLivenessStatusCallback2 = new NativeLivenessStatusCallback(livenessStatusCallback);
        this.llIIlIlIIl = nativeLivenessStatusCallback2;
        livenessStatusCallbackNativeSet(0L, nativeLivenessStatusCallback2);
    }

    public void writeToParcel(Parcel parcel, int i) {
        NativeLivenessStatusCallback nativeLivenessStatusCallback = this.llIIlIlIIl;
        if (nativeLivenessStatusCallback != null) {
            parcel.writeParcelable(nativeLivenessStatusCallback.llIIlIlIIl, i);
        } else {
            parcel.writeParcelable(null, i);
        }
    }
}
