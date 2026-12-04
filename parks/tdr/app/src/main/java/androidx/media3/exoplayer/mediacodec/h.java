package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MediaCodecAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface h {

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f10935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f10936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K0.r f10937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Surface f10938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaCrypto f10939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10940f;

        private a(j jVar, MediaFormat mediaFormat, K0.r rVar, Surface surface, MediaCrypto mediaCrypto, int i5) {
            this.f10935a = jVar;
            this.f10936b = mediaFormat;
            this.f10937c = rVar;
            this.f10938d = surface;
            this.f10939e = mediaCrypto;
            this.f10940f = i5;
        }

        public static a a(j jVar, MediaFormat mediaFormat, K0.r rVar, MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, rVar, null, mediaCrypto, 0);
        }

        public static a b(j jVar, MediaFormat mediaFormat, K0.r rVar, Surface surface, MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, rVar, surface, mediaCrypto, 0);
        }
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface b {
        h a(a aVar) throws IOException;
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface d {
        void a(h hVar, long j5, long j6);
    }

    void a();

    void b(int i5, int i6, int i7, long j5, int i8);

    void c(Bundle bundle);

    void d(int i5, int i6, Q0.c cVar, long j5, int i7);

    default boolean e(c cVar) {
        return false;
    }

    void f(d dVar, Handler handler);

    void flush();

    MediaFormat g();

    void h(int i5);

    ByteBuffer i(int i5);

    void j(Surface surface);

    boolean k();

    void l(int i5, long j5);

    int m();

    int n(MediaCodec.BufferInfo bufferInfo);

    void o(int i5, boolean z4);

    ByteBuffer p(int i5);

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface c {
        default void a() {
        }

        default void b() {
        }
    }
}
