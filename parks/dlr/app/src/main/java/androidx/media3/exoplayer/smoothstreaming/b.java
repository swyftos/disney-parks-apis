package androidx.media3.exoplayer.smoothstreaming;

import c7.j;
import e7.r;
import f7.e;
import f7.n;
import g8.s;
import j6.x;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface b extends j {

    public interface a {
        default a a(s.a aVar) {
            return this;
        }

        default a b(boolean z) {
            return this;
        }

        b c(n nVar, a7.a aVar, int i, r rVar, x xVar, e eVar);

        default androidx.media3.common.a d(androidx.media3.common.a aVar) {
            return aVar;
        }
    }

    void b(r rVar);

    void d(a7.a aVar);
}
