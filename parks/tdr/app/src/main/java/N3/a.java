package N3;

import N3.a;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.q;
import java.util.Map;

/* JADX INFO: compiled from: BaseRequestOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3168a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f3172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f3174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3175h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3180m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f3182o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3183p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f3187t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Resources.Theme f3188u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3189v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3190w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3191x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f3193z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3169b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p126z3.a f3170c = p126z3.a.f21898e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bumptech.glide.h f3171d = com.bumptech.glide.h.NORMAL;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3176i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3177j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3178k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p116x3.e f3179l = Q3.c.c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3181n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p116x3.h f3184q = new p116x3.h();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map<Class<?>, p116x3.l<?>> f3185r = new R3.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Class<?> f3186s = Object.class;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3192y = true;

    private boolean U(int i5) {
        return V(this.f3168a, i5);
    }

    private static boolean V(int i5, int i6) {
        return (i5 & i6) != 0;
    }

    private T g0(com.bumptech.glide.load.resource.bitmap.l lVar, p116x3.l<Bitmap> lVar2) {
        return (T) n0(lVar, lVar2, false);
    }

    private T n0(com.bumptech.glide.load.resource.bitmap.l lVar, p116x3.l<Bitmap> lVar2, boolean z4) {
        T t5 = z4 ? (T) w0(lVar, lVar2) : (T) h0(lVar, lVar2);
        t5.f3192y = true;
        return t5;
    }

    public final Class<?> A() {
        return this.f3186s;
    }

    public T A0(p116x3.l<Bitmap>... lVarArr) {
        if (lVarArr.length > 1) {
            return (T) z0(new p116x3.f(lVarArr), true);
        }
        return lVarArr.length == 1 ? (T) y0(lVarArr[0]) : (T) p0();
    }

    public final p116x3.e B() {
        return this.f3179l;
    }

    public T B0(boolean z4) {
        if (this.f3189v) {
            return (T) clone().B0(z4);
        }
        this.f3193z = z4;
        this.f3168a |= 1048576;
        return (T) p0();
    }

    public final float C() {
        return this.f3169b;
    }

    public final Resources.Theme D() {
        return this.f3188u;
    }

    public final Map<Class<?>, p116x3.l<?>> F() {
        return this.f3185r;
    }

    public final boolean H() {
        return this.f3193z;
    }

    public final boolean I() {
        return this.f3190w;
    }

    protected final boolean J() {
        return this.f3189v;
    }

    public final boolean K() {
        return U(4);
    }

    public final boolean L(a<?> aVar) {
        return Float.compare(aVar.f3169b, this.f3169b) == 0 && this.f3173f == aVar.f3173f && R3.l.e(this.f3172e, aVar.f3172e) && this.f3175h == aVar.f3175h && R3.l.e(this.f3174g, aVar.f3174g) && this.f3183p == aVar.f3183p && R3.l.e(this.f3182o, aVar.f3182o) && this.f3176i == aVar.f3176i && this.f3177j == aVar.f3177j && this.f3178k == aVar.f3178k && this.f3180m == aVar.f3180m && this.f3181n == aVar.f3181n && this.f3190w == aVar.f3190w && this.f3191x == aVar.f3191x && this.f3170c.equals(aVar.f3170c) && this.f3171d == aVar.f3171d && this.f3184q.equals(aVar.f3184q) && this.f3185r.equals(aVar.f3185r) && this.f3186s.equals(aVar.f3186s) && R3.l.e(this.f3179l, aVar.f3179l) && R3.l.e(this.f3188u, aVar.f3188u);
    }

    public final boolean M() {
        return this.f3176i;
    }

    public final boolean N() {
        return U(8);
    }

    boolean S() {
        return this.f3192y;
    }

    public final boolean W() {
        return U(256);
    }

    public final boolean X() {
        return this.f3181n;
    }

    public final boolean Y() {
        return this.f3180m;
    }

    public final boolean Z() {
        return U(2048);
    }

    public final boolean a0() {
        return R3.l.v(this.f3178k, this.f3177j);
    }

    public T b(a<?> aVar) {
        if (this.f3189v) {
            return (T) clone().b(aVar);
        }
        if (V(aVar.f3168a, 2)) {
            this.f3169b = aVar.f3169b;
        }
        if (V(aVar.f3168a, 262144)) {
            this.f3190w = aVar.f3190w;
        }
        if (V(aVar.f3168a, 1048576)) {
            this.f3193z = aVar.f3193z;
        }
        if (V(aVar.f3168a, 4)) {
            this.f3170c = aVar.f3170c;
        }
        if (V(aVar.f3168a, 8)) {
            this.f3171d = aVar.f3171d;
        }
        if (V(aVar.f3168a, 16)) {
            this.f3172e = aVar.f3172e;
            this.f3173f = 0;
            this.f3168a &= -33;
        }
        if (V(aVar.f3168a, 32)) {
            this.f3173f = aVar.f3173f;
            this.f3172e = null;
            this.f3168a &= -17;
        }
        if (V(aVar.f3168a, 64)) {
            this.f3174g = aVar.f3174g;
            this.f3175h = 0;
            this.f3168a &= -129;
        }
        if (V(aVar.f3168a, 128)) {
            this.f3175h = aVar.f3175h;
            this.f3174g = null;
            this.f3168a &= -65;
        }
        if (V(aVar.f3168a, 256)) {
            this.f3176i = aVar.f3176i;
        }
        if (V(aVar.f3168a, 512)) {
            this.f3178k = aVar.f3178k;
            this.f3177j = aVar.f3177j;
        }
        if (V(aVar.f3168a, 1024)) {
            this.f3179l = aVar.f3179l;
        }
        if (V(aVar.f3168a, 4096)) {
            this.f3186s = aVar.f3186s;
        }
        if (V(aVar.f3168a, 8192)) {
            this.f3182o = aVar.f3182o;
            this.f3183p = 0;
            this.f3168a &= -16385;
        }
        if (V(aVar.f3168a, 16384)) {
            this.f3183p = aVar.f3183p;
            this.f3182o = null;
            this.f3168a &= -8193;
        }
        if (V(aVar.f3168a, 32768)) {
            this.f3188u = aVar.f3188u;
        }
        if (V(aVar.f3168a, 65536)) {
            this.f3181n = aVar.f3181n;
        }
        if (V(aVar.f3168a, 131072)) {
            this.f3180m = aVar.f3180m;
        }
        if (V(aVar.f3168a, 2048)) {
            this.f3185r.putAll(aVar.f3185r);
            this.f3192y = aVar.f3192y;
        }
        if (V(aVar.f3168a, 524288)) {
            this.f3191x = aVar.f3191x;
        }
        if (!this.f3181n) {
            this.f3185r.clear();
            int i5 = this.f3168a;
            this.f3180m = false;
            this.f3168a = i5 & (-133121);
            this.f3192y = true;
        }
        this.f3168a |= aVar.f3168a;
        this.f3184q.d(aVar.f3184q);
        return (T) p0();
    }

    public T b0() {
        this.f3187t = true;
        return (T) o0();
    }

    public T c0(boolean z4) {
        if (this.f3189v) {
            return (T) clone().c0(z4);
        }
        this.f3191x = z4;
        this.f3168a |= 524288;
        return (T) p0();
    }

    public T d() {
        if (this.f3187t && !this.f3189v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f3189v = true;
        return (T) b0();
    }

    public T d0() {
        return (T) h0(com.bumptech.glide.load.resource.bitmap.l.f15936e, new com.bumptech.glide.load.resource.bitmap.i());
    }

    public T e() {
        return (T) w0(com.bumptech.glide.load.resource.bitmap.l.f15935d, new com.bumptech.glide.load.resource.bitmap.k());
    }

    public T e0() {
        return (T) g0(com.bumptech.glide.load.resource.bitmap.l.f15935d, new com.bumptech.glide.load.resource.bitmap.j());
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return L((a) obj);
        }
        return false;
    }

    @Override // 
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t5 = (T) super.clone();
            p116x3.h hVar = new p116x3.h();
            t5.f3184q = hVar;
            hVar.d(this.f3184q);
            R3.b bVar = new R3.b();
            t5.f3185r = bVar;
            bVar.putAll(this.f3185r);
            t5.f3187t = false;
            t5.f3189v = false;
            return t5;
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    public T f0() {
        return (T) g0(com.bumptech.glide.load.resource.bitmap.l.f15934c, new q());
    }

    public T g(Class<?> cls) {
        if (this.f3189v) {
            return (T) clone().g(cls);
        }
        this.f3186s = (Class) R3.k.d(cls);
        this.f3168a |= 4096;
        return (T) p0();
    }

    final T h0(com.bumptech.glide.load.resource.bitmap.l lVar, p116x3.l<Bitmap> lVar2) {
        if (this.f3189v) {
            return (T) clone().h0(lVar, lVar2);
        }
        l(lVar);
        return (T) z0(lVar2, false);
    }

    public int hashCode() {
        return R3.l.q(this.f3188u, R3.l.q(this.f3179l, R3.l.q(this.f3186s, R3.l.q(this.f3185r, R3.l.q(this.f3184q, R3.l.q(this.f3171d, R3.l.q(this.f3170c, R3.l.r(this.f3191x, R3.l.r(this.f3190w, R3.l.r(this.f3181n, R3.l.r(this.f3180m, R3.l.p(this.f3178k, R3.l.p(this.f3177j, R3.l.r(this.f3176i, R3.l.q(this.f3182o, R3.l.p(this.f3183p, R3.l.q(this.f3174g, R3.l.p(this.f3175h, R3.l.q(this.f3172e, R3.l.p(this.f3173f, R3.l.m(this.f3169b)))))))))))))))))))));
    }

    public T i0(int i5) {
        return (T) j0(i5, i5);
    }

    public T j(p126z3.a aVar) {
        if (this.f3189v) {
            return (T) clone().j(aVar);
        }
        this.f3170c = (p126z3.a) R3.k.d(aVar);
        this.f3168a |= 4;
        return (T) p0();
    }

    public T j0(int i5, int i6) {
        if (this.f3189v) {
            return (T) clone().j0(i5, i6);
        }
        this.f3178k = i5;
        this.f3177j = i6;
        this.f3168a |= 512;
        return (T) p0();
    }

    public T k0(int i5) {
        if (this.f3189v) {
            return (T) clone().k0(i5);
        }
        this.f3175h = i5;
        int i6 = this.f3168a | 128;
        this.f3174g = null;
        this.f3168a = i6 & (-65);
        return (T) p0();
    }

    public T l(com.bumptech.glide.load.resource.bitmap.l lVar) {
        return (T) q0(com.bumptech.glide.load.resource.bitmap.l.f15939h, R3.k.d(lVar));
    }

    public T l0(com.bumptech.glide.h hVar) {
        if (this.f3189v) {
            return (T) clone().l0(hVar);
        }
        this.f3171d = (com.bumptech.glide.h) R3.k.d(hVar);
        this.f3168a |= 8;
        return (T) p0();
    }

    public T m(int i5) {
        if (this.f3189v) {
            return (T) clone().m(i5);
        }
        this.f3173f = i5;
        int i6 = this.f3168a | 32;
        this.f3172e = null;
        this.f3168a = i6 & (-17);
        return (T) p0();
    }

    T m0(p116x3.g<?> gVar) {
        if (this.f3189v) {
            return (T) clone().m0(gVar);
        }
        this.f3184q.e(gVar);
        return (T) p0();
    }

    public T n(int i5) {
        if (this.f3189v) {
            return (T) clone().n(i5);
        }
        this.f3183p = i5;
        int i6 = this.f3168a | 16384;
        this.f3182o = null;
        this.f3168a = i6 & (-8193);
        return (T) p0();
    }

    public final p126z3.a o() {
        return this.f3170c;
    }

    public final int p() {
        return this.f3173f;
    }

    protected final T p0() {
        if (this.f3187t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) o0();
    }

    public final Drawable q() {
        return this.f3172e;
    }

    public <Y> T q0(p116x3.g<Y> gVar, Y y4) {
        if (this.f3189v) {
            return (T) clone().q0(gVar, y4);
        }
        R3.k.d(gVar);
        R3.k.d(y4);
        this.f3184q.f(gVar, y4);
        return (T) p0();
    }

    public final Drawable r() {
        return this.f3182o;
    }

    public T r0(p116x3.e eVar) {
        if (this.f3189v) {
            return (T) clone().r0(eVar);
        }
        this.f3179l = (p116x3.e) R3.k.d(eVar);
        this.f3168a |= 1024;
        return (T) p0();
    }

    public final int s() {
        return this.f3183p;
    }

    public T s0(float f5) {
        if (this.f3189v) {
            return (T) clone().s0(f5);
        }
        if (f5 < 0.0f || f5 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f3169b = f5;
        this.f3168a |= 2;
        return (T) p0();
    }

    public final boolean t() {
        return this.f3191x;
    }

    public T t0(boolean z4) {
        if (this.f3189v) {
            return (T) clone().t0(true);
        }
        this.f3176i = !z4;
        this.f3168a |= 256;
        return (T) p0();
    }

    public final p116x3.h u() {
        return this.f3184q;
    }

    public T u0(Resources.Theme theme) {
        if (this.f3189v) {
            return (T) clone().u0(theme);
        }
        this.f3188u = theme;
        if (theme != null) {
            this.f3168a |= 32768;
            return (T) q0(H3.f.f1257b, theme);
        }
        this.f3168a &= -32769;
        return (T) m0(H3.f.f1257b);
    }

    public final int v() {
        return this.f3177j;
    }

    public T v0(int i5) {
        return (T) q0(E3.a.f837b, Integer.valueOf(i5));
    }

    public final int w() {
        return this.f3178k;
    }

    final T w0(com.bumptech.glide.load.resource.bitmap.l lVar, p116x3.l<Bitmap> lVar2) {
        if (this.f3189v) {
            return (T) clone().w0(lVar, lVar2);
        }
        l(lVar);
        return (T) y0(lVar2);
    }

    public final Drawable x() {
        return this.f3174g;
    }

    <Y> T x0(Class<Y> cls, p116x3.l<Y> lVar, boolean z4) {
        if (this.f3189v) {
            return (T) clone().x0(cls, lVar, z4);
        }
        R3.k.d(cls);
        R3.k.d(lVar);
        this.f3185r.put(cls, lVar);
        int i5 = this.f3168a;
        this.f3181n = true;
        this.f3168a = 67584 | i5;
        this.f3192y = false;
        if (z4) {
            this.f3168a = i5 | 198656;
            this.f3180m = true;
        }
        return (T) p0();
    }

    public final int y() {
        return this.f3175h;
    }

    public T y0(p116x3.l<Bitmap> lVar) {
        return (T) z0(lVar, true);
    }

    public final com.bumptech.glide.h z() {
        return this.f3171d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    T z0(p116x3.l<Bitmap> lVar, boolean z4) {
        if (this.f3189v) {
            return (T) clone().z0(lVar, z4);
        }
        o oVar = new o(lVar, z4);
        x0(Bitmap.class, lVar, z4);
        x0(Drawable.class, oVar, z4);
        x0(BitmapDrawable.class, oVar.c(), z4);
        x0(J3.c.class, new J3.f(lVar), z4);
        return (T) p0();
    }

    private T o0() {
        return this;
    }
}
