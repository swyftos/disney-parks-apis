package androidx.media3.exoplayer.rtsp;

import android.os.Handler;
import h6.q0;
import j7.m0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class d implements f7.m.e {
    public final int a;
    public final r b;
    private final a c;
    private final j7.s d;
    private final b.a f;
    private b g;
    private e h;
    private j7.k i;
    private volatile boolean j;
    private volatile long l;
    private final Handler e = q0.z();
    private volatile long k = -9223372036854775807L;

    public interface a {
        void a(String str, b bVar);
    }

    public d(int i, r rVar, a aVar, j7.s sVar, b.a aVar2) {
        this.a = i;
        this.b = rVar;
        this.c = aVar;
        this.d = sVar;
        this.f = aVar2;
    }

    public void b() {
        ((e) com.google.common.base.s.s(this.h)).h();
    }

    public void c(long j, long j2) {
        this.k = j;
        this.l = j2;
    }

    @Override // f7.m.e
    public void cancelLoad() {
        this.j = true;
    }

    public void d(int i) {
        if (((e) com.google.common.base.s.s(this.h)).g()) {
            return;
        }
        this.h.i(i);
    }

    public void e(long j) {
        if (j == -9223372036854775807L || ((e) com.google.common.base.s.s(this.h)).g()) {
            return;
        }
        this.h.j(j);
    }

    @Override // f7.m.e
    public void load() throws IOException {
        if (this.j) {
            this.j = false;
        }
        try {
            if (this.g == null) {
                b bVarB = this.f.b(this.a);
                this.g = bVarB;
                final String transport = bVarB.getTransport();
                final b bVar = this.g;
                this.e.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.c.a(transport, bVar);
                    }
                });
                this.i = new j7.k((e6.h) com.google.common.base.s.s(this.g), 0L, -1L);
                e eVar = new e(this.b.a, this.a);
                this.h = eVar;
                eVar.b(this.d);
            }
            while (!this.j) {
                if (this.k != -9223372036854775807L) {
                    ((e) com.google.common.base.s.s(this.h)).seek(this.l, this.k);
                    this.k = -9223372036854775807L;
                }
                if (((e) com.google.common.base.s.s(this.h)).e((j7.r) com.google.common.base.s.s(this.i), new m0()) == -1) {
                    break;
                }
            }
            this.j = false;
        } finally {
            if (((b) com.google.common.base.s.s(this.g)).c()) {
                j6.i.a(this.g);
                this.g = null;
            }
        }
    }
}
