package r6;

import android.net.Uri;
import g8.s;
import h6.l0;
import j7.r;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface f {

    @Deprecated
    public static final f a = new d();

    default f a(s.a aVar) {
        return this;
    }

    default f b(boolean z) {
        return this;
    }

    default f c(int i) {
        return this;
    }

    default androidx.media3.common.a d(androidx.media3.common.a aVar) {
        return aVar;
    }

    g e(Uri uri, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, l0 l0Var, Map<String, List<String>> map, r rVar, k2 k2Var) throws IOException;
}
