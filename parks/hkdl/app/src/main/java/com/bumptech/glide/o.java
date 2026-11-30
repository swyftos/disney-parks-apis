package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jh.q;
import jh.s;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class o implements ComponentCallbacks2, jh.l {
    private static final com.bumptech.glide.request.g m = com.bumptech.glide.request.g.A0(Bitmap.class).U();
    private static final com.bumptech.glide.request.g n = com.bumptech.glide.request.g.A0(hh.c.class).U();
    private static final com.bumptech.glide.request.g o = com.bumptech.glide.request.g.B0(wg.j.c).g0(j.LOW).r0(true);
    protected final com.bumptech.glide.b a;
    protected final Context b;
    final jh.j c;
    private final q d;
    private final jh.p e;
    private final s f;
    private final Runnable g;
    private final jh.b h;
    private final CopyOnWriteArrayList<com.bumptech.glide.request.f<Object>> i;
    private com.bumptech.glide.request.g j;
    private boolean k;
    private boolean l;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o oVar = o.this;
            oVar.c.a(oVar);
        }
    }

    private static class b extends mh.d<View, Object> {
        b(View view) {
            super(view);
        }

        @Override // mh.d
        protected void d(Drawable drawable) {
        }

        @Override // mh.i
        public void onLoadFailed(Drawable drawable) {
        }

        @Override // mh.i
        public void onResourceReady(Object obj, nh.b<? super Object> bVar) {
        }
    }

    private class c implements jh.b.a {
        private final q a;

        c(q qVar) {
            this.a = qVar;
        }

        @Override // jh.b.a
        public void onConnectivityChanged(boolean z) {
            if (z) {
                synchronized (o.this) {
                    this.a.e();
                }
            }
        }
    }

    public o(com.bumptech.glide.b bVar, jh.j jVar, jh.p pVar, Context context) {
        this(bVar, jVar, pVar, new q(), bVar.g(), context);
    }

    private synchronized void g() {
        try {
            Iterator<mh.i<?>> it = this.f.b().iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            this.f.a();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void v(mh.i<?> iVar) {
        boolean zU = u(iVar);
        com.bumptech.glide.request.d request = iVar.getRequest();
        if (zU || this.a.p(iVar) || request == null) {
            return;
        }
        iVar.setRequest(null);
        request.clear();
    }

    public <ResourceType> n<ResourceType> a(Class<ResourceType> cls) {
        return new n<>(this.a, this, cls, this.b);
    }

    public n<Bitmap> b() {
        return a(Bitmap.class).a(m);
    }

    public n<Drawable> c() {
        return a(Drawable.class);
    }

    public n<hh.c> d() {
        return a(hh.c.class).a(n);
    }

    public void e(View view) {
        f(new b(view));
    }

    public void f(mh.i<?> iVar) {
        if (iVar == null) {
            return;
        }
        v(iVar);
    }

    List<com.bumptech.glide.request.f<Object>> h() {
        return this.i;
    }

    synchronized com.bumptech.glide.request.g i() {
        return this.j;
    }

    <T> p<?, T> j(Class<T> cls) {
        return this.a.i().e(cls);
    }

    public n<Drawable> k(Drawable drawable) {
        return c().R0(drawable);
    }

    public n<Drawable> l(Uri uri) {
        return c().S0(uri);
    }

    public n<Drawable> m(Object obj) {
        return c().U0(obj);
    }

    public n<Drawable> n(String str) {
        return c().V0(str);
    }

    public synchronized void o() {
        this.d.c();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // jh.l
    public synchronized void onDestroy() {
        this.f.onDestroy();
        g();
        this.d.b();
        this.c.b(this);
        this.c.b(this.h);
        ph.l.w(this.g);
        this.a.s(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // jh.l
    public synchronized void onStart() {
        r();
        this.f.onStart();
    }

    @Override // jh.l
    public synchronized void onStop() {
        try {
            this.f.onStop();
            if (this.l) {
                g();
            } else {
                q();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.k) {
            p();
        }
    }

    public synchronized void p() {
        o();
        Iterator<o> it = this.e.a().iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    public synchronized void q() {
        this.d.d();
    }

    public synchronized void r() {
        this.d.f();
    }

    protected synchronized void s(com.bumptech.glide.request.g gVar) {
        this.j = gVar.clone().b();
    }

    synchronized void t(mh.i<?> iVar, com.bumptech.glide.request.d dVar) {
        this.f.c(iVar);
        this.d.g(dVar);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    synchronized boolean u(mh.i<?> iVar) {
        com.bumptech.glide.request.d request = iVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.d.a(request)) {
            return false;
        }
        this.f.d(iVar);
        iVar.setRequest(null);
        return true;
    }

    o(com.bumptech.glide.b bVar, jh.j jVar, jh.p pVar, q qVar, jh.c cVar, Context context) {
        this.f = new s();
        a aVar = new a();
        this.g = aVar;
        this.a = bVar;
        this.c = jVar;
        this.e = pVar;
        this.d = qVar;
        this.b = context;
        jh.b bVarA = cVar.a(context.getApplicationContext(), new c(qVar));
        this.h = bVarA;
        bVar.o(this);
        if (ph.l.r()) {
            ph.l.v(aVar);
        } else {
            jVar.a(this);
        }
        jVar.a(bVarA);
        this.i = new CopyOnWriteArrayList<>(bVar.i().c());
        s(bVar.i().d());
    }
}
