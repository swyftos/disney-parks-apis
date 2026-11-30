package androidx.media3.exoplayer;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f2 {
    private final b a;
    private final a b;
    private final h6.g c;
    private final e6.d0 d;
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
        void b(f2 f2Var);
    }

    public interface b {
        void handleMessage(int i, Object obj) throws m;
    }

    public f2(a aVar, b bVar, e6.d0 d0Var, int i, h6.g gVar, Looper looper) {
        this.b = aVar;
        this.a = bVar;
        this.d = d0Var;
        this.g = looper;
        this.c = gVar;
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

    public e6.d0 g() {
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
        com.google.common.base.s.y(!this.k);
        if (this.i == -9223372036854775807L) {
            com.google.common.base.s.d(this.j);
        }
        this.k = true;
        this.b.b(this);
        return this;
    }

    public f2 l(Object obj) {
        com.google.common.base.s.y(!this.k);
        this.f = obj;
        return this;
    }

    public f2 m(int i) {
        com.google.common.base.s.y(!this.k);
        this.e = i;
        return this;
    }
}
