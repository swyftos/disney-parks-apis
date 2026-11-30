package o6;

import android.net.Uri;
import com.google.common.base.w;
import java.io.IOException;
import z6.l0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface l {

    public interface a {
        l a(m6.e eVar, androidx.media3.exoplayer.upstream.k kVar, k kVar2, androidx.media3.exoplayer.upstream.e eVar2, w<androidx.media3.exoplayer.util.b> wVar);
    }

    public interface b {
        void a();

        boolean d(Uri uri, androidx.media3.exoplayer.upstream.k.c cVar, boolean z);
    }

    public static final class c extends IOException {
        public final Uri a;

        public c(Uri uri) {
            this.a = uri;
        }
    }

    public static final class d extends IOException {
        public final Uri a;

        public d(Uri uri) {
            this.a = uri;
        }
    }

    public interface e {
        void e(f fVar);
    }

    long a();

    void b(b bVar);

    void c(Uri uri, l0.a aVar, e eVar);

    default void d(Uri uri) {
    }

    void e(Uri uri) throws IOException;

    h f();

    void g(Uri uri);

    void h(b bVar);

    boolean j(Uri uri);

    boolean k();

    boolean l(Uri uri, long j);

    void m() throws IOException;

    f n(Uri uri, boolean z);

    void stop();
}
