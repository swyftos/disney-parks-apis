package f7;

import android.net.Uri;
import h6.n0;

/* JADX INFO: loaded from: classes13.dex */
public final class f {
    private static final com.google.common.base.l a = com.google.common.base.l.k(",");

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
        return (!uri.isHierarchical() || uri.getQueryParameter("CMCD") == null) ? uri : n0.e(uri, "CMCD");
    }

    public j6.j a(j6.j jVar) {
        throw null;
    }
}
