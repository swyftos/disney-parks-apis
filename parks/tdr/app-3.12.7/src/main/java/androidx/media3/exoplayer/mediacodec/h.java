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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface h {

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f20287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f20288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final J0.r f20289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Surface f20290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaCrypto f20291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f20292f;

        private a(j jVar, MediaFormat mediaFormat, J0.r rVar, Surface surface, MediaCrypto mediaCrypto, int i10) {
            this.f20287a = jVar;
            this.f20288b = mediaFormat;
            this.f20289c = rVar;
            this.f20290d = surface;
            this.f20291e = mediaCrypto;
            this.f20292f = i10;
        }

        public static a a(j jVar, MediaFormat mediaFormat, J0.r rVar, MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, rVar, null, mediaCrypto, 0);
        }

        public static a b(j jVar, MediaFormat mediaFormat, J0.r rVar, Surface surface, MediaCrypto mediaCrypto) {
            return new a(jVar, mediaFormat, rVar, surface, mediaCrypto, 0);
        }
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface b {
        h a(a aVar) throws IOException;
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface d {
        void a(h hVar, long j10, long j11);
    }

    void a();

    void b(int i10, int i11, int i12, long j10, int i13);

    void c(Bundle bundle);

    void d(int i10, int i11, P0.c cVar, long j10, int i12);

    default boolean e(c cVar) {
        return false;
    }

    void f(d dVar, Handler handler);

    void flush();

    MediaFormat g();

    void h(int i10);

    ByteBuffer i(int i10);

    void j(Surface surface);

    boolean k();

    void l(int i10, long j10);

    int m();

    int n(MediaCodec.BufferInfo bufferInfo);

    void o(int i10, boolean z10);

    ByteBuffer p(int i10);

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface c {
        default void a() {
        }

        default void b() {
        }
    }
}
