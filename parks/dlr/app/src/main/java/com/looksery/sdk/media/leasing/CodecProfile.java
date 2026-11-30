package com.looksery.sdk.media.leasing;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class CodecProfile {
    public final CodecType codecType;
    public final int height;
    public final int width;

    public enum CodecType {
        VIDEO_DECODER
    }

    public CodecProfile(CodecType codecType, int i, int i2) {
        this.codecType = codecType;
        this.width = i;
        this.height = i2;
    }
}
