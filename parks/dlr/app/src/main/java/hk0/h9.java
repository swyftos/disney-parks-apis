package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h9 implements ie {
    public final MediaMuxer a;
    public final String b;
    public final pk c;

    public h9(String str, ia iaVar, pk pkVar) throws qi {
        SystemClock.uptimeMillis();
        this.c = pkVar;
        String strB = b(iaVar);
        this.b = strB;
        gc gcVar = gc.CREATE;
        pkVar.b(strB, gcVar);
        this.a = new MediaMuxer(str, 0);
        SystemClock.uptimeMillis();
        pkVar.a(strB, gcVar);
    }

    public static String b(ia iaVar) {
        return "amuxer_" + iaVar.name().toLowerCase(Locale.getDefault());
    }

    public final void D() throws qi {
        this.a.stop();
        pk pkVar = this.c;
        String str = this.b;
        gc gcVar = gc.STOP;
        pkVar.b(str, gcVar);
        pk pkVar2 = this.c;
        String str2 = this.b;
        SystemClock.uptimeMillis();
        pkVar2.a(str2, gcVar);
    }

    public final int a(MediaFormat mediaFormat) {
        return this.a.addTrack(mediaFormat);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.release();
    }

    public final void n() {
        this.a.release();
    }

    public final void q(int i) {
        this.a.setOrientationHint(i);
    }

    public final void u(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        this.a.writeSampleData(i, byteBuffer, bufferInfo);
    }

    public final void w() throws qi {
        SystemClock.uptimeMillis();
        this.c.b(this.b, gc.START);
        this.a.start();
    }
}
