package M3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SingleRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k<R> implements e, N3.h, j {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final boolean f7567E = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f7568A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f7569B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f7570C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private RuntimeException f7571D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final R3.c f7574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f7575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h<R> f7576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f7577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f7578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.e f7579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f7580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class<R> f7581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final M3.a<?> f7582k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f7583l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f7584m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.bumptech.glide.h f7585n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final N3.i<R> f7586o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<h<R>> f7587p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final O3.e<? super R> f7588q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f7589r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p317y3.c<R> f7590s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.bumptech.glide.load.engine.j.d f7591t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f7592u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile com.bumptech.glide.load.engine.j f7593v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f7594w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f7595x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f7596y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Drawable f7597z;

    /* JADX INFO: compiled from: SingleRequest.java */
    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private k(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, M3.a<?> aVar, int i10, int i11, com.bumptech.glide.h hVar, N3.i<R> iVar, h<R> hVar2, List<h<R>> list, f fVar, com.bumptech.glide.load.engine.j jVar, O3.e<? super R> eVar2, Executor executor) {
        this.f7573b = f7567E ? String.valueOf(super.hashCode()) : null;
        this.f7574c = R3.c.a();
        this.f7575d = obj;
        this.f7578g = context;
        this.f7579h = eVar;
        this.f7580i = obj2;
        this.f7581j = cls;
        this.f7582k = aVar;
        this.f7583l = i10;
        this.f7584m = i11;
        this.f7585n = hVar;
        this.f7586o = iVar;
        this.f7576e = hVar2;
        this.f7587p = list;
        this.f7577f = fVar;
        this.f7593v = jVar;
        this.f7588q = eVar2;
        this.f7589r = executor;
        this.f7594w = a.PENDING;
        if (this.f7571D == null && eVar.g().a(com.bumptech.glide.d.c.class)) {
            this.f7571D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(GlideException glideException, int i10) {
        boolean zD;
        this.f7574c.c();
        synchronized (this.f7575d) {
            try {
                glideException.k(this.f7571D);
                int iH = this.f7579h.h();
                if (iH <= i10) {
                    Log.w("Glide", "Load failed for [" + this.f7580i + "] with dimensions [" + this.f7568A + "x" + this.f7569B + "]", glideException);
                    if (iH <= 4) {
                        glideException.g("Glide");
                    }
                }
                this.f7591t = null;
                this.f7594w = a.FAILED;
                x();
                boolean z10 = true;
                this.f7570C = true;
                try {
                    List<h<R>> list = this.f7587p;
                    if (list != null) {
                        Iterator<h<R>> it = list.iterator();
                        zD = false;
                        while (it.hasNext()) {
                            zD |= it.next().d(glideException, this.f7580i, this.f7586o, t());
                        }
                    } else {
                        zD = false;
                    }
                    h<R> hVar = this.f7576e;
                    if (hVar == null || !hVar.d(glideException, this.f7580i, this.f7586o, t())) {
                        z10 = false;
                    }
                    if (!(zD | z10)) {
                        C();
                    }
                    this.f7570C = false;
                    R3.b.f("GlideRequest", this.f7572a);
                } catch (Throwable th) {
                    this.f7570C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void B(p317y3.c<R> cVar, R r10, p291w3.a aVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean zT = t();
        this.f7594w = a.COMPLETE;
        this.f7590s = cVar;
        if (this.f7579h.h() <= 3) {
            Log.d("Glide", "Finished loading " + r10.getClass().getSimpleName() + " from " + aVar + " for " + this.f7580i + " with size [" + this.f7568A + "x" + this.f7569B + "] in " + Q3.g.a(this.f7592u) + " ms");
        }
        y();
        boolean z13 = true;
        this.f7570C = true;
        try {
            List<h<R>> list = this.f7587p;
            if (list != null) {
                z11 = false;
                for (h<R> hVar : list) {
                    R r11 = r10;
                    p291w3.a aVar2 = aVar;
                    boolean zB = hVar.b(r11, this.f7580i, this.f7586o, aVar2, zT) | z11;
                    if (hVar instanceof c) {
                        z12 = z10;
                        zB |= ((c) hVar).c(r11, this.f7580i, this.f7586o, aVar2, zT, z12);
                    } else {
                        z12 = z10;
                    }
                    aVar = aVar2;
                    z10 = z12;
                    z11 = zB;
                    r10 = r11;
                }
            } else {
                z11 = false;
            }
            R r12 = r10;
            p291w3.a aVar3 = aVar;
            h<R> hVar2 = this.f7576e;
            if (hVar2 == null || !hVar2.b(r12, this.f7580i, this.f7586o, aVar3, zT)) {
                z13 = false;
            }
            if (!(z13 | z11)) {
                this.f7586o.c(r12, this.f7588q.a(aVar3, zT));
            }
            this.f7570C = false;
            R3.b.f("GlideRequest", this.f7572a);
        } catch (Throwable th) {
            this.f7570C = false;
            throw th;
        }
    }

    private void C() {
        if (l()) {
            Drawable drawableR = this.f7580i == null ? r() : null;
            if (drawableR == null) {
                drawableR = q();
            }
            if (drawableR == null) {
                drawableR = s();
            }
            this.f7586o.j(drawableR);
        }
    }

    private void i() {
        if (this.f7570C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean j() {
        f fVar = this.f7577f;
        return fVar == null || fVar.g(this);
    }

    private boolean l() {
        f fVar = this.f7577f;
        return fVar == null || fVar.i(this);
    }

    private boolean n() {
        f fVar = this.f7577f;
        return fVar == null || fVar.j(this);
    }

    private void o() {
        i();
        this.f7574c.c();
        this.f7586o.k(this);
        com.bumptech.glide.load.engine.j.d dVar = this.f7591t;
        if (dVar != null) {
            dVar.a();
            this.f7591t = null;
        }
    }

    private void p(Object obj) {
        List<h<R>> list = this.f7587p;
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
        if (this.f7595x == null) {
            Drawable drawableQ = this.f7582k.q();
            this.f7595x = drawableQ;
            if (drawableQ == null && this.f7582k.p() > 0) {
                this.f7595x = u(this.f7582k.p());
            }
        }
        return this.f7595x;
    }

    private Drawable r() {
        if (this.f7597z == null) {
            Drawable drawableR = this.f7582k.r();
            this.f7597z = drawableR;
            if (drawableR == null && this.f7582k.s() > 0) {
                this.f7597z = u(this.f7582k.s());
            }
        }
        return this.f7597z;
    }

    private Drawable s() {
        if (this.f7596y == null) {
            Drawable drawableX = this.f7582k.x();
            this.f7596y = drawableX;
            if (drawableX == null && this.f7582k.y() > 0) {
                this.f7596y = u(this.f7582k.y());
            }
        }
        return this.f7596y;
    }

    private boolean t() {
        f fVar = this.f7577f;
        return fVar == null || !fVar.b().a();
    }

    private Drawable u(int i10) {
        return G3.b.a(this.f7578g, i10, this.f7582k.E() != null ? this.f7582k.E() : this.f7578g.getTheme());
    }

    private void v(String str) {
        Log.v("GlideRequest", str + " this: " + this.f7573b);
    }

    private static int w(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    private void x() {
        f fVar = this.f7577f;
        if (fVar != null) {
            fVar.c(this);
        }
    }

    private void y() {
        f fVar = this.f7577f;
        if (fVar != null) {
            fVar.e(this);
        }
    }

    public static <R> k<R> z(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, M3.a<?> aVar, int i10, int i11, com.bumptech.glide.h hVar, N3.i<R> iVar, h<R> hVar2, List<h<R>> list, f fVar, com.bumptech.glide.load.engine.j jVar, O3.e<? super R> eVar2, Executor executor) {
        return new k<>(context, eVar, obj, obj2, cls, aVar, i10, i11, hVar, iVar, hVar2, list, fVar, jVar, eVar2, executor);
    }

    @Override // M3.e
    public boolean a() {
        boolean z10;
        synchronized (this.f7575d) {
            z10 = this.f7594w == a.COMPLETE;
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // M3.j
    public void b(p317y3.c<?> cVar, p291w3.a aVar, boolean z10) {
        this.f7574c.c();
        p317y3.c<?> cVar2 = null;
        try {
            synchronized (this.f7575d) {
                try {
                    this.f7591t = null;
                    if (cVar == null) {
                        c(new GlideException("Expected to receive a Resource<R> with an object of " + this.f7581j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = cVar.get();
                    try {
                        if (obj == null || !this.f7581j.isAssignableFrom(obj.getClass())) {
                            this.f7590s = null;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Expected to receive an object of ");
                            sb2.append(this.f7581j);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(cVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            c(new GlideException(sb2.toString()));
                        } else if (n()) {
                            B(cVar, obj, aVar, z10);
                            return;
                        } else {
                            this.f7590s = null;
                            this.f7594w = a.COMPLETE;
                            R3.b.f("GlideRequest", this.f7572a);
                        }
                        this.f7593v.l(cVar);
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
                this.f7593v.l(cVar2);
            }
            throw th3;
        }
    }

    @Override // M3.j
    public void c(GlideException glideException) {
        A(glideException, 5);
    }

    @Override // M3.e
    public void clear() {
        synchronized (this.f7575d) {
            try {
                i();
                this.f7574c.c();
                a aVar = this.f7594w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                o();
                p317y3.c<R> cVar = this.f7590s;
                if (cVar != null) {
                    this.f7590s = null;
                } else {
                    cVar = null;
                }
                if (j()) {
                    this.f7586o.g(s());
                }
                R3.b.f("GlideRequest", this.f7572a);
                this.f7594w = aVar2;
                if (cVar != null) {
                    this.f7593v.l(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public boolean d(e eVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        M3.a<?> aVar;
        com.bumptech.glide.h hVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        M3.a<?> aVar2;
        com.bumptech.glide.h hVar2;
        int size2;
        if (!(eVar instanceof k)) {
            return false;
        }
        synchronized (this.f7575d) {
            try {
                i10 = this.f7583l;
                i11 = this.f7584m;
                obj = this.f7580i;
                cls = this.f7581j;
                aVar = this.f7582k;
                hVar = this.f7585n;
                List<h<R>> list = this.f7587p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        k kVar = (k) eVar;
        synchronized (kVar.f7575d) {
            try {
                i12 = kVar.f7583l;
                i13 = kVar.f7584m;
                obj2 = kVar.f7580i;
                cls2 = kVar.f7581j;
                aVar2 = kVar.f7582k;
                hVar2 = kVar.f7585n;
                List<h<R>> list2 = kVar.f7587p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10 == i12 && i11 == i13 && Q3.l.d(obj, obj2) && cls.equals(cls2) && Q3.l.c(aVar, aVar2) && hVar == hVar2 && size == size2;
    }

    @Override // N3.h
    public void e(int i10, int i11) {
        this.f7574c.c();
        synchronized (this.f7575d) {
            try {
                boolean z10 = f7567E;
                if (z10) {
                    v("Got onSizeReady in " + Q3.g.a(this.f7592u));
                }
                if (this.f7594w != a.WAITING_FOR_SIZE) {
                    return;
                }
                a aVar = a.RUNNING;
                this.f7594w = aVar;
                float fC = this.f7582k.C();
                this.f7568A = w(i10, fC);
                this.f7569B = w(i11, fC);
                if (z10) {
                    v("finished setup for calling load in " + Q3.g.a(this.f7592u));
                }
                this.f7591t = this.f7593v.g(this.f7579h, this.f7580i, this.f7582k.B(), this.f7568A, this.f7569B, this.f7582k.A(), this.f7581j, this.f7585n, this.f7582k.o(), this.f7582k.F(), this.f7582k.Y(), this.f7582k.Q(), this.f7582k.u(), this.f7582k.O(), this.f7582k.J(), this.f7582k.G(), this.f7582k.t(), this, this.f7589r);
                if (this.f7594w != aVar) {
                    this.f7591t = null;
                }
                if (z10) {
                    v("finished onSizeReady in " + Q3.g.a(this.f7592u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public boolean f() {
        boolean z10;
        synchronized (this.f7575d) {
            z10 = this.f7594w == a.CLEARED;
        }
        return z10;
    }

    @Override // M3.j
    public Object g() {
        this.f7574c.c();
        return this.f7575d;
    }

    @Override // M3.e
    public boolean h() {
        boolean z10;
        synchronized (this.f7575d) {
            z10 = this.f7594w == a.COMPLETE;
        }
        return z10;
    }

    @Override // M3.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f7575d) {
            try {
                a aVar = this.f7594w;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // M3.e
    public void k() {
        synchronized (this.f7575d) {
            try {
                i();
                this.f7574c.c();
                this.f7592u = Q3.g.b();
                Object obj = this.f7580i;
                if (obj == null) {
                    if (Q3.l.v(this.f7583l, this.f7584m)) {
                        this.f7568A = this.f7583l;
                        this.f7569B = this.f7584m;
                    }
                    A(new GlideException("Received null model"), r() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f7594w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    b(this.f7590s, p291w3.a.MEMORY_CACHE, false);
                    return;
                }
                p(obj);
                this.f7572a = R3.b.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f7594w = aVar3;
                if (Q3.l.v(this.f7583l, this.f7584m)) {
                    e(this.f7583l, this.f7584m);
                } else {
                    this.f7586o.h(this);
                }
                a aVar4 = this.f7594w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && l()) {
                    this.f7586o.e(s());
                }
                if (f7567E) {
                    v("finished run method in " + Q3.g.a(this.f7592u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M3.e
    public void m() {
        synchronized (this.f7575d) {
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
        synchronized (this.f7575d) {
            obj = this.f7580i;
            cls = this.f7581j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
