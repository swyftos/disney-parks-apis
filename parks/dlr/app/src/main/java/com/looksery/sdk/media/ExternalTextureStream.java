package com.looksery.sdk.media;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface ExternalTextureStream {
    int getHeight();

    int getWidth();

    int nextExternalTextureFrame(float[] fArr);

    void release();

    boolean usesOESExternalTexture();
}
