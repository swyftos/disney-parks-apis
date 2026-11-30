package androidx.media3.exoplayer.rtsp;

import android.os.Handler;
import e7.m0;
import java.io.IOException;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d implements androidx.media3.exoplayer.upstream.m.e {
    public final int a;
    public final r b;
    private final a c;
    private final e7.s d;
    private final b.a f;
    private b g;
    private e h;
    private e7.k i;
    private volatile boolean j;
    private volatile long l;
    private final Handler e = t0.z();
    private volatile long k = -9223372036854775807L;

    public interface a {
        void a(String str, b bVar);
    }

    public d(int i, r rVar, a aVar, e7.s sVar, b.a aVar2) {
        this.a = i;
        this.b = rVar;
        this.c = aVar;
        this.d = sVar;
        this.f = aVar2;
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void a() throws IOException {
        if (this.j) {
            this.j = false;
        }
        try {
            if (this.g == null) {
                b bVarB = this.f.b(this.a);
                this.g = bVarB;
                final String strG = bVarB.g();
                final b bVar = this.g;
                this.e.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.c.a(strG, bVar);
                    }
                });
                this.i = new e7.k((x5.h) com.google.common.base.p.s(this.g), 0L, -1L);
                e eVar = new e(this.b.a, this.a);
                this.h = eVar;
                eVar.b(this.d);
            }
            while (!this.j) {
                if (this.k != -9223372036854775807L) {
                    ((e) com.google.common.base.p.s(this.h)).a(this.l, this.k);
                    this.k = -9223372036854775807L;
                }
                if (((e) com.google.common.base.p.s(this.h)).c((e7.r) com.google.common.base.p.s(this.i), new m0()) == -1) {
                    break;
                }
            }
            this.j = false;
        } finally {
            if (((b) com.google.common.base.p.s(this.g)).j()) {
                c6.j.a(this.g);
                this.g = null;
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.m.e
    public void c() {
        this.j = true;
    }

    public void d() {
        ((e) com.google.common.base.p.s(this.h)).i();
    }

    public void e(long j, long j2) {
        this.k = j;
        this.l = j2;
    }

    public void f(int i) {
        if (((e) com.google.common.base.p.s(this.h)).h()) {
            return;
        }
        this.h.j(i);
    }

    public void g(long j) {
        if (j == -9223372036854775807L || ((e) com.google.common.base.p.s(this.h)).h()) {
            return;
        }
        this.h.k(j);
    }
}
