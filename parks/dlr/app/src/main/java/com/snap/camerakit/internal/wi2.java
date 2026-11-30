package com.snap.camerakit.internal;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface wi2 {
    int a();

    ByteBuffer a(int i);

    void a(Bundle bundle);

    void b(int i);

    ByteBuffer c(int i);

    void d(int i, long j);

    void e(int i, boolean z);

    void f(Surface surface);

    void flush();

    int g(MediaCodec.BufferInfo bufferInfo);

    MediaFormat getOutputFormat();

    void h(rk0 rk0Var, Handler handler);

    void i(long j, int i, int i2, int i3);

    void j(int i, b54 b54Var, long j);

    void release();
}
