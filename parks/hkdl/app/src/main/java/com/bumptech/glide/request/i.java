package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ph.l;
import wg.k;
import wg.q;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class i<R> implements d, mh.h, h {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;
    private int a;
    private final String b;
    private final qh.c c;
    private final Object d;
    private final f<R> e;
    private final e f;
    private final Context g;
    private final com.bumptech.glide.d h;
    private final Object i;
    private final Class<R> j;
    private final com.bumptech.glide.request.a<?> k;
    private final int l;
    private final int m;
    private final com.bumptech.glide.j n;
    private final mh.i<R> o;
    private final List<f<R>> p;
    private final nh.c<? super R> q;
    private final Executor r;
    private v<R> s;
    private k.d t;
    private long u;
    private volatile k v;
    private a w;
    private Drawable x;
    private Drawable y;
    private Drawable z;

    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private i(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i, int i2, com.bumptech.glide.j jVar, mh.i<R> iVar, f<R> fVar, List<f<R>> list, e eVar, k kVar, nh.c<? super R> cVar, Executor executor) {
        this.b = E ? String.valueOf(super.hashCode()) : null;
        this.c = qh.c.a();
        this.d = obj;
        this.g = context;
        this.h = dVar;
        this.i = obj2;
        this.j = cls;
        this.k = aVar;
        this.l = i;
        this.m = i2;
        this.n = jVar;
        this.o = iVar;
        this.e = fVar;
        this.p = list;
        this.f = eVar;
        this.v = kVar;
        this.q = cVar;
        this.r = executor;
        this.w = a.PENDING;
        if (this.D == null && dVar.g().a(com.bumptech.glide.c.C0135c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A() {
        if (k()) {
            Drawable drawableP = this.i == null ? p() : null;
            if (drawableP == null) {
                drawableP = o();
            }
            if (drawableP == null) {
                drawableP = q();
            }
            this.o.onLoadFailed(drawableP);
        }
    }

    private void h() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean j() {
        e eVar = this.f;
        return eVar == null || eVar.j(this);
    }

    private boolean k() {
        e eVar = this.f;
        return eVar == null || eVar.d(this);
    }

    private boolean l() {
        e eVar = this.f;
        return eVar == null || eVar.e(this);
    }

    private void m() {
        h();
        this.c.c();
        this.o.removeCallback(this);
        k.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }

    private void n(Object obj) {
        List<f<R>> list = this.p;
        if (list == null) {
            return;
        }
        for (f<R> fVar : list) {
            if (fVar instanceof c) {
                ((c) fVar).a(obj);
            }
        }
    }

    private Drawable o() {
        if (this.x == null) {
            Drawable drawableO = this.k.o();
            this.x = drawableO;
            if (drawableO == null && this.k.n() > 0) {
                this.x = s(this.k.n());
            }
        }
        return this.x;
    }

    private Drawable p() {
        if (this.z == null) {
            Drawable drawableP = this.k.p();
            this.z = drawableP;
            if (drawableP == null && this.k.r() > 0) {
                this.z = s(this.k.r());
            }
        }
        return this.z;
    }

    private Drawable q() {
        if (this.y == null) {
            Drawable drawableW = this.k.w();
            this.y = drawableW;
            if (drawableW == null && this.k.x() > 0) {
                this.y = s(this.k.x());
            }
        }
        return this.y;
    }

    private boolean r() {
        e eVar = this.f;
        return eVar == null || !eVar.getRoot().b();
    }

    private Drawable s(int i) {
        return fh.b.a(this.g, i, this.k.E() != null ? this.k.E() : this.g.getTheme());
    }

    private void t(String str) {
        LogInstrumentation.v("GlideRequest", str + " this: " + this.b);
    }

    private static int u(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    private void v() {
        e eVar = this.f;
        if (eVar != null) {
            eVar.h(this);
        }
    }

    private void w() {
        e eVar = this.f;
        if (eVar != null) {
            eVar.c(this);
        }
    }

    public static <R> i<R> x(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i, int i2, com.bumptech.glide.j jVar, mh.i<R> iVar, f<R> fVar, List<f<R>> list, e eVar, k kVar, nh.c<? super R> cVar, Executor executor) {
        return new i<>(context, dVar, obj, obj2, cls, aVar, i, i2, jVar, iVar, fVar, list, eVar, kVar, cVar, executor);
    }

    private void y(q qVar, int i) {
        boolean zOnLoadFailed;
        this.c.c();
        synchronized (this.d) {
            try {
                qVar.k(this.D);
                int iH = this.h.h();
                if (iH <= i) {
                    LogInstrumentation.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + "x" + this.B + "]", qVar);
                    if (iH <= 4) {
                        qVar.g("Glide");
                    }
                }
                this.t = null;
                this.w = a.FAILED;
                v();
                boolean z = true;
                this.C = true;
                try {
                    List<f<R>> list = this.p;
                    if (list != null) {
                        Iterator<f<R>> it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= it.next().onLoadFailed(qVar, this.i, this.o, r());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    f<R> fVar = this.e;
                    if (fVar == null || !fVar.onLoadFailed(qVar, this.i, this.o, r())) {
                        z = false;
                    }
                    if (!(zOnLoadFailed | z)) {
                        A();
                    }
                    this.C = false;
                    qh.b.f("GlideRequest", this.a);
                } catch (Throwable th2) {
                    this.C = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private void z(v<R> vVar, R r, ug.a aVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean zR = r();
        this.w = a.COMPLETE;
        this.s = vVar;
        if (this.h.h() <= 3) {
            LogInstrumentation.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + aVar + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + ph.g.a(this.u) + " ms");
        }
        w();
        boolean z4 = true;
        this.C = true;
        try {
            List<f<R>> list = this.p;
            if (list != null) {
                z2 = false;
                for (f<R> fVar : list) {
                    R r2 = r;
                    ug.a aVar2 = aVar;
                    boolean zOnResourceReady = fVar.onResourceReady(r2, this.i, this.o, aVar2, zR) | z2;
                    if (fVar instanceof c) {
                        z3 = z;
                        zOnResourceReady |= ((c) fVar).b(r2, this.i, this.o, aVar2, zR, z3);
                    } else {
                        z3 = z;
                    }
                    aVar = aVar2;
                    z = z3;
                    z2 = zOnResourceReady;
                    r = r2;
                }
            } else {
                z2 = false;
            }
            R r3 = r;
            ug.a aVar3 = aVar;
            f<R> fVar2 = this.e;
            if (fVar2 == null || !fVar2.onResourceReady(r3, this.i, this.o, aVar3, zR)) {
                z4 = false;
            }
            if (!(z4 | z2)) {
                this.o.onResourceReady(r3, this.q.a(aVar3, zR));
            }
            this.C = false;
            qh.b.f("GlideRequest", this.a);
        } catch (Throwable th2) {
            this.C = false;
            throw th2;
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public boolean b() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.h
    public void c(v<?> vVar, ug.a aVar, boolean z) {
        this.c.c();
        v<?> vVar2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.t = null;
                    if (vVar == null) {
                        d(new q("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = vVar.get();
                    try {
                        if (obj == null || !this.j.isAssignableFrom(obj.getClass())) {
                            this.s = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.j);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(vVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            d(new q(sb.toString()));
                        } else if (l()) {
                            z(vVar, obj, aVar, z);
                            return;
                        } else {
                            this.s = null;
                            this.w = a.COMPLETE;
                            qh.b.f("GlideRequest", this.a);
                        }
                        this.v.k(vVar);
                    } catch (Throwable th2) {
                        vVar2 = vVar;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (vVar2 != null) {
                this.v.k(vVar2);
            }
            throw th4;
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.d) {
            try {
                h();
                this.c.c();
                a aVar = this.w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                m();
                v<R> vVar = this.s;
                if (vVar != null) {
                    this.s = null;
                } else {
                    vVar = null;
                }
                if (j()) {
                    this.o.onLoadCleared(q());
                }
                qh.b.f("GlideRequest", this.a);
                this.w = aVar2;
                if (vVar != null) {
                    this.v.k(vVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.h
    public void d(q qVar) {
        y(qVar, 5);
    }

    @Override // mh.h
    public void e(int i, int i2) {
        this.c.c();
        synchronized (this.d) {
            try {
                boolean z = E;
                if (z) {
                    t("Got onSizeReady in " + ph.g.a(this.u));
                }
                if (this.w != a.WAITING_FOR_SIZE) {
                    return;
                }
                a aVar = a.RUNNING;
                this.w = aVar;
                float fD = this.k.D();
                this.A = u(i, fD);
                this.B = u(i2, fD);
                if (z) {
                    t("finished setup for calling load in " + ph.g.a(this.u));
                }
                this.t = this.v.f(this.h, this.i, this.k.C(), this.A, this.B, this.k.z(), this.j, this.n, this.k.m(), this.k.G(), this.k.R(), this.k.N(), this.k.t(), this.k.L(), this.k.I(), this.k.H(), this.k.s(), this, this.r);
                if (this.w != aVar) {
                    this.t = null;
                }
                if (z) {
                    t("finished onSizeReady in " + ph.g.a(this.u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean f() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g(d dVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        com.bumptech.glide.request.a<?> aVar;
        com.bumptech.glide.j jVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        com.bumptech.glide.request.a<?> aVar2;
        com.bumptech.glide.j jVar2;
        int size2;
        if (!(dVar instanceof i)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.l;
                i2 = this.m;
                obj = this.i;
                cls = this.j;
                aVar = this.k;
                jVar = this.n;
                List<f<R>> list = this.p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i iVar = (i) dVar;
        synchronized (iVar.d) {
            try {
                i3 = iVar.l;
                i4 = iVar.m;
                obj2 = iVar.i;
                cls2 = iVar.j;
                aVar2 = iVar.k;
                jVar2 = iVar.n;
                List<f<R>> list2 = iVar.p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return i == i3 && i2 == i4 && l.c(obj, obj2) && cls.equals(cls2) && l.b(aVar, aVar2) && jVar == jVar2 && size == size2;
    }

    @Override // com.bumptech.glide.request.h
    public Object getLock() {
        this.c.c();
        return this.d;
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.d) {
            try {
                h();
                this.c.c();
                this.u = ph.g.b();
                Object obj = this.i;
                if (obj == null) {
                    if (l.u(this.l, this.m)) {
                        this.A = this.l;
                        this.B = this.m;
                    }
                    y(new q("Received null model"), p() == null ? 5 : 3);
                    return;
                }
                a aVar = this.w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    c(this.s, ug.a.MEMORY_CACHE, false);
                    return;
                }
                n(obj);
                this.a = qh.b.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.w = aVar3;
                if (l.u(this.l, this.m)) {
                    e(this.l, this.m);
                } else {
                    this.o.getSize(this);
                }
                a aVar4 = this.w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && k()) {
                    this.o.onLoadStarted(q());
                }
                if (E) {
                    t("finished run method in " + ph.g.a(this.u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            try {
                a aVar = this.w;
                z = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
