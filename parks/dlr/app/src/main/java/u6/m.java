package u6;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface m {

    public static final class a {
        public final p a;
        public final MediaFormat b;
        public final androidx.media3.common.a c;
        public final Surface d;
        public final MediaCrypto e;
        public final k f;

        private a(p pVar, MediaFormat mediaFormat, androidx.media3.common.a aVar, Surface surface, MediaCrypto mediaCrypto, k kVar) {
            this.a = pVar;
            this.b = mediaFormat;
            this.c = aVar;
            this.d = surface;
            this.e = mediaCrypto;
            this.f = kVar;
        }

        public static a a(p pVar, MediaFormat mediaFormat, androidx.media3.common.a aVar, MediaCrypto mediaCrypto, k kVar) {
            return new a(pVar, mediaFormat, aVar, null, mediaCrypto, kVar);
        }

        public static a b(p pVar, MediaFormat mediaFormat, androidx.media3.common.a aVar, Surface surface, MediaCrypto mediaCrypto) {
            return new a(pVar, mediaFormat, aVar, surface, mediaCrypto, null);
        }
    }

    public interface b {

        @Deprecated
        public static final b a = new j();

        static b a(Context context) {
            return new j(context);
        }

        m b(a aVar) throws IOException;
    }

    public interface c {
        default void a() {
        }

        default void b() {
        }
    }

    public interface d {
        void a(m mVar, long j, long j2);
    }

    void a(int i, int i2, k6.c cVar, long j, int i3);

    void b(List<String> list);

    default void c(Runnable runnable) {
        runnable.run();
    }

    void d();

    int dequeueInputBufferIndex();

    int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo);

    void e(List<String> list);

    void f(d dVar, Handler handler);

    void flush();

    default boolean g(c cVar) {
        return false;
    }

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    boolean needsReconfiguration();

    void queueInputBuffer(int i, int i2, int i3, long j, int i4);

    void release();

    void releaseOutputBuffer(int i, long j);

    void releaseOutputBuffer(int i, boolean z);

    void setOutputSurface(Surface surface);

    void setParameters(Bundle bundle);

    void setVideoScalingMode(int i);
}
