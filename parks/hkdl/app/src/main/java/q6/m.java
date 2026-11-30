package q6;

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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

        static b b(Context context) {
            return new j(context);
        }

        m a(a aVar) throws IOException;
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

    void a(Bundle bundle);

    void b(int i, int i2, e6.c cVar, long j, int i3);

    void c(int i, int i2, int i3, long j, int i4);

    void d(List<String> list);

    default boolean e(c cVar) {
        return false;
    }

    void f(int i);

    void flush();

    boolean g();

    default void h(Runnable runnable) {
        runnable.run();
    }

    void i(int i, long j);

    int j(MediaCodec.BufferInfo bufferInfo);

    void k(int i, boolean z);

    void l(d dVar, Handler handler);

    MediaFormat m();

    void n();

    void o(List<String> list);

    ByteBuffer p(int i);

    void q(Surface surface);

    int r();

    void release();

    ByteBuffer s(int i);
}
