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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k implements ComponentCallbacks2, com.bumptech.glide.manager.k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final M3.i f25082m = M3.i.C0(Bitmap.class).b0();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final M3.i f25083n = M3.i.C0(I3.c.class).b0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final M3.i f25084o = M3.i.D0(p317y3.a.f60915c).l0(h.LOW).t0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final c f25085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f25086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.bumptech.glide.manager.j f25087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f25088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f25089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f25090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f25091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.manager.b f25092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArrayList<M3.h<Object>> f25093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private M3.i f25094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f25095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f25096l;

    /* JADX INFO: compiled from: RequestManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            kVar.f25087c.b(kVar);
        }
    }

    /* JADX INFO: compiled from: RequestManager.java */
    private class b implements com.bumptech.glide.manager.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f25098a;

        b(p pVar) {
            this.f25098a = pVar;
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (k.this) {
                    this.f25098a.e();
                }
            }
        }
    }

    public k(c cVar, com.bumptech.glide.manager.j jVar, o oVar, Context context) {
        this(cVar, jVar, oVar, new p(), cVar.h(), context);
    }

    private void E(N3.i<?> iVar) {
        boolean zD = D(iVar);
        M3.e eVarF = iVar.f();
        if (zD || this.f25085a.q(iVar) || eVarF == null) {
            return;
        }
        iVar.a(null);
        eVarF.clear();
    }

    private synchronized void m() {
        try {
            Iterator<N3.i<?>> it = this.f25090f.d().iterator();
            while (it.hasNext()) {
                l(it.next());
            }
            this.f25090f.b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void A() {
        this.f25088d.f();
    }

    protected synchronized void B(M3.i iVar) {
        this.f25094j = iVar.clone().d();
    }

    synchronized void C(N3.i<?> iVar, M3.e eVar) {
        this.f25090f.i(iVar);
        this.f25088d.g(eVar);
    }

    synchronized boolean D(N3.i<?> iVar) {
        M3.e eVarF = iVar.f();
        if (eVarF == null) {
            return true;
        }
        if (!this.f25088d.a(eVarF)) {
            return false;
        }
        this.f25090f.l(iVar);
        iVar.a(null);
        return true;
    }

    public <ResourceType> j<ResourceType> b(Class<ResourceType> cls) {
        return new j<>(this.f25085a, this, cls, this.f25086b);
    }

    public j<Bitmap> d() {
        return b(Bitmap.class).b(f25082m);
    }

    public j<Drawable> i() {
        return b(Drawable.class);
    }

    public void l(N3.i<?> iVar) {
        if (iVar == null) {
            return;
        }
        E(iVar);
    }

    List<M3.h<Object>> n() {
        return this.f25093i;
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void o() {
        A();
        this.f25090f.o();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f25095k) {
            y();
        }
    }

    synchronized M3.i p() {
        return this.f25094j;
    }

    <T> l<?, T> q(Class<T> cls) {
        return this.f25085a.j().e(cls);
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void r() {
        this.f25090f.r();
        m();
        this.f25088d.b();
        this.f25087c.a(this);
        this.f25087c.a(this.f25092h);
        Q3.l.x(this.f25091g);
        this.f25085a.t(this);
    }

    public j<Drawable> s(Integer num) {
        return i().R0(num);
    }

    public j<Drawable> t(Object obj) {
        return i().S0(obj);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f25088d + ", treeNode=" + this.f25089e + "}";
    }

    public j<Drawable> u(String str) {
        return i().T0(str);
    }

    public j<Drawable> v(byte[] bArr) {
        return i().U0(bArr);
    }

    @Override // com.bumptech.glide.manager.k
    public synchronized void w() {
        try {
            this.f25090f.w();
            if (this.f25096l) {
                m();
            } else {
                z();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void x() {
        this.f25088d.c();
    }

    public synchronized void y() {
        x();
        Iterator<k> it = this.f25089e.a().iterator();
        while (it.hasNext()) {
            it.next().x();
        }
    }

    public synchronized void z() {
        this.f25088d.d();
    }

    k(c cVar, com.bumptech.glide.manager.j jVar, o oVar, p pVar, com.bumptech.glide.manager.c cVar2, Context context) {
        this.f25090f = new r();
        a aVar = new a();
        this.f25091g = aVar;
        this.f25085a = cVar;
        this.f25087c = jVar;
        this.f25089e = oVar;
        this.f25088d = pVar;
        this.f25086b = context;
        com.bumptech.glide.manager.b bVarA = cVar2.a(context.getApplicationContext(), new b(pVar));
        this.f25092h = bVarA;
        cVar.p(this);
        if (Q3.l.s()) {
            Q3.l.w(aVar);
        } else {
            jVar.b(this);
        }
        jVar.b(bVarA);
        this.f25093i = new CopyOnWriteArrayList<>(cVar.j().c());
        B(cVar.j().d());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
