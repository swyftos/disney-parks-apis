package m6;

import android.net.Uri;
import b8.s;
import e7.r;
import g6.k2;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import z5.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    g e(Uri uri, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, o0 o0Var, Map<String, List<String>> map, r rVar, k2 k2Var) throws IOException;
}
