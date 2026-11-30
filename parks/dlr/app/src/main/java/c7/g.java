package c7;

import g8.s;
import j7.r;
import j7.u0;
import java.io.IOException;
import java.util.List;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
public interface g {

    public interface a {
        default a a(s.a aVar) {
            return this;
        }

        default a b(boolean z) {
            return this;
        }

        default a c(int i) {
            return this;
        }

        default androidx.media3.common.a d(androidx.media3.common.a aVar) {
            return aVar;
        }

        g e(int i, androidx.media3.common.a aVar, boolean z, List<androidx.media3.common.a> list, u0 u0Var, k2 k2Var);
    }

    public interface b {
        u0 track(int i, int i2);
    }

    boolean a(r rVar) throws IOException;

    void b(b bVar, long j, long j2);

    j7.g getChunkIndex();

    androidx.media3.common.a[] getSampleFormats();

    void release();
}
