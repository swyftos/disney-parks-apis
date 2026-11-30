package com.looksery.sdk.media.decoder;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoDecoderFactory {
    VideoDecoder createVideoDecoder(String str, boolean z);

    void releaseVideoDecoder();
}
