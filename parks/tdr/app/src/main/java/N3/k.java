package N3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SingleRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k<R> implements e, O3.h, j {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final boolean f3220E = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f3221A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f3222B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f3223C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private RuntimeException f3224D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S3.c f3227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f3228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h<R> f3229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f3230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f3231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.e f3232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f3233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class<R> f3234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final N3.a<?> f3235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f3236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f3237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.bumptech.glide.h f3238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final O3.i<R> f3239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<h<R>> f3240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final P3.e<? super R> f3241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f3242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p126z3.c<R> f3243s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.bumptech.glide.load.engine.j.d f3244t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f3245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.j f3246v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f3247w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f3248x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f3249y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f3250z;

    /* JADX INFO: compiled from: SingleRequest.java */
    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private k(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, N3.a<?> aVar, int i5, int i6, com.bumptech.glide.h hVar, O3.i<R> iVar, h<R> hVar2, List<h<R>> list, f fVar, com.bumptech.glide.load.engine.j jVar, P3.e<? super R> eVar2, Executor executor) {
        this.f3226b = f3220E ? String.valueOf(super.hashCode()) : null;
        this.f3227c = S3.c.a();
        this.f3228d = obj;
        this.f3231g = context;
        this.f3232h = eVar;
        this.f3233i = obj2;
        this.f3234j = cls;
        this.f3235k = aVar;
        this.f3236l = i5;
        this.f3237m = i6;
        this.f3238n = hVar;
        this.f3239o = iVar;
        this.f3229e = hVar2;
        this.f3240p = list;
        this.f3230f = fVar;
        this.f3246v = jVar;
        this.f3241q = eVar2;
        this.f3242r = executor;
        this.f3247w = a.PENDING;
        if (this.f3224D == null && eVar.g().a(com.bumptech.glide.d.c.class)) {
            this.f3224D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(GlideException glideException, int i5) {
        boolean zK;
        this.f3227c.c();
        synchronized (this.f3228d) {
            try {
                glideException.k(this.f3224D);
                int iH = this.f3232h.h();
                if (iH <= i5) {
                    Log.w("Glide", "Load failed for [" + this.f3233i + "] with dimensions [" + this.f3221A + "x" + this.f3222B + "]", glideException);
                    if (iH <= 4) {
                        glideException.g("Glide");
                    }
                }
                this.f3244t = null;
                this.f3247w = a.FAILED;
                x();
                boolean z4 = true;
                this.f3223C = true;
                try {
                    List<h<R>> list = this.f3240p;
                    if (list != null) {
                        Iterator<h<R>> it = list.iterator();
                        zK = false;
                        while (it.hasNext()) {
                            zK |= it.next().k(glideException, this.f3233i, this.f3239o, t());
                        }
                    } else {
                        zK = false;
                    }
                    h<R> hVar = this.f3229e;
                    if (hVar == null || !hVar.k(glideException, this.f3233i, this.f3239o, t())) {
                        z4 = false;
                    }
                    if (!(zK | z4)) {
                        C();
                    }
                    this.f3223C = false;
                    S3.b.f("GlideRequest", this.f3225a);
                } catch (Throwable th) {
                    this.f3223C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void B(p126z3.c<R> cVar, R r5, p116x3.a aVar, boolean z4) {
        boolean z5;
        boolean z6;
        boolean zT = t();
        this.f3247w = a.COMPLETE;
        this.f3243s = cVar;
        if (this.f3232h.h() <= 3) {
            Log.d("Glide", "Finished loading " + r5.getClass().getSimpleName() + " from " + aVar + " for " + this.f3233i + " with size [" + this.f3221A + "x" + this.f3222B + "] in " + R3.g.a(this.f3245u) + " ms");
        }
        y();
        boolean z7 = true;
        this.f3223C = true;
        try {
            List<h<R>> list = this.f3240p;
            if (list != null) {
                z5 = false;
                for (h<R> hVar : list) {
                    R r6 = r5;
                    p116x3.a aVar2 = aVar;
                    boolean zF = hVar.f(r6, this.f3233i, this.f3239o, aVar2, zT) | z5;
                    if (hVar instanceof c) {
                        z6 = z4;
                        zF |= ((c) hVar).b(r6, this.f3233i, this.f3239o, aVar2, zT, z6);
                    } else {
                        z6 = z4;
                    }
                    aVar = aVar2;
                    z4 = z6;
                    z5 = zF;
                    r5 = r6;
                }
            } else {
                z5 = false;
            }
            R r7 = r5;
            p116x3.a aVar3 = aVar;
            h<R> hVar2 = this.f3229e;
            if (hVar2 == null || !hVar2.f(r7, this.f3233i, this.f3239o, aVar3, zT)) {
                z7 = false;
            }
            if (!(z7 | z5)) {
                this.f3239o.d(r7, this.f3241q.a(aVar3, zT));
            }
            this.f3223C = false;
            S3.b.f("GlideRequest", this.f3225a);
        } catch (Throwable th) {
            this.f3223C = false;
            throw th;
        }
    }

    private void C() {
        if (l()) {
            Drawable drawableR = this.f3233i == null ? r() : null;
            if (drawableR == null) {
                drawableR = q();
            }
            if (drawableR == null) {
                drawableR = s();
            }
            this.f3239o.j(drawableR);
        }
    }

    private void i() {
        if (this.f3223C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean j() {
        f fVar = this.f3230f;
        return fVar == null || fVar.j(this);
    }

    private boolean l() {
        f fVar = this.f3230f;
        return fVar == null || fVar.c(this);
    }

    private boolean n() {
        f fVar = this.f3230f;
        return fVar == null || fVar.f(this);
    }

    private void o() {
        i();
        this.f3227c.c();
        this.f3239o.a(this);
        com.bumptech.glide.load.engine.j.d dVar = this.f3244t;
        if (dVar != null) {
            dVar.a();
            this.f3244t = null;
        }
    }

    private void p(Object obj) {
        List<h<R>> list = this.f3240p;
        if (list == null) {
            return;
        }
        for (h<R> hVar : list) {
            if (hVar instanceof c) {
                ((c) hVar).a(obj);
            }
        }
    }

    private Drawable q() {
        if (this.f3248x == null) {
            Drawable drawableQ = this.f3235k.q();
            this.f3248x = drawableQ;
            if (drawableQ == null && this.f3235k.p() > 0) {
                this.f3248x = u(this.f3235k.p());
            }
        }
        return this.f3248x;
    }

    private Drawable r() {
        if (this.f3250z == null) {
            Drawable drawableR = this.f3235k.r();
            this.f3250z = drawableR;
            if (drawableR == null && this.f3235k.s() > 0) {
                this.f3250z = u(this.f3235k.s());
            }
        }
        return this.f3250z;
    }

    private Drawable s() {
        if (this.f3249y == null) {
            Drawable drawableX = this.f3235k.x();
            this.f3249y = drawableX;
            if (drawableX == null && this.f3235k.y() > 0) {
                this.f3249y = u(this.f3235k.y());
            }
        }
        return this.f3249y;
    }

    private boolean t() {
        f fVar = this.f3230f;
        return fVar == null || !fVar.b().a();
    }

    private Drawable u(int i5) {
        return H3.b.a(this.f3231g, i5, this.f3235k.D() != null ? this.f3235k.D() : this.f3231g.getTheme());
    }

    private void v(String str) {
        Log.v("GlideRequest", str + " this: " + this.f3226b);
    }

    private static int w(int i5, float f5) {
        return i5 == Integer.MIN_VALUE ? i5 : Math.round(f5 * i5);
    }

    private void x() {
        f fVar = this.f3230f;
        if (fVar != null) {
            fVar.d(this);
        }
    }

    private void y() {
        f fVar = this.f3230f;
        if (fVar != null) {
            fVar.i(this);
        }
    }

    public static <R> k<R> z(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, N3.a<?> aVar, int i5, int i6, com.bumptech.glide.h hVar, O3.i<R> iVar, h<R> hVar2, List<h<R>> list, f fVar, com.bumptech.glide.load.engine.j jVar, P3.e<? super R> eVar2, Executor executor) {
        return new k<>(context, eVar, obj, obj2, cls, aVar, i5, i6, hVar, iVar, hVar2, list, fVar, jVar, eVar2, executor);
    }

    @Override // N3.e
    public boolean a() {
        boolean z4;
        synchronized (this.f3228d) {
            z4 = this.f3247w == a.COMPLETE;
        }
        return z4;
    }

    @Override // N3.j
    public void b(GlideException glideException) {
        A(glideException, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // N3.j
    public void c(p126z3.c<?> cVar, p116x3.a aVar, boolean z4) {
        this.f3227c.c();
        p126z3.c<?> cVar2 = null;
        try {
            synchronized (this.f3228d) {
                try {
                    this.f3244t = null;
                    if (cVar == null) {
                        b(new GlideException("Expected to receive a Resource<R> with an object of " + this.f3234j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = cVar.get();
                    try {
                        if (obj == null || !this.f3234j.isAssignableFrom(obj.getClass())) {
                            this.f3243s = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.f3234j);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(cVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            b(new GlideException(sb.toString()));
                        } else if (n()) {
                            B(cVar, obj, aVar, z4);
                            return;
                        } else {
                            this.f3243s = null;
                            this.f3247w = a.COMPLETE;
                            S3.b.f("GlideRequest", this.f3225a);
                        }
                        this.f3246v.l(cVar);
                    } catch (Throwable th) {
                        cVar2 = cVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (cVar2 != null) {
                this.f3246v.l(cVar2);
            }
            throw th3;
        }
    }

    @Override // N3.e
    public void clear() {
        synchronized (this.f3228d) {
            try {
                i();
                this.f3227c.c();
                a aVar = this.f3247w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                o();
                p126z3.c<R> cVar = this.f3243s;
                if (cVar != null) {
                    this.f3243s = null;
                } else {
                    cVar = null;
                }
                if (j()) {
                    this.f3239o.i(s());
                }
                S3.b.f("GlideRequest", this.f3225a);
                this.f3247w = aVar2;
                if (cVar != null) {
                    this.f3246v.l(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O3.h
    public void d(int i5, int i6) {
        this.f3227c.c();
        synchronized (this.f3228d) {
            try {
                boolean z4 = f3220E;
                if (z4) {
                    v("Got onSizeReady in " + R3.g.a(this.f3245u));
                }
                if (this.f3247w != a.WAITING_FOR_SIZE) {
                    return;
                }
                a aVar = a.RUNNING;
                this.f3247w = aVar;
                float fC = this.f3235k.C();
                this.f3221A = w(i5, fC);
                this.f3222B = w(i6, fC);
                if (z4) {
                    v("finished setup for calling load in " + R3.g.a(this.f3245u));
                }
                this.f3244t = this.f3246v.g(this.f3232h, this.f3233i, this.f3235k.B(), this.f3221A, this.f3222B, this.f3235k.A(), this.f3234j, this.f3238n, this.f3235k.o(), this.f3235k.F(), this.f3235k.Y(), this.f3235k.S(), this.f3235k.u(), this.f3235k.M(), this.f3235k.I(), this.f3235k.H(), this.f3235k.t(), this, this.f3242r);
                if (this.f3247w != aVar) {
                    this.f3244t = null;
                }
                if (z4) {
                    v("finished onSizeReady in " + R3.g.a(this.f3245u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.e
    public boolean e() {
        boolean z4;
        synchronized (this.f3228d) {
            z4 = this.f3247w == a.CLEARED;
        }
        return z4;
    }

    @Override // N3.j
    public Object f() {
        this.f3227c.c();
        return this.f3228d;
    }

    @Override // N3.e
    public boolean g() {
        boolean z4;
        synchronized (this.f3228d) {
            z4 = this.f3247w == a.COMPLETE;
        }
        return z4;
    }

    @Override // N3.e
    public boolean h(e eVar) {
        int i5;
        int i6;
        Object obj;
        Class<R> cls;
        N3.a<?> aVar;
        com.bumptech.glide.h hVar;
        int size;
        int i7;
        int i8;
        Object obj2;
        Class<R> cls2;
        N3.a<?> aVar2;
        com.bumptech.glide.h hVar2;
        int size2;
        if (!(eVar instanceof k)) {
            return false;
        }
        synchronized (this.f3228d) {
            try {
                i5 = this.f3236l;
                i6 = this.f3237m;
                obj = this.f3233i;
                cls = this.f3234j;
                aVar = this.f3235k;
                hVar = this.f3238n;
                List<h<R>> list = this.f3240p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        k kVar = (k) eVar;
        synchronized (kVar.f3228d) {
            try {
                i7 = kVar.f3236l;
                i8 = kVar.f3237m;
                obj2 = kVar.f3233i;
                cls2 = kVar.f3234j;
                aVar2 = kVar.f3235k;
                hVar2 = kVar.f3238n;
                List<h<R>> list2 = kVar.f3240p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i5 == i7 && i6 == i8 && R3.l.d(obj, obj2) && cls.equals(cls2) && R3.l.c(aVar, aVar2) && hVar == hVar2 && size == size2;
    }

    @Override // N3.e
    public boolean isRunning() {
        boolean z4;
        synchronized (this.f3228d) {
            try {
                a aVar = this.f3247w;
                z4 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // N3.e
    public void k() {
        synchronized (this.f3228d) {
            try {
                i();
                this.f3227c.c();
                this.f3245u = R3.g.b();
                Object obj = this.f3233i;
                if (obj == null) {
                    if (R3.l.v(this.f3236l, this.f3237m)) {
                        this.f3221A = this.f3236l;
                        this.f3222B = this.f3237m;
                    }
                    A(new GlideException("Received null model"), r() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f3247w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    c(this.f3243s, p116x3.a.MEMORY_CACHE, false);
                    return;
                }
                p(obj);
                this.f3225a = S3.b.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f3247w = aVar3;
                if (R3.l.v(this.f3236l, this.f3237m)) {
                    d(this.f3236l, this.f3237m);
                } else {
                    this.f3239o.c(this);
                }
                a aVar4 = this.f3247w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && l()) {
                    this.f3239o.g(s());
                }
                if (f3220E) {
                    v("finished run method in " + R3.g.a(this.f3245u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N3.e
    public void m() {
        synchronized (this.f3228d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f3228d) {
            obj = this.f3233i;
            cls = this.f3234j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
