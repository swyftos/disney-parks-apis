package com.looksery.sdk.media.codec;

import android.media.MediaCodec;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class OutputBufferMetadata {
    final long bufferAvailableTimeNanos;
    final MediaCodec.BufferInfo bufferInfo;
    final int index;

    public OutputBufferMetadata(int i, long j, MediaCodec.BufferInfo bufferInfo) {
        this.index = i;
        this.bufferAvailableTimeNanos = j;
        this.bufferInfo = bufferInfo;
    }
}
