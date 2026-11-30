package s6;

import android.net.Uri;
import b7.l0;
import com.google.common.base.z;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface l {

    public interface a {
        l a(r6.e eVar, f7.k kVar, k kVar2, f7.e eVar2, z<g7.a> zVar);
    }

    public interface b {
        void d();

        boolean e(Uri uri, f7.k.c cVar, boolean z);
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
        void j(f fVar);
    }

    long a();

    void b(b bVar);

    void c(Uri uri, l0.a aVar, e eVar);

    void e(b bVar);

    default void g(Uri uri) {
    }

    void h(Uri uri) throws IOException;

    h i();

    void j(Uri uri);

    boolean k(Uri uri);

    boolean m();

    boolean o(Uri uri, long j);

    void p() throws IOException;

    f q(Uri uri, boolean z);

    void stop();
}
