package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import zg.q;
import zg.v;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class k<R> implements e, ph.i, j {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;
    private int a;
    private final String b;
    private final th.c c;
    private final Object d;
    private final h<R> e;
    private final f f;
    private final Context g;
    private final com.bumptech.glide.d h;
    private final Object i;
    private final Class<R> j;
    private final com.bumptech.glide.request.a<?> k;
    private final int l;
    private final int m;
    private final com.bumptech.glide.g n;
    private final ph.j<R> o;
    private final List<h<R>> p;
    private final qh.e<? super R> q;
    private final Executor r;
    private v<R> s;
    private zg.k.d t;
    private long u;
    private volatile zg.k v;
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

    private k(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i, int i2, com.bumptech.glide.g gVar, ph.j<R> jVar, h<R> hVar, List<h<R>> list, f fVar, zg.k kVar, qh.e<? super R> eVar, Executor executor) {
        this.b = E ? String.valueOf(super.hashCode()) : null;
        this.c = th.c.a();
        this.d = obj;
        this.g = context;
        this.h = dVar;
        this.i = obj2;
        this.j = cls;
        this.k = aVar;
        this.l = i;
        this.m = i2;
        this.n = gVar;
        this.o = jVar;
        this.e = hVar;
        this.p = list;
        this.f = fVar;
        this.v = kVar;
        this.q = eVar;
        this.r = executor;
        this.w = a.PENDING;
        if (this.D == null && dVar.g().a(com.bumptech.glide.c.d.class)) {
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
        f fVar = this.f;
        return fVar == null || fVar.j(this);
    }

    private boolean k() {
        f fVar = this.f;
        return fVar == null || fVar.d(this);
    }

    private boolean l() {
        f fVar = this.f;
        return fVar == null || fVar.e(this);
    }

    private void m() {
        h();
        this.c.c();
        this.o.removeCallback(this);
        zg.k.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }

    private void n(Object obj) {
        List<h<R>> list = this.p;
        if (list == null) {
            return;
        }
        for (h<R> hVar : list) {
            if (hVar instanceof c) {
                ((c) hVar).a(obj);
            }
        }
    }

    private Drawable o() {
        if (this.x == null) {
            Drawable drawableN = this.k.n();
            this.x = drawableN;
            if (drawableN == null && this.k.m() > 0) {
                this.x = s(this.k.m());
            }
        }
        return this.x;
    }

    private Drawable p() {
        if (this.z == null) {
            Drawable drawableO = this.k.o();
            this.z = drawableO;
            if (drawableO == null && this.k.p() > 0) {
                this.z = s(this.k.p());
            }
        }
        return this.z;
    }

    private Drawable q() {
        if (this.y == null) {
            Drawable drawableV = this.k.v();
            this.y = drawableV;
            if (drawableV == null && this.k.w() > 0) {
                this.y = s(this.k.w());
            }
        }
        return this.y;
    }

    private boolean r() {
        f fVar = this.f;
        return fVar == null || !fVar.getRoot().b();
    }

    private Drawable s(int i) {
        return ih.b.a(this.h, i, this.k.B() != null ? this.k.B() : this.g.getTheme());
    }

    private void t(String str) {
        LogInstrumentation.v("GlideRequest", str + " this: " + this.b);
    }

    private static int u(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    private void v() {
        f fVar = this.f;
        if (fVar != null) {
            fVar.h(this);
        }
    }

    private void w() {
        f fVar = this.f;
        if (fVar != null) {
            fVar.c(this);
        }
    }

    public static <R> k<R> x(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i, int i2, com.bumptech.glide.g gVar, ph.j<R> jVar, h<R> hVar, List<h<R>> list, f fVar, zg.k kVar, qh.e<? super R> eVar, Executor executor) {
        return new k<>(context, dVar, obj, obj2, cls, aVar, i, i2, gVar, jVar, hVar, list, fVar, kVar, eVar, executor);
    }

    private void y(q qVar, int i) {
        boolean zOnLoadFailed;
        this.c.c();
        synchronized (this.d) {
            try {
                qVar.k(this.D);
                int iH = this.h.h();
                if (iH <= i) {
                    LogInstrumentation.w("Glide", "Load failed for " + this.i + " with size [" + this.A + "x" + this.B + "]", qVar);
                    if (iH <= 4) {
                        qVar.g("Glide");
                    }
                }
                this.t = null;
                this.w = a.FAILED;
                boolean z = true;
                this.C = true;
                try {
                    List<h<R>> list = this.p;
                    if (list != null) {
                        Iterator<h<R>> it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= it.next().onLoadFailed(qVar, this.i, this.o, r());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    h<R> hVar = this.e;
                    if (hVar == null || !hVar.onLoadFailed(qVar, this.i, this.o, r())) {
                        z = false;
                    }
                    if (!(zOnLoadFailed | z)) {
                        A();
                    }
                    this.C = false;
                    v();
                    th.b.f("GlideRequest", this.a);
                } catch (Throwable th2) {
                    this.C = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private void z(v<R> vVar, R r, xg.a aVar, boolean z) {
        boolean zOnResourceReady;
        boolean zR = r();
        this.w = a.COMPLETE;
        this.s = vVar;
        if (this.h.h() <= 3) {
            LogInstrumentation.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + aVar + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + sh.g.a(this.u) + " ms");
        }
        boolean z2 = true;
        this.C = true;
        try {
            List<h<R>> list = this.p;
            if (list != null) {
                Iterator<h<R>> it = list.iterator();
                zOnResourceReady = false;
                while (it.hasNext()) {
                    R r2 = r;
                    xg.a aVar2 = aVar;
                    zOnResourceReady |= it.next().onResourceReady(r2, this.i, this.o, aVar2, zR);
                    r = r2;
                    aVar = aVar2;
                }
            } else {
                zOnResourceReady = false;
            }
            R r3 = r;
            xg.a aVar3 = aVar;
            h<R> hVar = this.e;
            if (hVar == null || !hVar.onResourceReady(r3, this.i, this.o, aVar3, zR)) {
                z2 = false;
            }
            if (!(z2 | zOnResourceReady)) {
                this.o.onResourceReady(r3, this.q.a(aVar3, zR));
            }
            this.C = false;
            w();
            th.b.f("GlideRequest", this.a);
        } catch (Throwable th2) {
            this.C = false;
            throw th2;
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.j
    public void c(v<?> vVar, xg.a aVar, boolean z) {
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
                            sb.append(obj != null ? obj.getClass() : ResidentOffersDataFactory.EMPTY_STRING);
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(vVar);
                            sb.append("}.");
                            sb.append(obj != null ? ResidentOffersDataFactory.EMPTY_STRING : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            d(new q(sb.toString()));
                        } else if (l()) {
                            z(vVar, obj, aVar, z);
                            return;
                        } else {
                            this.s = null;
                            this.w = a.COMPLETE;
                            th.b.f("GlideRequest", this.a);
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

    @Override // com.bumptech.glide.request.e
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
                th.b.f("GlideRequest", this.a);
                this.w = aVar2;
                if (vVar != null) {
                    this.v.k(vVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.j
    public void d(q qVar) {
        y(qVar, 5);
    }

    @Override // ph.i
    public void e(int i, int i2) {
        this.c.c();
        synchronized (this.d) {
            try {
                boolean z = E;
                if (z) {
                    t("Got onSizeReady in " + sh.g.a(this.u));
                }
                if (this.w != a.WAITING_FOR_SIZE) {
                    return;
                }
                a aVar = a.RUNNING;
                this.w = aVar;
                float fA = this.k.A();
                this.A = u(i, fA);
                this.B = u(i2, fA);
                if (z) {
                    t("finished setup for calling load in " + sh.g.a(this.u));
                }
                this.t = this.v.f(this.h, this.i, this.k.z(), this.A, this.B, this.k.y(), this.j, this.n, this.k.k(), this.k.C(), this.k.O(), this.k.J(), this.k.s(), this.k.G(), this.k.E(), this.k.D(), this.k.r(), this, this.r);
                if (this.w != aVar) {
                    this.t = null;
                }
                if (z) {
                    t("finished onSizeReady in " + sh.g.a(this.u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean f() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.e
    public boolean g(e eVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        com.bumptech.glide.request.a<?> aVar;
        com.bumptech.glide.g gVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        com.bumptech.glide.request.a<?> aVar2;
        com.bumptech.glide.g gVar2;
        int size2;
        if (!(eVar instanceof k)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.l;
                i2 = this.m;
                obj = this.i;
                cls = this.j;
                aVar = this.k;
                gVar = this.n;
                List<h<R>> list = this.p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k kVar = (k) eVar;
        synchronized (kVar.d) {
            try {
                i3 = kVar.l;
                i4 = kVar.m;
                obj2 = kVar.i;
                cls2 = kVar.j;
                aVar2 = kVar.k;
                gVar2 = kVar.n;
                List<h<R>> list2 = kVar.p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return i == i3 && i2 == i4 && sh.l.c(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && gVar == gVar2 && size == size2;
    }

    @Override // com.bumptech.glide.request.j
    public Object getLock() {
        this.c.c();
        return this.d;
    }

    @Override // com.bumptech.glide.request.e
    public void i() {
        synchronized (this.d) {
            try {
                h();
                this.c.c();
                this.u = sh.g.b();
                Object obj = this.i;
                if (obj == null) {
                    if (sh.l.t(this.l, this.m)) {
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
                    c(this.s, xg.a.MEMORY_CACHE, false);
                    return;
                }
                n(obj);
                this.a = th.b.b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.w = aVar3;
                if (sh.l.t(this.l, this.m)) {
                    e(this.l, this.m);
                } else {
                    this.o.getSize(this);
                }
                a aVar4 = this.w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && k()) {
                    this.o.onLoadStarted(q());
                }
                if (E) {
                    t("finished run method in " + sh.g.a(this.u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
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

    @Override // com.bumptech.glide.request.e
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
