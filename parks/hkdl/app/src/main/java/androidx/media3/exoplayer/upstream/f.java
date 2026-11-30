package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import z5.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f {
    private static final com.google.common.base.i a = com.google.common.base.i.i(",");

    public static final class a {
        public f a() {
            throw null;
        }

        public a b(long j) {
            throw null;
        }

        public a c(String str) {
            throw null;
        }

        public a d(String str) {
            throw null;
        }

        public a e(String str) {
            throw null;
        }
    }

    public static Uri b(Uri uri) {
        return (!uri.isHierarchical() || uri.getQueryParameter("CMCD") == null) ? uri : q0.e(uri, "CMCD");
    }

    public c6.k a(c6.k kVar) {
        throw null;
    }
}
