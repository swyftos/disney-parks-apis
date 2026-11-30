package c7;

import android.media.MediaFormat;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import x5.m0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e implements l0 {
    private final u a;
    private final v b;
    private final y c;
    private final Queue<l0.b> d;
    private Surface e;
    private androidx.media3.common.a f;
    private long g;
    private l0.a h;
    private Executor i;
    private t j;

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements y.a {
        private androidx.media3.common.a a;

        private b() {
        }

        @Override // c7.y.a
        public void a(long j, long j2, boolean z) {
            if (z && e.this.e != null) {
                e.this.i.execute(new Runnable() { // from class: c7.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        e.this.h.a();
                    }
                });
            }
            androidx.media3.common.a aVarP = this.a;
            if (aVarP == null) {
                aVarP = new androidx.media3.common.a.b().P();
            }
            e.this.j.onVideoFrameAboutToBeRendered(j2, j, aVarP, null);
            ((l0.b) e.this.d.remove()).b(j);
        }

        @Override // c7.y.a
        public void b() {
            e.this.i.execute(new Runnable() { // from class: c7.g
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.h.c();
                }
            });
            ((l0.b) e.this.d.remove()).a();
        }

        @Override // c7.y.a
        public void onVideoSizeChanged(final m0 m0Var) {
            this.a = new androidx.media3.common.a.b().F0(m0Var.a).h0(m0Var.b).y0("video/raw").P();
            e.this.i.execute(new Runnable() { // from class: c7.h
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.h.onVideoSizeChanged(m0Var);
                }
            });
        }
    }

    public e(u uVar, v vVar, z5.i iVar) {
        this.a = uVar;
        this.b = vVar;
        uVar.m(iVar);
        this.c = new y(new b(), uVar, vVar);
        this.d = new ArrayDeque();
        this.f = new androidx.media3.common.a.b().P();
        this.g = -9223372036854775807L;
        this.h = l0.a.a;
        this.i = new Executor() { // from class: c7.b
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                e.a(runnable);
            }
        };
        this.j = new t() { // from class: c7.c
            @Override // c7.t
            public final void onVideoFrameAboutToBeRendered(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
                e.x(j, j2, aVar, mediaFormat);
            }
        };
    }

    public static /* synthetic */ void a(Runnable runnable) {
    }

    public static /* synthetic */ void x(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
    }

    @Override // c7.l0
    public void b() {
        throw new UnsupportedOperationException();
    }

    @Override // c7.l0
    public void d(long j, long j2) throws l0.c {
        try {
            this.c.j(j, j2);
        } catch (androidx.media3.exoplayer.m e) {
            throw new l0.c(e, this.f);
        }
    }

    @Override // c7.l0
    public void e(t tVar) {
        this.j = tVar;
    }

    @Override // c7.l0
    public void f() {
        this.c.l();
    }

    @Override // c7.l0
    public void g(l0.a aVar, Executor executor) {
        this.h = aVar;
        this.i = executor;
    }

    @Override // c7.l0
    public boolean h(androidx.media3.common.a aVar) {
        return true;
    }

    @Override // c7.l0
    public void i() {
        this.a.a();
    }

    @Override // c7.l0
    public boolean isEnded() {
        return this.c.d();
    }

    @Override // c7.l0
    public boolean isInitialized() {
        return true;
    }

    @Override // c7.l0
    public Surface j() {
        return (Surface) com.google.common.base.p.s(this.e);
    }

    @Override // c7.l0
    public void k() {
        this.b.d();
        this.a.i();
    }

    @Override // c7.l0
    public void l() {
        this.b.d();
        this.a.h();
    }

    @Override // c7.l0
    public void m(int i) {
        this.a.l(i);
    }

    @Override // c7.l0
    public void n(int i, androidx.media3.common.a aVar, long j, int i2, List<Object> list) {
        com.google.common.base.p.y(list.isEmpty());
        int i3 = aVar.v;
        androidx.media3.common.a aVar2 = this.f;
        if (i3 != aVar2.v || aVar.w != aVar2.w) {
            this.c.i(i3, aVar.w);
        }
        float f = aVar.z;
        if (f != this.f.z) {
            this.a.n(f);
        }
        this.f = aVar;
        if (j != this.g) {
            this.c.h(i2, j);
            this.g = j;
        }
    }

    @Override // c7.l0
    public void o(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // c7.l0
    public void p(List<Object> list) {
        throw new UnsupportedOperationException();
    }

    @Override // c7.l0
    public boolean q(boolean z) {
        return this.a.d(z);
    }

    @Override // c7.l0
    public void r(Surface surface, z5.h0 h0Var) {
        this.e = surface;
        this.a.o(surface);
    }

    @Override // c7.l0
    public void release() {
    }

    @Override // c7.l0
    public void s(float f) {
        this.a.p(f);
    }

    @Override // c7.l0
    public void t() {
        this.e = null;
        this.a.o(null);
    }

    @Override // c7.l0
    public void u(boolean z) {
        if (z) {
            this.a.k();
        }
        this.b.d();
        this.c.b();
        this.d.clear();
    }

    @Override // c7.l0
    public void v(boolean z) {
        this.a.e(z);
    }

    @Override // c7.l0
    public boolean w(long j, l0.b bVar) {
        this.d.add(bVar);
        this.c.g(j);
        this.i.execute(new Runnable() { // from class: c7.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h.b();
            }
        });
        return true;
    }
}
