package am0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes31.dex */
public interface uh {
    int a(long j);

    ByteBuffer a(int i);

    void a();

    void a(Bundle bundle);

    void b();

    ByteBuffer c(int i);

    void c();

    Surface d();

    void e();

    void e(int i);

    MediaFormat f();

    void f(Surface surface);

    void g();

    void g(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i);

    String getName();

    int h(MediaCodec.BufferInfo bufferInfo, long j);

    void i(int i, int i2, long j, int i3);

    void j(aa aaVar, Handler handler);
}
