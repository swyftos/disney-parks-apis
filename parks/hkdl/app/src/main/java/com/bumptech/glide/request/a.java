package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.baidu.mapapi.UIMsg;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.bumptech.glide.request.a;
import dh.l;
import dh.o;
import dh.q;
import java.util.Map;
import ph.k;
import ug.m;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
    private wg.j c = wg.j.e;
    private com.bumptech.glide.j d = com.bumptech.glide.j.NORMAL;
    private boolean i = true;
    private int j = -1;
    private int k = -1;
    private ug.f l = oh.c.c();
    private boolean n = true;
    private ug.i q = new ug.i();
    private Map<Class<?>, m<?>> r = new ph.b();
    private Class<?> s = Object.class;
    private boolean y = true;

    private boolean O(int i) {
        return P(this.a, i);
    }

    private static boolean P(int i, int i2) {
        return (i & i2) != 0;
    }

    private T b0(l lVar, m<Bitmap> mVar) {
        return (T) k0(lVar, mVar, false);
    }

    private T i0(l lVar, m<Bitmap> mVar) {
        return (T) k0(lVar, mVar, true);
    }

    private T k0(l lVar, m<Bitmap> mVar, boolean z) {
        T t = z ? (T) u0(lVar, mVar) : (T) c0(lVar, mVar);
        t.y = true;
        return t;
    }

    private T m0() {
        return this;
    }

    public final ug.f C() {
        return this.l;
    }

    public final float D() {
        return this.b;
    }

    public final Resources.Theme E() {
        return this.u;
    }

    public final Map<Class<?>, m<?>> G() {
        return this.r;
    }

    public final boolean H() {
        return this.z;
    }

    public final boolean I() {
        return this.w;
    }

    protected final boolean J() {
        return this.v;
    }

    public final boolean K(a<?> aVar) {
        return Float.compare(aVar.b, this.b) == 0 && this.f == aVar.f && ph.l.d(this.e, aVar.e) && this.h == aVar.h && ph.l.d(this.g, aVar.g) && this.p == aVar.p && ph.l.d(this.o, aVar.o) && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.m == aVar.m && this.n == aVar.n && this.w == aVar.w && this.x == aVar.x && this.c.equals(aVar.c) && this.d == aVar.d && this.q.equals(aVar.q) && this.r.equals(aVar.r) && this.s.equals(aVar.s) && ph.l.d(this.l, aVar.l) && ph.l.d(this.u, aVar.u);
    }

    public final boolean L() {
        return this.i;
    }

    public final boolean M() {
        return O(8);
    }

    boolean N() {
        return this.y;
    }

    public final boolean Q() {
        return this.n;
    }

    public final boolean R() {
        return this.m;
    }

    public final boolean S() {
        return O(2048);
    }

    public final boolean T() {
        return ph.l.u(this.k, this.j);
    }

    public T U() {
        this.t = true;
        return (T) m0();
    }

    public T V() {
        return (T) c0(l.e, new dh.i());
    }

    public T Y() {
        return (T) b0(l.d, new dh.j());
    }

    public T Z() {
        return (T) b0(l.c, new q());
    }

    public T a(a<?> aVar) {
        if (this.v) {
            return (T) clone().a(aVar);
        }
        if (P(aVar.a, 2)) {
            this.b = aVar.b;
        }
        if (P(aVar.a, 262144)) {
            this.w = aVar.w;
        }
        if (P(aVar.a, BmLocated.ALIGN_TOP)) {
            this.z = aVar.z;
        }
        if (P(aVar.a, 4)) {
            this.c = aVar.c;
        }
        if (P(aVar.a, 8)) {
            this.d = aVar.d;
        }
        if (P(aVar.a, 16)) {
            this.e = aVar.e;
            this.f = 0;
            this.a &= -33;
        }
        if (P(aVar.a, 32)) {
            this.f = aVar.f;
            this.e = null;
            this.a &= -17;
        }
        if (P(aVar.a, 64)) {
            this.g = aVar.g;
            this.h = 0;
            this.a &= -129;
        }
        if (P(aVar.a, BmTrackAnimation.TRACK_MOVE_FORWARD)) {
            this.h = aVar.h;
            this.g = null;
            this.a &= -65;
        }
        if (P(aVar.a, 256)) {
            this.i = aVar.i;
        }
        if (P(aVar.a, 512)) {
            this.k = aVar.k;
            this.j = aVar.j;
        }
        if (P(aVar.a, BmLocated.HALF_TOP)) {
            this.l = aVar.l;
        }
        if (P(aVar.a, 4096)) {
            this.s = aVar.s;
        }
        if (P(aVar.a, BmLocated.HALF_RIGHT)) {
            this.o = aVar.o;
            this.p = 0;
            this.a &= -16385;
        }
        if (P(aVar.a, 16384)) {
            this.p = aVar.p;
            this.o = null;
            this.a &= -8193;
        }
        if (P(aVar.a, 32768)) {
            this.u = aVar.u;
        }
        if (P(aVar.a, 65536)) {
            this.n = aVar.n;
        }
        if (P(aVar.a, UIMsg.m_AppUI.MSG_CLOUD_SEARCH_RETURN_RESULT)) {
            this.m = aVar.m;
        }
        if (P(aVar.a, 2048)) {
            this.r.putAll(aVar.r);
            this.y = aVar.y;
        }
        if (P(aVar.a, 524288)) {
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
        return (T) n0();
    }

    public T b() {
        if (this.t && !this.v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.v = true;
        return (T) U();
    }

    public T c() {
        return (T) u0(l.e, new dh.i());
    }

    final T c0(l lVar, m<Bitmap> mVar) {
        if (this.v) {
            return (T) clone().c0(lVar, mVar);
        }
        h(lVar);
        return (T) x0(mVar, false);
    }

    @Override // 
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            ug.i iVar = new ug.i();
            t.q = iVar;
            iVar.d(this.q);
            androidx.collection.a bVar = new ph.b();
            t.r = bVar;
            bVar.putAll(this.r);
            t.t = false;
            t.v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public T d0(int i, int i2) {
        if (this.v) {
            return (T) clone().d0(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        return (T) n0();
    }

    public T e(Class<?> cls) {
        if (this.v) {
            return (T) clone().e(cls);
        }
        this.s = (Class) k.e(cls);
        this.a |= 4096;
        return (T) n0();
    }

    public T e0(int i) {
        if (this.v) {
            return (T) clone().e0(i);
        }
        this.h = i;
        int i2 = this.a | BmTrackAnimation.TRACK_MOVE_FORWARD;
        this.g = null;
        this.a = i2 & (-65);
        return (T) n0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return K((a) obj);
        }
        return false;
    }

    public T f0(Drawable drawable) {
        if (this.v) {
            return (T) clone().f0(drawable);
        }
        this.g = drawable;
        int i = this.a | 64;
        this.h = 0;
        this.a = i & (-129);
        return (T) n0();
    }

    public T g(wg.j jVar) {
        if (this.v) {
            return (T) clone().g(jVar);
        }
        this.c = (wg.j) k.e(jVar);
        this.a |= 4;
        return (T) n0();
    }

    public T g0(com.bumptech.glide.j jVar) {
        if (this.v) {
            return (T) clone().g0(jVar);
        }
        this.d = (com.bumptech.glide.j) k.e(jVar);
        this.a |= 8;
        return (T) n0();
    }

    public T h(l lVar) {
        return (T) o0(l.h, (l) k.e(lVar));
    }

    T h0(ug.h<?> hVar) {
        if (this.v) {
            return (T) clone().h0(hVar);
        }
        this.q.e(hVar);
        return (T) n0();
    }

    public int hashCode() {
        return ph.l.p(this.u, ph.l.p(this.l, ph.l.p(this.s, ph.l.p(this.r, ph.l.p(this.q, ph.l.p(this.d, ph.l.p(this.c, ph.l.q(this.x, ph.l.q(this.w, ph.l.q(this.n, ph.l.q(this.m, ph.l.o(this.k, ph.l.o(this.j, ph.l.q(this.i, ph.l.p(this.o, ph.l.o(this.p, ph.l.p(this.g, ph.l.o(this.h, ph.l.p(this.e, ph.l.o(this.f, ph.l.l(this.b)))))))))))))))))))));
    }

    public T j(int i) {
        if (this.v) {
            return (T) clone().j(i);
        }
        this.f = i;
        int i2 = this.a | 32;
        this.e = null;
        this.a = i2 & (-17);
        return (T) n0();
    }

    public T k(Drawable drawable) {
        if (this.v) {
            return (T) clone().k(drawable);
        }
        this.e = drawable;
        int i = this.a | 16;
        this.f = 0;
        this.a = i & (-33);
        return (T) n0();
    }

    public T l() {
        return (T) i0(l.c, new q());
    }

    public final wg.j m() {
        return this.c;
    }

    public final int n() {
        return this.f;
    }

    protected final T n0() {
        if (this.t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) m0();
    }

    public final Drawable o() {
        return this.e;
    }

    public <Y> T o0(ug.h<Y> hVar, Y y) {
        if (this.v) {
            return (T) clone().o0(hVar, y);
        }
        k.e(hVar);
        k.e(y);
        this.q.f(hVar, y);
        return (T) n0();
    }

    public final Drawable p() {
        return this.o;
    }

    public T p0(ug.f fVar) {
        if (this.v) {
            return (T) clone().p0(fVar);
        }
        this.l = (ug.f) k.e(fVar);
        this.a |= BmLocated.HALF_TOP;
        return (T) n0();
    }

    public T q0(float f) {
        if (this.v) {
            return (T) clone().q0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.b = f;
        this.a |= 2;
        return (T) n0();
    }

    public final int r() {
        return this.p;
    }

    public T r0(boolean z) {
        if (this.v) {
            return (T) clone().r0(true);
        }
        this.i = !z;
        this.a |= 256;
        return (T) n0();
    }

    public final boolean s() {
        return this.x;
    }

    public T s0(Resources.Theme theme) {
        if (this.v) {
            return (T) clone().s0(theme);
        }
        this.u = theme;
        if (theme != null) {
            this.a |= 32768;
            return (T) o0(fh.e.b, theme);
        }
        this.a &= -32769;
        return (T) h0(fh.e.b);
    }

    public final ug.i t() {
        return this.q;
    }

    public T t0(int i) {
        return (T) o0(bh.a.b, Integer.valueOf(i));
    }

    public final int u() {
        return this.j;
    }

    final T u0(l lVar, m<Bitmap> mVar) {
        if (this.v) {
            return (T) clone().u0(lVar, mVar);
        }
        h(lVar);
        return (T) w0(mVar);
    }

    public final int v() {
        return this.k;
    }

    <Y> T v0(Class<Y> cls, m<Y> mVar, boolean z) {
        if (this.v) {
            return (T) clone().v0(cls, mVar, z);
        }
        k.e(cls);
        k.e(mVar);
        this.r.put(cls, mVar);
        int i = this.a;
        this.n = true;
        this.a = 67584 | i;
        this.y = false;
        if (z) {
            this.a = i | 198656;
            this.m = true;
        }
        return (T) n0();
    }

    public final Drawable w() {
        return this.g;
    }

    public T w0(m<Bitmap> mVar) {
        return (T) x0(mVar, true);
    }

    public final int x() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    T x0(m<Bitmap> mVar, boolean z) {
        if (this.v) {
            return (T) clone().x0(mVar, z);
        }
        o oVar = new o(mVar, z);
        v0(Bitmap.class, mVar, z);
        v0(Drawable.class, oVar, z);
        v0(BitmapDrawable.class, oVar.c(), z);
        v0(hh.c.class, new hh.f(mVar), z);
        return (T) n0();
    }

    public final com.bumptech.glide.j y() {
        return this.d;
    }

    public T y0(m<Bitmap>... mVarArr) {
        if (mVarArr.length > 1) {
            return (T) x0(new ug.g(mVarArr), true);
        }
        return mVarArr.length == 1 ? (T) w0(mVarArr[0]) : (T) n0();
    }

    public final Class<?> z() {
        return this.s;
    }

    public T z0(boolean z) {
        if (this.v) {
            return (T) clone().z0(z);
        }
        this.z = z;
        this.a |= BmLocated.ALIGN_TOP;
        return (T) n0();
    }
}
