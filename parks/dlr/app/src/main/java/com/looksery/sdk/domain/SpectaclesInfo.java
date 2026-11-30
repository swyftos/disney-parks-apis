package com.looksery.sdk.domain;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Deprecated
public final class SpectaclesInfo {
    private static final float[] IDENTITY_MAT3x3 = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    private static final float[] IDENTITY_MAT4x4 = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    private static final float NEWPORT_BASELINE_MM = 112.1f;
    private String mAdjustmentPath;
    float mBaselineMillimeters;
    private String mCalibrationPath;
    private float mFovHorizontal;
    private float mFovVertical;
    private int mFrameIndex;
    private int mHeight;
    private boolean mIsPhoto;
    private float[] mLeftAlignmentComp;
    float[] mLeftExtrinsics;
    private SpectaclesLut mLeftFisheyeToRectifiedLut;
    private float[] mRightAlignmentComp;
    float[] mRightExtrinsics;
    private SpectaclesLut mRightFisheyeToRectifiedLut;
    private boolean mSingleFrameMode;
    private String mSkyClassifierPath;
    private SpectaclesVersion mSpectaclesVersion;
    float[] mStabilizationData;
    StereoRenderMode mStereoRenderMode;
    private int mWidth;

    public static final class SpectaclesLut {
        private final byte[] dataBytes;
        private final int height;
        private final int width;

