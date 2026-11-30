package com.looksery.sdk.domain;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Deprecated
public class SpectaclesSixDofFrame {
    private float mPitch;
    private float mRoll;
    private double mTimestamp;
    private float mTranslationX;
    private float mTranslationY;
    private float mTranslationZ;
    private float mYaw;

    public SpectaclesSixDofFrame(double d, float f, float f2, float f3, float f4, float f5, float f6) {
        this.mTimestamp = d;
        this.mRoll = f;
        this.mPitch = f2;
        this.mYaw = f3;
        this.mTranslationX = f4;
        this.mTranslationY = f5;
        this.mTranslationZ = f6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SpectaclesSixDofFrame spectaclesSixDofFrame = (SpectaclesSixDofFrame) obj;
            if (Double.compare(this.mTimestamp, spectaclesSixDofFrame.mTimestamp) == 0 && Float.compare(this.mRoll, spectaclesSixDofFrame.mRoll) == 0 && Float.compare(this.mPitch, spectaclesSixDofFrame.mPitch) == 0 && Float.compare(this.mYaw, spectaclesSixDofFrame.mYaw) == 0 && Float.compare(this.mTranslationX, spectaclesSixDofFrame.mTranslationX) == 0 && Float.compare(this.mTranslationY, spectaclesSixDofFrame.mTranslationY) == 0 && Float.compare(this.mTranslationZ, spectaclesSixDofFrame.mTranslationZ) == 0) {
                return true;
            }
        }
        return false;
    }

    public float getPitch() {
        return this.mPitch;
    }

    public float getRoll() {
        return this.mRoll;
    }

    public double getTimestamp() {
        return this.mTimestamp;
    }

    public float getTranslationX() {
        return this.mTranslationX;
    }

    public float getTranslationY() {
        return this.mTranslationY;
    }

    public float getTranslationZ() {
        return this.mTranslationZ;
    }

    public float getYaw() {
        return this.mYaw;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.mTimestamp);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        float f = this.mRoll;
        int iFloatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.mPitch;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.mYaw;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
        float f4 = this.mTranslationX;
        int iFloatToIntBits4 = (iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.mTranslationY;
        int iFloatToIntBits5 = (iFloatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f6 = this.mTranslationZ;
        return iFloatToIntBits5 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0);
    }
}
