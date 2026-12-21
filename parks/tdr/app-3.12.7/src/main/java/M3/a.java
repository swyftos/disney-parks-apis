package M3;

import M3.a;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.q;
import java.util.Map;

/* JADX INFO: compiled from: BaseRequestOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7515a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f7519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f7521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7522h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7527m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f7529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7530p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f7534t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Resources.Theme f7535u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f7536v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f7537w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f7538x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f7540z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f7516b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p317y3.a f7517c = p317y3.a.f60917e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bumptech.glide.h f7518d = com.bumptech.glide.h.NORMAL;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7523i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f7524j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f7525k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p291w3.e f7526l = P3.c.c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7528n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p291w3.h f7531q = new p291w3.h();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map<Class<?>, p291w3.l<?>> f7532r = new Q3.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Class<?> f7533s = Object.class;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f7539y = true;

    private boolean U(int i10) {
        return V(this.f7515a, i10);
    }

    private static boolean V(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    private T g0(com.bumptech.glide.load.resource.bitmap.l lVar, p291w3.l<Bitmap> lVar2) {
        return (T) n0(lVar, lVar2, false);
    }

    private T n0(com.bumptech.glide.load.resource.bitmap.l lVar, p291w3.l<Bitmap> lVar2, boolean z10) {
        T t10 = z10 ? (T) w0(lVar, lVar2) : (T) h0(lVar, lVar2);
        t10.f7539y = true;
        return t10;
    }

    public final Class<?> A() {
        return this.f7533s;
    }

    public T A0(p291w3.l<Bitmap>... lVarArr) {
        if (lVarArr.length > 1) {
            return (T) z0(new p291w3.f(lVarArr), true);
        }
        return lVarArr.length == 1 ? (T) y0(lVarArr[0]) : (T) p0();
    }

    public final p291w3.e B() {
        return this.f7526l;
    }

    public T B0(boolean z10) {
        if (this.f7536v) {
            return (T) clone().B0(z10);
        }
        this.f7540z = z10;
        this.f7515a |= 1048576;
        return (T) p0();
    }

    public final float C() {
        return this.f7516b;
    }

    public final Resources.Theme E() {
        return this.f7535u;
    }

    public final Map<Class<?>, p291w3.l<?>> F() {
        return this.f7532r;
    }

    public final boolean G() {
        return this.f7540z;
    }

    public final boolean J() {
        return this.f7537w;
    }

    protected final boolean L() {
        return this.f7536v;
    }

    public final boolean M() {
        return U(4);
    }

    public final boolean N(a<?> aVar) {
        return Float.compare(aVar.f7516b, this.f7516b) == 0 && this.f7520f == aVar.f7520f && Q3.l.e(this.f7519e, aVar.f7519e) && this.f7522h == aVar.f7522h && Q3.l.e(this.f7521g, aVar.f7521g) && this.f7530p == aVar.f7530p && Q3.l.e(this.f7529o, aVar.f7529o) && this.f7523i == aVar.f7523i && this.f7524j == aVar.f7524j && this.f7525k == aVar.f7525k && this.f7527m == aVar.f7527m && this.f7528n == aVar.f7528n && this.f7537w == aVar.f7537w && this.f7538x == aVar.f7538x && this.f7517c.equals(aVar.f7517c) && this.f7518d == aVar.f7518d && this.f7531q.equals(aVar.f7531q) && this.f7532r.equals(aVar.f7532r) && this.f7533s.equals(aVar.f7533s) && Q3.l.e(this.f7526l, aVar.f7526l) && Q3.l.e(this.f7535u, aVar.f7535u);
    }

    public final boolean O() {
        return this.f7523i;
    }

    public final boolean P() {
        return U(8);
    }

    boolean Q() {
        return this.f7539y;
    }

    public final boolean W() {
        return U(256);
    }

    public final boolean X() {
        return this.f7528n;
    }

    public final boolean Y() {
        return this.f7527m;
    }

    public final boolean Z() {
        return U(2048);
    }

    public final boolean a0() {
        return Q3.l.v(this.f7525k, this.f7524j);
    }

    public T b(a<?> aVar) {
        if (this.f7536v) {
            return (T) clone().b(aVar);
        }
        if (V(aVar.f7515a, 2)) {
            this.f7516b = aVar.f7516b;
        }
        if (V(aVar.f7515a, 262144)) {
            this.f7537w = aVar.f7537w;
        }
        if (V(aVar.f7515a, 1048576)) {
            this.f7540z = aVar.f7540z;
        }
        if (V(aVar.f7515a, 4)) {
            this.f7517c = aVar.f7517c;
        }
        if (V(aVar.f7515a, 8)) {
            this.f7518d = aVar.f7518d;
        }
        if (V(aVar.f7515a, 16)) {
            this.f7519e = aVar.f7519e;
            this.f7520f = 0;
            this.f7515a &= -33;
        }
        if (V(aVar.f7515a, 32)) {
            this.f7520f = aVar.f7520f;
            this.f7519e = null;
            this.f7515a &= -17;
        }
        if (V(aVar.f7515a, 64)) {
            this.f7521g = aVar.f7521g;
            this.f7522h = 0;
            this.f7515a &= -129;
        }
        if (V(aVar.f7515a, 128)) {
            this.f7522h = aVar.f7522h;
            this.f7521g = null;
            this.f7515a &= -65;
        }
        if (V(aVar.f7515a, 256)) {
            this.f7523i = aVar.f7523i;
        }
        if (V(aVar.f7515a, 512)) {
            this.f7525k = aVar.f7525k;
            this.f7524j = aVar.f7524j;
        }
        if (V(aVar.f7515a, 1024)) {
            this.f7526l = aVar.f7526l;
        }
        if (V(aVar.f7515a, 4096)) {
            this.f7533s = aVar.f7533s;
        }
        if (V(aVar.f7515a, 8192)) {
            this.f7529o = aVar.f7529o;
            this.f7530p = 0;
            this.f7515a &= -16385;
        }
        if (V(aVar.f7515a, 16384)) {
            this.f7530p = aVar.f7530p;
            this.f7529o = null;
            this.f7515a &= -8193;
        }
        if (V(aVar.f7515a, 32768)) {
            this.f7535u = aVar.f7535u;
        }
        if (V(aVar.f7515a, 65536)) {
            this.f7528n = aVar.f7528n;
        }
        if (V(aVar.f7515a, 131072)) {
            this.f7527m = aVar.f7527m;
        }
        if (V(aVar.f7515a, 2048)) {
            this.f7532r.putAll(aVar.f7532r);
            this.f7539y = aVar.f7539y;
        }
        if (V(aVar.f7515a, 524288)) {
            this.f7538x = aVar.f7538x;
        }
        if (!this.f7528n) {
            this.f7532r.clear();
            int i10 = this.f7515a;
            this.f7527m = false;
            this.f7515a = i10 & (-133121);
            this.f7539y = true;
        }
        this.f7515a |= aVar.f7515a;
        this.f7531q.d(aVar.f7531q);
        return (T) p0();
    }

    public T b0() {
        this.f7534t = true;
        return (T) o0();
    }

    public T c0(boolean z10) {
        if (this.f7536v) {
            return (T) clone().c0(z10);
        }
        this.f7538x = z10;
        this.f7515a |= 524288;
        return (T) p0();
    }

    public T d() {
        if (this.f7534t && !this.f7536v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f7536v = true;
        return (T) b0();
    }

    public T d0() {
        return (T) h0(com.bumptech.glide.load.resource.bitmap.l.f25414e, new com.bumptech.glide.load.resource.bitmap.i());
    }

    public T e() {
        return (T) w0(com.bumptech.glide.load.resource.bitmap.l.f25413d, new com.bumptech.glide.load.resource.bitmap.k());
    }

    public T e0() {
        return (T) g0(com.bumptech.glide.load.resource.bitmap.l.f25413d, new com.bumptech.glide.load.resource.bitmap.j());
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return N((a) obj);
        }
        return false;
    }

    @Override // 
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t10 = (T) super.clone();
            p291w3.h hVar = new p291w3.h();
            t10.f7531q = hVar;
            hVar.d(this.f7531q);
            Q3.b bVar = new Q3.b();
            t10.f7532r = bVar;
            bVar.putAll(this.f7532r);
            t10.f7534t = false;
            t10.f7536v = false;
            return t10;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public T f0() {
        return (T) g0(com.bumptech.glide.load.resource.bitmap.l.f25412c, new q());
    }

    public T g(Class<?> cls) {
        if (this.f7536v) {
            return (T) clone().g(cls);
        }
        this.f7533s = (Class) Q3.k.d(cls);
        this.f7515a |= 4096;
        return (T) p0();
    }

    final T h0(com.bumptech.glide.load.resource.bitmap.l lVar, p291w3.l<Bitmap> lVar2) {
        if (this.f7536v) {
            return (T) clone().h0(lVar, lVar2);
        }
        l(lVar);
        return (T) z0(lVar2, false);
    }

    public int hashCode() {
        return Q3.l.q(this.f7535u, Q3.l.q(this.f7526l, Q3.l.q(this.f7533s, Q3.l.q(this.f7532r, Q3.l.q(this.f7531q, Q3.l.q(this.f7518d, Q3.l.q(this.f7517c, Q3.l.r(this.f7538x, Q3.l.r(this.f7537w, Q3.l.r(this.f7528n, Q3.l.r(this.f7527m, Q3.l.p(this.f7525k, Q3.l.p(this.f7524j, Q3.l.r(this.f7523i, Q3.l.q(this.f7529o, Q3.l.p(this.f7530p, Q3.l.q(this.f7521g, Q3.l.p(this.f7522h, Q3.l.q(this.f7519e, Q3.l.p(this.f7520f, Q3.l.m(this.f7516b)))))))))))))))))))));
    }

    public T i0(int i10) {
        return (T) j0(i10, i10);
    }

    public T j(p317y3.a aVar) {
        if (this.f7536v) {
            return (T) clone().j(aVar);
        }
        this.f7517c = (p317y3.a) Q3.k.d(aVar);
        this.f7515a |= 4;
        return (T) p0();
    }

    public T j0(int i10, int i11) {
        if (this.f7536v) {
            return (T) clone().j0(i10, i11);
        }
        this.f7525k = i10;
        this.f7524j = i11;
        this.f7515a |= 512;
        return (T) p0();
    }

    public T k0(int i10) {
        if (this.f7536v) {
            return (T) clone().k0(i10);
        }
        this.f7522h = i10;
        int i11 = this.f7515a | 128;
        this.f7521g = null;
        this.f7515a = i11 & (-65);
        return (T) p0();
    }

    public T l(com.bumptech.glide.load.resource.bitmap.l lVar) {
        return (T) q0(com.bumptech.glide.load.resource.bitmap.l.f25417h, Q3.k.d(lVar));
    }

    public T l0(com.bumptech.glide.h hVar) {
        if (this.f7536v) {
            return (T) clone().l0(hVar);
        }
        this.f7518d = (com.bumptech.glide.h) Q3.k.d(hVar);
        this.f7515a |= 8;
        return (T) p0();
    }

    public T m(int i10) {
        if (this.f7536v) {
            return (T) clone().m(i10);
        }
        this.f7520f = i10;
        int i11 = this.f7515a | 32;
        this.f7519e = null;
        this.f7515a = i11 & (-17);
        return (T) p0();
    }

    T m0(p291w3.g<?> gVar) {
        if (this.f7536v) {
            return (T) clone().m0(gVar);
        }
        this.f7531q.e(gVar);
        return (T) p0();
    }

    public T n(int i10) {
        if (this.f7536v) {
            return (T) clone().n(i10);
        }
        this.f7530p = i10;
        int i11 = this.f7515a | 16384;
        this.f7529o = null;
        this.f7515a = i11 & (-8193);
        return (T) p0();
    }

    public final p317y3.a o() {
        return this.f7517c;
    }

    public final int p() {
        return this.f7520f;
    }

    protected final T p0() {
        if (this.f7534t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) o0();
    }

    public final Drawable q() {
        return this.f7519e;
    }

    public <Y> T q0(p291w3.g<Y> gVar, Y y10) {
        if (this.f7536v) {
            return (T) clone().q0(gVar, y10);
        }
        Q3.k.d(gVar);
        Q3.k.d(y10);
        this.f7531q.f(gVar, y10);
        return (T) p0();
    }

    public final Drawable r() {
        return this.f7529o;
    }

    public T r0(p291w3.e eVar) {
        if (this.f7536v) {
            return (T) clone().r0(eVar);
        }
        this.f7526l = (p291w3.e) Q3.k.d(eVar);
        this.f7515a |= 1024;
        return (T) p0();
    }

    public final int s() {
        return this.f7530p;
    }

    public T s0(float f10) {
        if (this.f7536v) {
            return (T) clone().s0(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f7516b = f10;
        this.f7515a |= 2;
        return (T) p0();
    }

    public final boolean t() {
        return this.f7538x;
    }

    public T t0(boolean z10) {
        if (this.f7536v) {
            return (T) clone().t0(true);
        }
        this.f7523i = !z10;
        this.f7515a |= 256;
        return (T) p0();
    }

    public final p291w3.h u() {
        return this.f7531q;
    }

    public T u0(Resources.Theme theme) {
        if (this.f7536v) {
            return (T) clone().u0(theme);
        }
        this.f7535u = theme;
        if (theme != null) {
            this.f7515a |= 32768;
            return (T) q0(G3.f.f2321b, theme);
        }
        this.f7515a &= -32769;
        return (T) m0(G3.f.f2321b);
    }

    public final int v() {
        return this.f7524j;
    }

    public T v0(int i10) {
        return (T) q0(D3.a.f1473b, Integer.valueOf(i10));
    }

    public final int w() {
        return this.f7525k;
    }

    final T w0(com.bumptech.glide.load.resource.bitmap.l lVar, p291w3.l<Bitmap> lVar2) {
        if (this.f7536v) {
            return (T) clone().w0(lVar, lVar2);
        }
        l(lVar);
        return (T) y0(lVar2);
    }

    public final Drawable x() {
        return this.f7521g;
    }

    <Y> T x0(Class<Y> cls, p291w3.l<Y> lVar, boolean z10) {
        if (this.f7536v) {
            return (T) clone().x0(cls, lVar, z10);
        }
        Q3.k.d(cls);
        Q3.k.d(lVar);
        this.f7532r.put(cls, lVar);
        int i10 = this.f7515a;
        this.f7528n = true;
        this.f7515a = 67584 | i10;
        this.f7539y = false;
        if (z10) {
            this.f7515a = i10 | 198656;
            this.f7527m = true;
        }
        return (T) p0();
    }

    public final int y() {
        return this.f7522h;
    }

    public T y0(p291w3.l<Bitmap> lVar) {
        return (T) z0(lVar, true);
    }

    public final com.bumptech.glide.h z() {
        return this.f7518d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    T z0(p291w3.l<Bitmap> lVar, boolean z10) {
        if (this.f7536v) {
            return (T) clone().z0(lVar, z10);
        }
        o oVar = new o(lVar, z10);
        x0(Bitmap.class, lVar, z10);
        x0(Drawable.class, oVar, z10);
        x0(BitmapDrawable.class, oVar.c(), z10);
        x0(I3.c.class, new I3.f(lVar), z10);
        return (T) p0();
    }

    private T o0() {
        return this;
    }
}