        public SpectaclesLut(byte[] bArr, int i, int i2) {
            this.dataBytes = bArr;
            this.width = i;
            this.height = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SpectaclesLut.class != obj.getClass()) {
                return false;
            }
            SpectaclesLut spectaclesLut = (SpectaclesLut) obj;
            if (this.width == spectaclesLut.width && this.height == spectaclesLut.height) {
                return Arrays.equals(this.dataBytes, spectaclesLut.dataBytes);
            }
            return false;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.dataBytes) * 31) + this.width) * 31) + this.height;
        }
    }

    public enum SpectaclesVersion {
        NOT_APPLICABLE,
        NEWPORT,
        HERMOSA
    }

    public enum StereoRenderMode {
        NOT_APPLICABLE,
        VERTICAL,
        HORIZONTAL
    }

    public SpectaclesInfo(SpectaclesVersion spectaclesVersion, boolean z, int i, int i2) {
        this(spectaclesVersion, z, i, i2, 0, null, null, null, null, null, false);
    }

    private static void checkValidArray(float[] fArr, int i, String str) {
        if (fArr.length != i) {
            throw new IllegalArgumentException(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && SpectaclesInfo.class == obj.getClass()) {
            SpectaclesInfo spectaclesInfo = (SpectaclesInfo) obj;
            if (this.mIsPhoto != spectaclesInfo.mIsPhoto || this.mWidth != spectaclesInfo.mWidth || this.mHeight != spectaclesInfo.mHeight || Float.compare(spectaclesInfo.mFovHorizontal, this.mFovHorizontal) != 0 || Float.compare(spectaclesInfo.mFovVertical, this.mFovVertical) != 0 || this.mSingleFrameMode != spectaclesInfo.mSingleFrameMode || this.mFrameIndex != spectaclesInfo.mFrameIndex || Float.compare(spectaclesInfo.mBaselineMillimeters, this.mBaselineMillimeters) != 0 || this.mSpectaclesVersion != spectaclesInfo.mSpectaclesVersion) {
                return false;
            }
            SpectaclesLut spectaclesLut = this.mLeftFisheyeToRectifiedLut;
            if (spectaclesLut == null ? spectaclesInfo.mLeftFisheyeToRectifiedLut != null : !spectaclesLut.equals(spectaclesInfo.mLeftFisheyeToRectifiedLut)) {
                return false;
            }
            SpectaclesLut spectaclesLut2 = this.mRightFisheyeToRectifiedLut;
            if (spectaclesLut2 == null ? spectaclesInfo.mRightFisheyeToRectifiedLut != null : !spectaclesLut2.equals(spectaclesInfo.mRightFisheyeToRectifiedLut)) {
                return false;
            }
            if (!Arrays.equals(this.mLeftAlignmentComp, spectaclesInfo.mLeftAlignmentComp) || !Arrays.equals(this.mRightAlignmentComp, spectaclesInfo.mRightAlignmentComp)) {
                return false;
            }
            String str = this.mCalibrationPath;
            if (str == null ? spectaclesInfo.mCalibrationPath != null : !str.equals(spectaclesInfo.mCalibrationPath)) {
                return false;
            }
            String str2 = this.mSkyClassifierPath;
            if (str2 == null ? spectaclesInfo.mSkyClassifierPath != null : !str2.equals(spectaclesInfo.mSkyClassifierPath)) {
                return false;
            }
            String str3 = this.mAdjustmentPath;
            if (str3 == null ? spectaclesInfo.mAdjustmentPath != null : !str3.equals(spectaclesInfo.mAdjustmentPath)) {
                return false;
            }
            if (Arrays.equals(this.mLeftExtrinsics, spectaclesInfo.mLeftExtrinsics) && Arrays.equals(this.mRightExtrinsics, spectaclesInfo.mRightExtrinsics) && Arrays.equals(this.mStabilizationData, spectaclesInfo.mStabilizationData) && this.mStereoRenderMode == spectaclesInfo.mStereoRenderMode) {
                return true;
            }
        }
        return false;
    }

    public String getAdjustmentFile() {
        return this.mAdjustmentPath;
    }

    public float getBaselineMillimeters() {
        return this.mBaselineMillimeters;
    }

    public String getCalibrationFilePath() {
        return this.mCalibrationPath;
    }

    public float getFovHorizontal() {
        return this.mFovHorizontal;
    }

    public float getFovVertical() {
        return this.mFovVertical;
    }

    public int getFrameIndex() {
        return this.mFrameIndex;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public boolean getIsPhoto() {
        return this.mIsPhoto;
    }

    public float[] getLeftAlignmentComp() {
        return this.mLeftAlignmentComp;
    }

    public float[] getLeftExtrinsics() {
        return this.mLeftExtrinsics;
    }

    public SpectaclesLut getLeftFisheyeToRectifiedLut() {
        return this.mLeftFisheyeToRectifiedLut;
    }

    public float[] getRightAlignmentComp() {
        return this.mRightAlignmentComp;
    }

    public float[] getRightExtrinsics() {
        return this.mRightExtrinsics;
    }

    public SpectaclesLut getRightFisheyeToRectifiedLut() {
        return this.mRightFisheyeToRectifiedLut;
    }

    public boolean getSingleFrameMode() {
        return this.mSingleFrameMode;
    }

    public String getSkyClassifierPath() {
        return this.mSkyClassifierPath;
    }

    public SpectaclesVersion getSpectaclesVersion() {
        return this.mSpectaclesVersion;
    }

    public float[] getStabilizationData() {
        return this.mStabilizationData;
    }

    public StereoRenderMode getStereoRenderMode() {
        return this.mStereoRenderMode;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int hashCode() {
        int i = (this.mIsPhoto ? 1 : 0) * 31;
        SpectaclesVersion spectaclesVersion = this.mSpectaclesVersion;
        int iHashCode = (((((i + (spectaclesVersion != null ? spectaclesVersion.hashCode() : 0)) * 31) + this.mWidth) * 31) + this.mHeight) * 31;
        float f = this.mFovHorizontal;
        int iFloatToIntBits = (iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.mFovVertical;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        SpectaclesLut spectaclesLut = this.mLeftFisheyeToRectifiedLut;
        int iHashCode2 = (iFloatToIntBits2 + (spectaclesLut != null ? spectaclesLut.hashCode() : 0)) * 31;
        SpectaclesLut spectaclesLut2 = this.mRightFisheyeToRectifiedLut;
        int iHashCode3 = (Arrays.hashCode(this.mRightAlignmentComp) + ((Arrays.hashCode(this.mLeftAlignmentComp) + ((iHashCode2 + (spectaclesLut2 != null ? spectaclesLut2.hashCode() : 0)) * 31)) * 31)) * 31;
        String str = this.mCalibrationPath;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.mSkyClassifierPath;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mAdjustmentPath;
        int iHashCode6 = (Arrays.hashCode(this.mStabilizationData) + ((Arrays.hashCode(this.mRightExtrinsics) + ((Arrays.hashCode(this.mLeftExtrinsics) + ((((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.mSingleFrameMode ? 1 : 0)) * 31) + this.mFrameIndex) * 31)) * 31)) * 31)) * 31;
        StereoRenderMode stereoRenderMode = this.mStereoRenderMode;
        int iHashCode7 = (iHashCode6 + (stereoRenderMode != null ? stereoRenderMode.hashCode() : 0)) * 31;
        float f3 = this.mBaselineMillimeters;
        return iHashCode7 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }

    public SpectaclesInfo(SpectaclesVersion spectaclesVersion, boolean z, int i, int i2, int i3, SpectaclesLut spectaclesLut, float[] fArr, String str, String str2, String str3, boolean z2) {
        this(spectaclesVersion, z, i, i2, 0.0f, 0.0f, i3, i3 == 0 ? spectaclesLut : null, i3 == 1 ? spectaclesLut : null, i3 == 0 ? fArr : null, i3 == 1 ? fArr : null, str, str2, str3, z2, StereoRenderMode.NOT_APPLICABLE, null, null, null, NEWPORT_BASELINE_MM);
    }

    public SpectaclesInfo(SpectaclesVersion spectaclesVersion, boolean z, int i, int i2, float f, float f2, int i3, SpectaclesLut spectaclesLut, SpectaclesLut spectaclesLut2, float[] fArr, float[] fArr2, String str, String str2, String str3, boolean z2, StereoRenderMode stereoRenderMode, float[] fArr3, float[] fArr4, float[] fArr5, float f3) {
        this.mSpectaclesVersion = spectaclesVersion;
        this.mIsPhoto = z;
        this.mWidth = i;
        this.mHeight = i2;
        this.mFovHorizontal = f;
        this.mFovVertical = f2;
        this.mLeftFisheyeToRectifiedLut = spectaclesLut;
        this.mRightFisheyeToRectifiedLut = spectaclesLut2;
        fArr = fArr == null ? IDENTITY_MAT3x3 : fArr;
        this.mLeftAlignmentComp = fArr;
        checkValidArray(fArr, 9, "Left alignment compensation must be a 3x3 matrix stored in column major format");
        fArr2 = fArr2 == null ? IDENTITY_MAT3x3 : fArr2;
        this.mRightAlignmentComp = fArr2;
        checkValidArray(fArr2, 9, "Right alignment compensation must be a 3x3 matrix stored in column major format");
        this.mCalibrationPath = str;
        this.mSkyClassifierPath = str2;
        this.mAdjustmentPath = str3;
        this.mSingleFrameMode = z2;
        this.mFrameIndex = i3;
        this.mStereoRenderMode = stereoRenderMode;
        float[] fArr6 = fArr3 != null ? fArr3 : IDENTITY_MAT4x4;
        this.mLeftExtrinsics = fArr6;
        checkValidArray(fArr6, 16, "Left extrinsics must be a 4x4 matrix stored in column major format");
        float[] fArr7 = fArr4 != null ? fArr4 : IDENTITY_MAT4x4;
        this.mRightExtrinsics = fArr7;
        checkValidArray(fArr7, 16, "Right extrinsics must be a 4x4 matrix stored in column major format");
        float[] fArr8 = fArr5 != null ? fArr5 : IDENTITY_MAT3x3;
        this.mStabilizationData = fArr8;
        checkValidArray(fArr8, 9, "Stabilization data must be a 3x3 matrix stored in column major format");
        this.mBaselineMillimeters = f3;
    }
}
