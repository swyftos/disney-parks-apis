package com.looksery.sdk.media;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoWriter {
    void finish();

    void prepare();

    void release();

    void render(int i, float[] fArr);
}
