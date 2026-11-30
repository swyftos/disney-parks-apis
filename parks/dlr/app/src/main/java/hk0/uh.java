package hk0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface uh {
    int a(long j);

    ByteBuffer a(int i);

    void a();

    void a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i);

    void a(Bundle bundle);

    void b();

    void b(int i);

    ByteBuffer c(int i);

    void c();

    int d(MediaCodec.BufferInfo bufferInfo, long j);

    Surface d();

    void e();

    void e(int i, int i2, long j, int i3);

    MediaFormat f();

    void f(Surface surface);

    void g();

    void g(aa aaVar, Handler handler);

    String getName();
}
