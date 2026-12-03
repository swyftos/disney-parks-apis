package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.p;
import com.bumptech.glide.manager.r;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: RequestManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k implements ComponentCallbacks2, com.bumptech.glide.manager.k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final N3.i f15604m = N3.i.C0(Bitmap.class).b0();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final N3.i f15605n = N3.i.C0(J3.c.class).b0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final N3.i f15606o = N3.i.D0(p126z3.a.f21896c).l0(h.LOW).t0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final c f15607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f15608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.bumptech.glide.manager.j f15609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f15610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f15611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f15612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f15613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.manager.b f15614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArrayList<N3.h<Object>> f15615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private N3.i f15616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f15617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f15618l;

    /* JADX INFO: compiled from: RequestManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            kVar.f15609c.b(kVar);
        }
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private class b implements com.bumptech.glide.manager.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f15620a;

        b(p pVar) {
            this.f15620a = pVar;
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z4) {
            if (z4) {
                synchronized (k.this) {
                    this.f15620a.e();
                }
            }
        }
    }

    public k(c cVar, com.bumptech.glide.manager.j jVar, o oVar, Context context) {
        this(cVar, jVar, oVar, new p(), cVar.h(), context);
    }

    private void E(O3.i<?> iVar) {
        boolean zD = D(iVar);
        N3.e eVarH = iVar.h();
        if (zD || this.f15607a.q(iVar) || eVarH == null) {
            return;
        }
        iVar.e(null);
        eVarH.clear();
    }

    private synchronized void m() {
        try {
            Iterator<O3.i<?>> it = this.f15612f.f().iterator();
            while (it.hasNext()) {
                l(it.next());
            }
            this.f15612f.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void A() {
        this.f15610d.f();
    }

    protected synchronized void B(N3.i iVar) {
        this.f15616j = iVar.clone().d();
    }

    synchronized void C(O3.i<?> iVar, N3.e eVar) {
        this.f15612f.k(iVar);
        this.f15610d.g(eVar);
    }

    synchronized boolean D(O3.i<?> iVar) {
        N3.e eVarH = iVar.h();
        if (eVarH == null) {
            return true;
        }
        if (!this.f15610d.a(eVarH)) {
            return false;
        }
        this.f15612f.l(iVar);
        iVar.e(null);
        return true;
    }

    public <ResourceType> j<ResourceType> b(Class<ResourceType> cls) {
        return new j<>(this.f15607a, this, cls, this.f15608b);
    }

    public j<Bitmap> f() {
        return b(Bitmap.class).b(f15604m);
    }

    public j<Drawable> k() {
        return b(Drawable.class);
    }

    public void l(O3.i<?> iVar) {
        if (iVar == null) {
            return;
        }
        E(iVar);
    }

    List<N3.h<Object>> n() {
        return this.f15615i;
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void o() {
        A();
        this.f15612f.o();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i5) {
        if (i5 == 60 && this.f15617k) {
            y();
        }
    }

    synchronized N3.i p() {
        return this.f15616j;
    }

    <T> l<?, T> q(Class<T> cls) {
        return this.f15607a.j().e(cls);
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void r() {
        this.f15612f.r();
        m();
        this.f15610d.b();
        this.f15609c.a(this);
        this.f15609c.a(this.f15614h);
        R3.l.x(this.f15613g);
        this.f15607a.t(this);
    }

    public j<Drawable> s(Integer num) {
        return k().R0(num);
    }

    public j<Drawable> t(Object obj) {
        return k().S0(obj);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f15610d + ", treeNode=" + this.f15611e + "}";
    }

    public j<Drawable> u(String str) {
        return k().T0(str);
    }

    public j<Drawable> v(byte[] bArr) {
        return k().U0(bArr);
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void w() {
        try {
            this.f15612f.w();
            if (this.f15618l) {
                m();
            } else {
                z();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void x() {
        this.f15610d.c();
    }

    public synchronized void y() {
        x();
        Iterator<k> it = this.f15611e.a().iterator();
        while (it.hasNext()) {
            it.next().x();
        }
    }

    public synchronized void z() {
        this.f15610d.d();
    }

    k(c cVar, com.bumptech.glide.manager.j jVar, o oVar, p pVar, com.bumptech.glide.manager.c cVar2, Context context) {
        this.f15612f = new r();
        a aVar = new a();
        this.f15613g = aVar;
        this.f15607a = cVar;
        this.f15609c = jVar;
        this.f15611e = oVar;
        this.f15610d = pVar;
        this.f15608b = context;
        com.bumptech.glide.manager.b bVarA = cVar2.a(context.getApplicationContext(), new b(pVar));
        this.f15614h = bVarA;
        cVar.p(this);
        if (R3.l.s()) {
            R3.l.w(aVar);
        } else {
            jVar.b(this);
        }
        jVar.b(bVarA);
        this.f15615i = new CopyOnWriteArrayList<>(cVar.j().c());
        B(cVar.j().d());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
