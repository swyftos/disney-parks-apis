package com.looksery.sdk.domain;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class Size {
    private static final int ALIGN = 32;
    private static final int MIN_ENCODER_BUFFER_SIZE = 25600;
    private static final Size OPTIMAL_FOR_PROCESSING = new Size(600, 800);
    public final int height;
    public final int width;

    public Size(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public Size adjustForVideoEncoding() {
        int iCeil = this.width / 16;
        int iCeil2 = this.height / 16;
        int i = iCeil * iCeil2 * 256;
        if (i < MIN_ENCODER_BUFFER_SIZE) {
            double dSqrt = Math.sqrt(25600.0d / ((double) i));
            iCeil = (int) Math.ceil(((double) iCeil) * dSqrt);
            iCeil2 = (int) Math.ceil(((double) iCeil2) * dSqrt);
        }
        return new Size(iCeil * 16, iCeil2 * 16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Size.class == obj.getClass()) {
            Size size = (Size) obj;
            if (this.width == size.width && this.height == size.height) {
                return true;
            }
        }
        return false;
    }

    public Size flipAxes() {
        return new Size(this.height, this.width);
    }

    public float getAspectRatio() {
        return getHeight() / getWidth();
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public Size optimizeForProcessing() {
        Size size = OPTIMAL_FOR_PROCESSING;
        double dSqrt = Math.sqrt((((double) size.width) * ((double) size.height)) / (((double) this.width) * ((double) this.height)));
        if (dSqrt >= 1.0d) {
            return this;
        }
        double d = this.width;
        int i = (((int) (dSqrt * d)) / 32) * 32;
        return new Size(i, (((int) ((((double) i) / d) * ((double) this.height))) / 4) * 4);
    }

    public String toString() {
        return "Size { " + this.width + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + this.height + " }";
    }
}
