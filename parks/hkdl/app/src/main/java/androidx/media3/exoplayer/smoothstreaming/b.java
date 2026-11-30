package androidx.media3.exoplayer.smoothstreaming;

import a7.j;
import androidx.media3.exoplayer.trackselection.r;
import androidx.media3.exoplayer.upstream.e;
import androidx.media3.exoplayer.upstream.n;
import b8.s;
import c6.d0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface b extends j {

    public interface a {
        default a a(s.a aVar) {
            return this;
        }

        default a b(boolean z) {
            return this;
        }

        b c(n nVar, x6.a aVar, int i, r rVar, d0 d0Var, e eVar);

        default androidx.media3.common.a d(androidx.media3.common.a aVar) {
            return aVar;
        }
    }

    void b(r rVar);

    void d(x6.a aVar);
}
