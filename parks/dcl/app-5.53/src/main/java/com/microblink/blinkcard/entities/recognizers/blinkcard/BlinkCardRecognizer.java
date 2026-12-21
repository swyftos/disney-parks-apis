package com.microblink.blinkcard.entities.recognizers.blinkcard;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.blinkid.CombinedRecognizer;
import com.microblink.blinkcard.entities.recognizers.blinkid.CombinedResult;
import com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.FullDocumentImageOptions;
import com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.dpi.DpiOptionsUtils;
import com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.dpi.FullDocumentImageDpiOptions;
import com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.encode.EncodeFullDocumentImagesOptions;
import com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.extension.FullDocumentImageExtensionOptions;
import com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.extension.ImageExtensionFactors;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.image.ImageBuilder;
import com.microblink.blinkcard.results.date.Date;
import com.microblink.blinkcard.secured.lIlIIllIll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class BlinkCardRecognizer extends Recognizer<Result> implements CombinedRecognizer, FullDocumentImageOptions, FullDocumentImageDpiOptions, FullDocumentImageExtensionOptions, EncodeFullDocumentImagesOptions {
    public static final Parcelable.Creator<BlinkCardRecognizer> CREATOR;
    private NativeLivenessStatusCallback IllIIIllII;

    /* JADX INFO: compiled from: line */
    public static final class Result extends Recognizer.Result implements CombinedResult {
        public static final Parcelable.Creator<Result> CREATOR = new Parcelable.Creator<Result>() { // from class: com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer.Result.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Result createFromParcel(Parcel parcel) {
                Result result = new Result(Result.nativeConstruct());
                result.llIIlIlIIl(parcel);
                return result;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Result[] newArray(int i) {
                return new Result[i];
            }
        };

        protected Result(long j) {
            super(j);
        }

        private static native String cardNumberNativeGet(long j);

        private static native String cardNumberPrefixNativeGet(long j);

        private static native boolean cardNumberValidNativeGet(long j);

        private static native String cvvNativeGet(long j);

        private static native long documentLivenessCheckNativeGet(long j);

        private static native byte[] encodedFirstSideFullDocumentImageNativeGet(long j);

        private static native byte[] encodedSecondSideFullDocumentImageNativeGet(long j);

        private static native Date expiryDateNativeGet(long j);

        private static native boolean firstSideAnonymizedNativeGet(long j);

        private static native boolean firstSideBlurredNativeGet(long j);

        private static native long firstSideFullDocumentImageNativeGet(long j);

        private static native String ibanNativeGet(long j);

        private static native int issuerNativeGet(long j);

        /* JADX INFO: Access modifiers changed from: private */
        public static native long nativeConstruct();

        private static native long nativeCopy(long j);

        private static native void nativeDeserialize(long j, byte[] bArr);

        private static native void nativeDestruct(long j);

        private static native byte[] nativeSerialize(long j);

        private static native String ownerNativeGet(long j);

        private static native int processingStatusNativeGet(long j);

        private static native boolean scanningFirstSideDoneNativeGet(long j);

        private static native boolean secondSideAnonymizedNativeGet(long j);

        private static native boolean secondSideBlurredNativeGet(long j);

        private static native long secondSideFullDocumentImageNativeGet(long j);

        public String getCardNumber() {
            return cardNumberNativeGet(getNativeContext());
        }

        public String getCardNumberPrefix() {
            return cardNumberPrefixNativeGet(getNativeContext());
        }

        public String getCvv() {
            return cvvNativeGet(getNativeContext());
        }

        public DocumentLivenessCheckResult getDocumentLivenessCheck() {
            long jDocumentLivenessCheckNativeGet = documentLivenessCheckNativeGet(getNativeContext());
            if (jDocumentLivenessCheckNativeGet != 0) {
                return new DocumentLivenessCheckResult(jDocumentLivenessCheckNativeGet, this);
            }
            throw new RuntimeException("Invalid native context for documentLivenessCheck");
        }

        public byte[] getEncodedFirstSideFullDocumentImage() {
            return encodedFirstSideFullDocumentImageNativeGet(getNativeContext());
        }

        public byte[] getEncodedSecondSideFullDocumentImage() {
            return encodedSecondSideFullDocumentImageNativeGet(getNativeContext());
        }

        public Date getExpiryDate() {
            return expiryDateNativeGet(getNativeContext());
        }

        public Image getFirstSideFullDocumentImage() {
            long jFirstSideFullDocumentImageNativeGet = firstSideFullDocumentImageNativeGet(getNativeContext());
            if (jFirstSideFullDocumentImageNativeGet != 0) {
                return ImageBuilder.buildImageFromNativeContext(jFirstSideFullDocumentImageNativeGet, true, this);
            }
            return null;
        }

        public String getIban() {
            return ibanNativeGet(getNativeContext());
        }

        public Issuer getIssuer() {
            int iIssuerNativeGet = issuerNativeGet(getNativeContext());
            if (iIssuerNativeGet == -1) {
                return null;
            }
            return Issuer.values()[iIssuerNativeGet];
        }

        public String getOwner() {
            return ownerNativeGet(getNativeContext());
        }

        public BlinkCardProcessingStatus getProcessingStatus() {
            return BlinkCardProcessingStatus.values()[processingStatusNativeGet(getNativeContext())];
        }

        public Image getSecondSideFullDocumentImage() {
            long jSecondSideFullDocumentImageNativeGet = secondSideFullDocumentImageNativeGet(getNativeContext());
            if (jSecondSideFullDocumentImageNativeGet != 0) {
                return ImageBuilder.buildImageFromNativeContext(jSecondSideFullDocumentImageNativeGet, true, this);
            }
            return null;
        }

        public boolean isCardNumberValid() {
            return cardNumberValidNativeGet(getNativeContext());
        }

        public boolean isFirstSideAnonymized() {
            return firstSideAnonymizedNativeGet(getNativeContext());
        }

        public boolean isFirstSideBlurred() {
            return firstSideBlurredNativeGet(getNativeContext());
        }

        @Override // com.microblink.blinkcard.entities.recognizers.blinkid.CombinedResult
        public boolean isScanningFirstSideDone() {
            return scanningFirstSideDoneNativeGet(getNativeContext());
        }

        public boolean isSecondSideAnonymized() {
            return secondSideAnonymizedNativeGet(getNativeContext());
        }

        public boolean isSecondSideBlurred() {
            return secondSideBlurredNativeGet(getNativeContext());
        }

        public String toString() {
            return "BlinkCard Recognizer";
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final byte[] llIIlIlIIl() {
            return nativeSerialize(getNativeContext());
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final void llIIlIlIIl(byte[] bArr) {
            nativeDeserialize(getNativeContext(), bArr);
        }

        @Override // com.microblink.blinkcard.entities.recognizers.Recognizer.Result, com.microblink.blinkcard.entities.Entity.Result
        /* JADX INFO: renamed from: clone */
        public Result mo1010clone() {
            return new Result(nativeCopy(getNativeContext()));
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final void llIIlIlIIl(long j) {
            nativeDestruct(j);
        }
    }

    static {
        lIlIIllIll.llIIlIlIIl();
        CREATOR = new Parcelable.Creator<BlinkCardRecognizer>() { // from class: com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardRecognizer.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BlinkCardRecognizer createFromParcel(Parcel parcel) {
                return new BlinkCardRecognizer(parcel, BlinkCardRecognizer.nativeConstruct(), 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BlinkCardRecognizer[] newArray(int i) {
                return new BlinkCardRecognizer[i];
            }
        };
    }

    /* synthetic */ BlinkCardRecognizer(Parcel parcel, long j, int i) {
        this(parcel, j);
    }

    private static native boolean allowBlurFilterNativeGet(long j);

    private static native void allowBlurFilterNativeSet(long j, boolean z);

    private static native boolean allowInvalidCardNumberNativeGet(long j);

    private static native void allowInvalidCardNumberNativeSet(long j, boolean z);

    private static native int[] anonymizationSettingsNativeGet(long j);

    private static native void anonymizationSettingsNativeSet(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z);

    private static native boolean encodeFullDocumentImageNativeGet(long j);

    private static native void encodeFullDocumentImageNativeSet(long j, boolean z);

    private static native boolean extractCvvNativeGet(long j);

    private static native void extractCvvNativeSet(long j, boolean z);

    private static native boolean extractExpiryDateNativeGet(long j);

    private static native void extractExpiryDateNativeSet(long j, boolean z);

    private static native boolean extractIbanNativeGet(long j);

    private static native void extractIbanNativeSet(long j, boolean z);

    private static native boolean extractOwnerNativeGet(long j);

    private static native void extractOwnerNativeSet(long j, boolean z);

    private static native int fullDocumentImageDpiNativeGet(long j);

    private static native void fullDocumentImageDpiNativeSet(long j, int i);

    private static native float[] fullDocumentImageExtensionFactorsNativeGet(long j);

    private static native void fullDocumentImageExtensionFactorsNativeSet(long j, float[] fArr);

    private static native float handDocumentOverlapThresholdNativeGet(long j);

    private static native void handDocumentOverlapThresholdNativeSet(long j, float f);

    private static native float handScaleThresholdNativeGet(long j);

    private static native void handScaleThresholdNativeSet(long j, float f);

    private static native void livenessStatusCallbackNativeSet(long j, NativeLivenessStatusCallback nativeLivenessStatusCallback);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeConstruct();

    private static native void nativeConsumeResult(long j, long j2);

    private static native long nativeCopy(long j);

    private static native void nativeDeserialize(long j, byte[] bArr);

    private static native void nativeDestruct(long j);

    private static native byte[] nativeSerialize(long j);

    private static native float paddingEdgeNativeGet(long j);

    private static native void paddingEdgeNativeSet(long j, float f);

    private static native int photocopyAnalysisMatchLevelNativeGet(long j);

    private static native void photocopyAnalysisMatchLevelNativeSet(long j, int i);

    private static native boolean returnFullDocumentImageNativeGet(long j);

    private static native void returnFullDocumentImageNativeSet(long j, boolean z);

    private static native int screenAnalysisMatchLevelNativeGet(long j);

    private static native void screenAnalysisMatchLevelNativeSet(long j, int i);

    private static native int tiltDetectionLevelNativeGet(long j);

    private static native void tiltDetectionLevelNativeSet(long j, int i);

    @Override // com.microblink.blinkcard.entities.Entity
    public void consumeResultFrom(Entity entity) {
        if (this != entity) {
            if (!(entity instanceof BlinkCardRecognizer)) {
                throw new IllegalArgumentException("Parameter type has to be BlinkCardRecognizer");
            }
            nativeConsumeResult(getNativeContext(), entity.getResult().getNativeContext());
        }
    }

    public BlinkCardAnonymizationSettings getAnonymizationSettings() {
        int[] iArrAnonymizationSettingsNativeGet = anonymizationSettingsNativeGet(getNativeContext());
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

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.CombinedRecognizer
    public CombinedResult getCombinedResult() {
        return (CombinedResult) getResult();
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.dpi.FullDocumentImageDpiOptions
    public int getFullDocumentImageDpi() {
        return fullDocumentImageDpiNativeGet(getNativeContext());
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.extension.FullDocumentImageExtensionOptions
    public ImageExtensionFactors getFullDocumentImageExtensionFactors() {
        return ImageExtensionFactors.createFromArray(fullDocumentImageExtensionFactorsNativeGet(getNativeContext()));
    }

    public float getHandDocumentOverlapThreshold() {
        return handDocumentOverlapThresholdNativeGet(getNativeContext());
    }

    public float getHandScaleThreshold() {
        return handScaleThresholdNativeGet(getNativeContext());
    }

    public float getPaddingEdge() {
        return paddingEdgeNativeGet(getNativeContext());
    }

    public MatchLevel getPhotocopyAnalysisMatchLevel() {
        return MatchLevel.values()[photocopyAnalysisMatchLevelNativeGet(getNativeContext())];
    }

    public MatchLevel getScreenAnalysisMatchLevel() {
        return MatchLevel.values()[screenAnalysisMatchLevelNativeGet(getNativeContext())];
    }

    public DetectionLevel getTiltDetectionLevel() {
        return DetectionLevel.values()[tiltDetectionLevelNativeGet(getNativeContext())];
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void llIIlIlIIl(Parcel parcel) {
        LivenessStatusCallback livenessStatusCallback = (LivenessStatusCallback) parcel.readParcelable(NativeLivenessStatusCallback.class.getClassLoader());
        this.IllIIIllII = null;
        if (livenessStatusCallback != null) {
            this.IllIIIllII = new NativeLivenessStatusCallback(livenessStatusCallback);
        }
        livenessStatusCallbackNativeSet(getNativeContext(), this.IllIIIllII);
        super.llIIlIlIIl(parcel);
    }

    public void setAllowBlurFilter(boolean z) {
        allowBlurFilterNativeSet(getNativeContext(), z);
    }

    public void setAllowInvalidCardNumber(boolean z) {
        allowInvalidCardNumberNativeSet(getNativeContext(), z);
    }

    public void setAnonymizationSettings(BlinkCardAnonymizationSettings blinkCardAnonymizationSettings) {
        anonymizationSettingsNativeSet(getNativeContext(), blinkCardAnonymizationSettings.getCardNumberAnonymizationSettings().anonymizationMode.ordinal(), blinkCardAnonymizationSettings.getCardNumberAnonymizationSettings().prefixDigitsVisible, blinkCardAnonymizationSettings.getCardNumberAnonymizationSettings().suffixDigitsVisible, blinkCardAnonymizationSettings.getCardNumberPrefixAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getCvvAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getIbanAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getOwnerAnonymizationMode().ordinal(), blinkCardAnonymizationSettings.getFallbackAnonymization());
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.encode.EncodeFullDocumentImagesOptions
    public void setEncodeFullDocumentImage(boolean z) {
        encodeFullDocumentImageNativeSet(getNativeContext(), z);
    }

    public void setExtractCvv(boolean z) {
        extractCvvNativeSet(getNativeContext(), z);
    }

    public void setExtractExpiryDate(boolean z) {
        extractExpiryDateNativeSet(getNativeContext(), z);
    }

    public void setExtractIban(boolean z) {
        extractIbanNativeSet(getNativeContext(), z);
    }

    public void setExtractOwner(boolean z) {
        extractOwnerNativeSet(getNativeContext(), z);
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.dpi.FullDocumentImageDpiOptions
    public void setFullDocumentImageDpi(int i) {
        DpiOptionsUtils.checkDpiRange(i);
        fullDocumentImageDpiNativeSet(getNativeContext(), i);
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.extension.FullDocumentImageExtensionOptions
    public void setFullDocumentImageExtensionFactors(ImageExtensionFactors imageExtensionFactors) {
        fullDocumentImageExtensionFactorsNativeSet(getNativeContext(), imageExtensionFactors.serializeToArray());
    }

    public void setHandDocumentOverlapThreshold(float f) {
        handDocumentOverlapThresholdNativeSet(getNativeContext(), f);
    }

    public void setHandScaleThreshold(float f) {
        handScaleThresholdNativeSet(getNativeContext(), f);
    }

    public void setLivenessStatusCallback(LivenessStatusCallback livenessStatusCallback) {
        NativeLivenessStatusCallback nativeLivenessStatusCallback = this.IllIIIllII;
        if (nativeLivenessStatusCallback != null) {
            nativeLivenessStatusCallback.llIIlIlIIl = livenessStatusCallback;
        } else {
            this.IllIIIllII = new NativeLivenessStatusCallback(livenessStatusCallback);
            livenessStatusCallbackNativeSet(getNativeContext(), this.IllIIIllII);
        }
    }

    public void setPaddingEdge(float f) {
        paddingEdgeNativeSet(getNativeContext(), f);
    }

    public void setPhotocopyAnalysisMatchLevel(MatchLevel matchLevel) {
        photocopyAnalysisMatchLevelNativeSet(getNativeContext(), matchLevel.ordinal());
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.FullDocumentImageOptions
    public void setReturnFullDocumentImage(boolean z) {
        returnFullDocumentImageNativeSet(getNativeContext(), z);
    }

    public void setScreenAnalysisMatchLevel(MatchLevel matchLevel) {
        screenAnalysisMatchLevelNativeSet(getNativeContext(), matchLevel.ordinal());
    }

    public void setTiltDetectionLevel(DetectionLevel detectionLevel) {
        tiltDetectionLevelNativeSet(getNativeContext(), detectionLevel.ordinal());
    }

    public boolean shouldAllowBlurFilter() {
        return allowBlurFilterNativeGet(getNativeContext());
    }

    public boolean shouldAllowInvalidCardNumber() {
        return allowInvalidCardNumberNativeGet(getNativeContext());
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.encode.EncodeFullDocumentImagesOptions
    public boolean shouldEncodeFullDocumentImage() {
        return encodeFullDocumentImageNativeGet(getNativeContext());
    }

    public boolean shouldExtractCvv() {
        return extractCvvNativeGet(getNativeContext());
    }

    public boolean shouldExtractExpiryDate() {
        return extractExpiryDateNativeGet(getNativeContext());
    }

    public boolean shouldExtractIban() {
        return extractIbanNativeGet(getNativeContext());
    }

    public boolean shouldExtractOwner() {
        return extractOwnerNativeGet(getNativeContext());
    }

    @Override // com.microblink.blinkcard.entities.recognizers.blinkid.imageoptions.FullDocumentImageOptions
    public boolean shouldReturnFullDocumentImage() {
        return returnFullDocumentImageNativeGet(getNativeContext());
    }

    @Override // com.microblink.blinkcard.entities.Entity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        NativeLivenessStatusCallback nativeLivenessStatusCallback = this.IllIIIllII;
        if (nativeLivenessStatusCallback != null) {
            parcel.writeParcelable(nativeLivenessStatusCallback.llIIlIlIIl, i);
        } else {
            parcel.writeParcelable(null, i);
        }
        super.writeToParcel(parcel, i);
    }

    public BlinkCardRecognizer() {
        this(nativeConstruct());
    }

    private BlinkCardRecognizer(long j) {
        super(j, new Result(Entity.nativeGetNativeResultContext(j)));
    }

    private BlinkCardRecognizer(Parcel parcel, long j) {
        super(j, new Result(Entity.nativeGetNativeResultContext(j)), parcel);
    }

    @Override // com.microblink.blinkcard.entities.recognizers.Recognizer, com.microblink.blinkcard.entities.Entity
    /* JADX INFO: renamed from: clone */
    public BlinkCardRecognizer mo1009clone() {
        return new BlinkCardRecognizer(nativeCopy(getNativeContext()));
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void llIIlIlIIl(long j) {
        nativeDestruct(j);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final byte[] llIIlIlIIl() {
        return nativeSerialize(getNativeContext());
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void llIIlIlIIl(byte[] bArr) {
        nativeDeserialize(getNativeContext(), bArr);
    }
}
