package com.looksery.sdk.media.decoder;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface VideoDecoderFactory {
    VideoDecoder createVideoDecoder(String str, boolean z);

    void releaseVideoDecoder();
}
