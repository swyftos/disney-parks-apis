package com.looksery.sdk.media;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface VideoWriter {
    void finish();

    void prepare();

    void release();

    void render(int i, float[] fArr);
}
