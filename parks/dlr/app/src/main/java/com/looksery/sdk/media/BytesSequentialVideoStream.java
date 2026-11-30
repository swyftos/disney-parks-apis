package com.looksery.sdk.media;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface BytesSequentialVideoStream extends SequentialVideoStream, Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int colorFormat();

    int[] cropRect();

    String getCodecName();

    int getCurrentFrame();

    int getPlayCount();

    long getPresentationTimeNanos();

    int height();

    boolean isOpen();

    void prepare(boolean z);

    ByteBuffer read();

    void restart();

    int slideHeight();

    void stepByCount(int i);

    int stride();

    int width();
}
