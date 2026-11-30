package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.bumptech.glide.request.a;
import gh.m;
import gh.p;
import gh.r;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private int a;
    private Drawable e;
    private int f;
    private Drawable g;
    private int h;
    private boolean m;
    private Drawable o;
    private int p;
    private boolean t;
    private Resources.Theme u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean z;
    private float b = 1.0f;
    private zg.j c = zg.j.e;
    private com.bumptech.glide.g d = com.bumptech.glide.g.NORMAL;
    private boolean i = true;
    private int j = -1;
    private int k = -1;
    private xg.f l = rh.c.c();
    private boolean n = true;
    private xg.h q = new xg.h();
    private Map<Class<?>, xg.l<?>> r = new sh.b();
    private Class<?> s = Object.class;
    private boolean y = true;

    private boolean L(int i) {
        return M(this.a, i);
    }

    private static boolean M(int i, int i2) {
        return (i & i2) != 0;
    }

    private T V(m mVar, xg.l<Bitmap> lVar) {
        return (T) b0(mVar, lVar, false);
    }

    private T a0(m mVar, xg.l<Bitmap> lVar) {
        return (T) b0(mVar, lVar, true);
    }

    private T b0(m mVar, xg.l<Bitmap> lVar, boolean z) {
        T t = z ? (T) l0(mVar, lVar) : (T) W(mVar, lVar);
        t.y = true;
        return t;
    }

    private T d0() {
        return this;
    }

    public final float A() {
        return this.b;
    }

    public final Resources.Theme B() {
        return this.u;
    }

    public final Map<Class<?>, xg.l<?>> C() {
        return this.r;
    }

    public final boolean E() {
        return this.z;
    }

    public final boolean F() {
        return this.w;
    }

    protected final boolean G() {
        return this.v;
    }

    public final boolean I() {
        return this.i;
    }

    public final boolean J() {
        return L(8);
    }

    boolean K() {
        return this.y;
    }

    public final boolean N() {
        return this.n;
    }

    public final boolean O() {
        return this.m;
    }

    public final boolean P() {
        return L(RecyclerView.n.FLAG_MOVED);
    }

    public final boolean Q() {
        return sh.l.t(this.k, this.j);
    }

    public T R() {
        this.t = true;
        return (T) d0();
    }

    public T S() {
        return (T) W(m.e, new gh.i());
    }

    public T T() {
        return (T) V(m.d, new gh.j());
    }

    public T U() {
        return (T) V(m.c, new r());
    }

    final T W(m mVar, xg.l<Bitmap> lVar) {
        if (this.v) {
            return (T) e().W(mVar, lVar);
        }
        h(mVar);
        return (T) q0(lVar, false);
    }

    public T X(int i, int i2) {
        if (this.v) {
            return (T) e().X(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        return (T) e0();
    }

    public T Y(int i) {
        if (this.v) {
            return (T) e().Y(i);
        }
        this.h = i;
        int i2 = this.a | 128;
        this.g = null;
        this.a = i2 & (-65);
        return (T) e0();
    }

    public T Z(com.bumptech.glide.g gVar) {
        if (this.v) {
            return (T) e().Z(gVar);
        }
        this.d = (com.bumptech.glide.g) sh.k.d(gVar);
        this.a |= 8;
        return (T) e0();
    }

    public T a(a<?> aVar) {
        if (this.v) {
            return (T) e().a(aVar);
        }
        if (M(aVar.a, 2)) {
            this.b = aVar.b;
        }
        if (M(aVar.a, 262144)) {
            this.w = aVar.w;
        }
        if (M(aVar.a, 1048576)) {
            this.z = aVar.z;
        }
        if (M(aVar.a, 4)) {
            this.c = aVar.c;
        }
        if (M(aVar.a, 8)) {
            this.d = aVar.d;
        }
        if (M(aVar.a, 16)) {
            this.e = aVar.e;
            this.f = 0;
            this.a &= -33;
        }
        if (M(aVar.a, 32)) {
            this.f = aVar.f;
            this.e = null;
            this.a &= -17;
        }
        if (M(aVar.a, 64)) {
            this.g = aVar.g;
            this.h = 0;
            this.a &= -129;
        }
        if (M(aVar.a, 128)) {
            this.h = aVar.h;
            this.g = null;
            this.a &= -65;
        }
        if (M(aVar.a, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE)) {
            this.i = aVar.i;
        }
        if (M(aVar.a, 512)) {
            this.k = aVar.k;
            this.j = aVar.j;
        }
        if (M(aVar.a, 1024)) {
            this.l = aVar.l;
        }
        if (M(aVar.a, RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT)) {
            this.s = aVar.s;
        }
        if (M(aVar.a, 8192)) {
            this.o = aVar.o;
            this.p = 0;
            this.a &= -16385;
        }
        if (M(aVar.a, 16384)) {
            this.p = aVar.p;
            this.o = null;
            this.a &= -8193;
        }
        if (M(aVar.a, 32768)) {
            this.u = aVar.u;
        }
        if (M(aVar.a, 65536)) {
            this.n = aVar.n;
        }
        if (M(aVar.a, 131072)) {
            this.m = aVar.m;
        }
        if (M(aVar.a, RecyclerView.n.FLAG_MOVED)) {
            this.r.putAll(aVar.r);
            this.y = aVar.y;
        }
        if (M(aVar.a, 524288)) {
            this.x = aVar.x;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.a;
            this.m = false;
            this.a = i & (-133121);
            this.y = true;
        }
        this.a |= aVar.a;
        this.q.d(aVar.q);
        return (T) e0();
    }

    public T b() {
        if (this.t && !this.v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.v = true;
        return (T) R();
    }

    public T c() {
        return (T) l0(m.e, new gh.i());
    }

    public T d() {
        return (T) l0(m.d, new gh.k());
    }

    @Override // 
    public T e() {
        try {
            T t = (T) super.clone();
            xg.h hVar = new xg.h();
            t.q = hVar;
            hVar.d(this.q);
            androidx.collection.a bVar = new sh.b();
            t.r = bVar;
            bVar.putAll(this.r);
            t.t = false;
            t.v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    protected final T e0() {
        if (this.t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) d0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Float.compare(aVar.b, this.b) == 0 && this.f == aVar.f && sh.l.d(this.e, aVar.e) && this.h == aVar.h && sh.l.d(this.g, aVar.g) && this.p == aVar.p && sh.l.d(this.o, aVar.o) && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.m == aVar.m && this.n == aVar.n && this.w == aVar.w && this.x == aVar.x && this.c.equals(aVar.c) && this.d == aVar.d && this.q.equals(aVar.q) && this.r.equals(aVar.r) && this.s.equals(aVar.s) && sh.l.d(this.l, aVar.l) && sh.l.d(this.u, aVar.u)) {
                return true;
            }
        }
        return false;
    }

    public T f(Class<?> cls) {
        if (this.v) {
            return (T) e().f(cls);
        }
        this.s = (Class) sh.k.d(cls);
        this.a |= RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
        return (T) e0();
    }

    public <Y> T f0(xg.g<Y> gVar, Y y) {
        if (this.v) {
            return (T) e().f0(gVar, y);
        }
        sh.k.d(gVar);
        sh.k.d(y);
        this.q.e(gVar, y);
        return (T) e0();
    }

    public T g(zg.j jVar) {
        if (this.v) {
            return (T) e().g(jVar);
        }
        this.c = (zg.j) sh.k.d(jVar);
        this.a |= 4;
        return (T) e0();
    }

    public T g0(xg.f fVar) {
        if (this.v) {
            return (T) e().g0(fVar);
        }
        this.l = (xg.f) sh.k.d(fVar);
        this.a |= 1024;
        return (T) e0();
    }

    public T h(m mVar) {
        return (T) f0(m.h, sh.k.d(mVar));
    }

    public T h0(float f) {
        if (this.v) {
            return (T) e().h0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.b = f;
        this.a |= 2;
        return (T) e0();
    }

    public int hashCode() {
        return sh.l.o(this.u, sh.l.o(this.l, sh.l.o(this.s, sh.l.o(this.r, sh.l.o(this.q, sh.l.o(this.d, sh.l.o(this.c, sh.l.p(this.x, sh.l.p(this.w, sh.l.p(this.n, sh.l.p(this.m, sh.l.n(this.k, sh.l.n(this.j, sh.l.p(this.i, sh.l.o(this.o, sh.l.n(this.p, sh.l.o(this.g, sh.l.n(this.h, sh.l.o(this.e, sh.l.n(this.f, sh.l.l(this.b)))))))))))))))))))));
    }

    public T i(int i) {
        if (this.v) {
            return (T) e().i(i);
        }
        this.f = i;
        int i2 = this.a | 32;
        this.e = null;
        this.a = i2 & (-17);
        return (T) e0();
    }

    public T i0(boolean z) {
        if (this.v) {
            return (T) e().i0(true);
        }
        this.i = !z;
        this.a |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        return (T) e0();
    }

    public T j() {
        return (T) a0(m.c, new r());
    }

    public T j0(int i) {
        return (T) f0(eh.a.b, Integer.valueOf(i));
    }

    public final zg.j k() {
        return this.c;
    }

    public final int l() {
        return this.f;
    }

    final T l0(m mVar, xg.l<Bitmap> lVar) {
        if (this.v) {
            return (T) e().l0(mVar, lVar);
        }
        h(mVar);
        return (T) p0(lVar);
    }

    <Y> T m0(Class<Y> cls, xg.l<Y> lVar, boolean z) {
        if (this.v) {
            return (T) e().m0(cls, lVar, z);
        }
        sh.k.d(cls);
        sh.k.d(lVar);
        this.r.put(cls, lVar);
        int i = this.a;
        this.n = true;
        this.a = 67584 | i;
        this.y = false;
        if (z) {
            this.a = i | 198656;
            this.m = true;
        }
        return (T) e0();
    }

    public final Drawable n() {
        return this.e;
    }

    public final Drawable o() {
        return this.o;
    }

    public final int p() {
        return this.p;
    }

    public T p0(xg.l<Bitmap> lVar) {
        return (T) q0(lVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    T q0(xg.l<Bitmap> lVar, boolean z) {
        if (this.v) {
            return (T) e().q0(lVar, z);
        }
        p pVar = new p(lVar, z);
        m0(Bitmap.class, lVar, z);
        m0(Drawable.class, pVar, z);
        m0(BitmapDrawable.class, pVar.c(), z);
        m0(kh.c.class, new kh.f(lVar), z);
        return (T) e0();
    }

    public final boolean r() {
        return this.x;
    }

    public T r0(boolean z) {
        if (this.v) {
            return (T) e().r0(z);
        }
        this.z = z;
        this.a |= 1048576;
        return (T) e0();
    }

    public final xg.h s() {
        return this.q;
    }

    public final int t() {
        return this.j;
    }

    public final int u() {
        return this.k;
    }

    public final Drawable v() {
        return this.g;
    }

    public final int w() {
        return this.h;
    }

    public final com.bumptech.glide.g x() {
        return this.d;
    }

    public final Class<?> y() {
        return this.s;
    }

    public final xg.f z() {
        return this.l;
    }
}
