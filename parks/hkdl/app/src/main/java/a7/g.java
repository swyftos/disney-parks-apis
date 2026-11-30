package a7;

import b8.s;
import e7.r;
import e7.u0;
import g6.k2;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        u0 d(int i, int i2);
    }

    boolean a(r rVar) throws IOException;

    e7.g b();

    void c(b bVar, long j, long j2);

    androidx.media3.common.a[] e();

    void release();
}
