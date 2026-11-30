package androidx.media3.exoplayer.dash;

import a7.j;
import androidx.media3.exoplayer.trackselection.r;
import androidx.media3.exoplayer.upstream.n;
import b8.s;
import c6.d0;
import g6.k2;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface a extends j {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.dash.a$a, reason: collision with other inner class name */
    public interface InterfaceC0016a {
        default InterfaceC0016a a(s.a aVar) {
            return this;
        }

        default InterfaceC0016a b(boolean z) {
            return this;
        }

        default InterfaceC0016a c(int i) {
            return this;
        }

        default androidx.media3.common.a d(androidx.media3.common.a aVar) {
            return aVar;
        }

        a e(n nVar, j6.c cVar, i6.b bVar, int i, int[] iArr, r rVar, int i2, long j, boolean z, List<androidx.media3.common.a> list, f.c cVar2, d0 d0Var, k2 k2Var, androidx.media3.exoplayer.upstream.e eVar);
    }

    void b(r rVar);

    void f(j6.c cVar, int i);
}
