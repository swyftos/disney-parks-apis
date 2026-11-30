package com.looksery.sdk.domain;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Deprecated
public class SpectaclesCameraData {
    private double mFocalLength;
    private int mHeight;
    private float[] mLeftCameraExtrinsics;
    private float mPrincipalPointX;
    private float mPrincipalPointY;
    private float[] mRightCameraExtrinsics;
    private int mWidth;

    public SpectaclesCameraData(int i, int i2, double d, float f, float f2, float[] fArr, float[] fArr2) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mFocalLength = d;
        this.mPrincipalPointX = f;
        this.mPrincipalPointY = f2;
        this.mLeftCameraExtrinsics = fArr;
        this.mRightCameraExtrinsics = fArr2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpectaclesCameraData spectaclesCameraData = (SpectaclesCameraData) obj;
        if (this.mWidth == spectaclesCameraData.mWidth && this.mHeight == spectaclesCameraData.mHeight && Double.compare(this.mFocalLength, spectaclesCameraData.mFocalLength) == 0 && Float.compare(this.mPrincipalPointX, spectaclesCameraData.mPrincipalPointX) == 0 && Float.compare(this.mPrincipalPointY, spectaclesCameraData.mPrincipalPointY) == 0 && Arrays.equals(this.mLeftCameraExtrinsics, spectaclesCameraData.mLeftCameraExtrinsics)) {
            return Arrays.equals(this.mRightCameraExtrinsics, spectaclesCameraData.mRightCameraExtrinsics);
        }
        return false;
    }

    public double getFocalLength() {
        return this.mFocalLength;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public float[] getLeftCameraExtrinsics() {
        return this.mLeftCameraExtrinsics;
    }

    public float getPrincipalPointX() {
        return this.mPrincipalPointX;
    }

    public float getPrincipalPointY() {
        return this.mPrincipalPointY;
    }

    public float[] getRightCameraExtrinsics() {
        return this.mRightCameraExtrinsics;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int hashCode() {
        int i = (this.mWidth * 31) + this.mHeight;
        long jDoubleToLongBits = Double.doubleToLongBits(this.mFocalLength);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        float f = this.mPrincipalPointX;
        int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.mPrincipalPointY;
        int iFloatToIntBits2 = f2 != 0.0f ? Float.floatToIntBits(f2) : 0;
        return Arrays.hashCode(this.mRightCameraExtrinsics) + ((Arrays.hashCode(this.mLeftCameraExtrinsics) + ((iFloatToIntBits + iFloatToIntBits2) * 31)) * 31);
    }
}
