package com.looksery.sdk.media.codec;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class InputBufferMetadata {
    final long bufferAvailableTimeNanos;
    final int index;

    public InputBufferMetadata(int i, long j) {
        this.index = i;
        this.bufferAvailableTimeNanos = j;
    }
}
