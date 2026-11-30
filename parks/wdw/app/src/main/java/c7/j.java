package c7;

import androidx.media3.exoplayer.k1;
import java.io.IOException;
import java.util.List;
import l6.f0;

/* JADX INFO: loaded from: classes13.dex */
public interface j {
    long a(long j, f0 f0Var);

    boolean e(long j, f fVar, List<? extends n> list);

    void f(f fVar);

    void g(k1 k1Var, long j, List<? extends n> list, h hVar);

    int getPreferredQueueSize(long j, List<? extends n> list);

    boolean h(f fVar, boolean z, f7.k.c cVar, f7.k kVar);

    void maybeThrowError() throws IOException;

    void release();
}
