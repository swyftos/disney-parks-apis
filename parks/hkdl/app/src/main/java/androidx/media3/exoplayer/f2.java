package androidx.media3.exoplayer;

import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f2 {
    private final b a;
    private final a b;
    private final z5.i c;
    private final x5.d0 d;
    private int e;
    private Object f;
    private Looper g;
    private int h;
    private long i = -9223372036854775807L;
    private boolean j = true;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;

    public interface a {
        void e(f2 f2Var);
    }

    public interface b {
        /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
        void l(int i, Object obj);
    }

    public f2(a aVar, b bVar, x5.d0 d0Var, int i, z5.i iVar, Looper looper) {
        this.b = aVar;
        this.a = bVar;
        this.d = d0Var;
        this.g = looper;
        this.c = iVar;
        this.h = i;
    }

    public boolean a() {
        return this.j;
    }

    public Looper b() {
        return this.g;
    }

    public int c() {
        return this.h;
    }

    public Object d() {
        return this.f;
    }

    public long e() {
        return this.i;
    }

    public b f() {
        return this.a;
    }

    public x5.d0 g() {
        return this.d;
    }

    public int h() {
        return this.e;
    }

    public synchronized boolean i() {
        return this.n;
    }

    public synchronized void j(boolean z) {
        this.l = z | this.l;
        this.m = true;
        notifyAll();
    }

    public f2 k() {
        com.google.common.base.p.y(!this.k);
        if (this.i == -9223372036854775807L) {
            com.google.common.base.p.d(this.j);
        }
        this.k = true;
        this.b.e(this);
        return this;
    }

    public f2 l(Object obj) {
        com.google.common.base.p.y(!this.k);
        this.f = obj;
        return this;
    }

    public f2 m(int i) {
        com.google.common.base.p.y(!this.k);
        this.e = i;
        return this;
    }
}
