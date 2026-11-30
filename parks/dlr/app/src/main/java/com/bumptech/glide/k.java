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
import mh.m;
import mh.q;
import mh.r;
import mh.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class k implements ComponentCallbacks2, m {
    private static final com.bumptech.glide.request.i l = com.bumptech.glide.request.i.s0(Bitmap.class).R();
    private static final com.bumptech.glide.request.i m = com.bumptech.glide.request.i.s0(kh.c.class).R();
    private static final com.bumptech.glide.request.i n = com.bumptech.glide.request.i.t0(zg.j.c).Z(g.LOW).i0(true);
    protected final com.bumptech.glide.b a;
    protected final Context b;
    final mh.l c;
    private final r d;
    private final q e;
    private final u f;
    private final Runnable g;
    private final mh.c h;
    private final CopyOnWriteArrayList<com.bumptech.glide.request.h<Object>> i;
    private com.bumptech.glide.request.i j;
    private boolean k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            kVar.c.b(kVar);
        }
    }

    private static class b extends ph.d<View, Object> {
        b(View view) {
            super(view);
        }

        @Override // ph.d
        protected void d(Drawable drawable) {
        }

        @Override // ph.j
        public void onLoadFailed(Drawable drawable) {
        }

        @Override // ph.j
        public void onResourceReady(Object obj, qh.b<? super Object> bVar) {
        }
    }

    private class c implements mh.c.a {
        private final r a;

        c(r rVar) {
            this.a = rVar;
        }

        @Override // mh.c.a
        public void onConnectivityChanged(boolean z) {
            if (z) {
                synchronized (k.this) {
                    this.a.e();
                }
            }
        }
    }

    public k(com.bumptech.glide.b bVar, mh.l lVar, q qVar, Context context) {
        this(bVar, lVar, qVar, new r(), bVar.g(), context);
    }

    private void t(ph.j<?> jVar) {
        boolean zS = s(jVar);
        com.bumptech.glide.request.e request = jVar.getRequest();
        if (zS || this.a.p(jVar) || request == null) {
            return;
        }
        jVar.setRequest(null);
        request.clear();
    }

    public <ResourceType> j<ResourceType> a(Class<ResourceType> cls) {
        return new j<>(this.a, this, cls, this.b);
    }

    public j<Bitmap> b() {
        return a(Bitmap.class).a(l);
    }

    public j<Drawable> c() {
        return a(Drawable.class);
    }

    public j<kh.c> d() {
        return a(kh.c.class).a(m);
    }

    public void e(View view) {
        f(new b(view));
    }

    public void f(ph.j<?> jVar) {
        if (jVar == null) {
            return;
        }
        t(jVar);
    }

    List<com.bumptech.glide.request.h<Object>> g() {
        return this.i;
    }

    synchronized com.bumptech.glide.request.i h() {
        return this.j;
    }

    <T> l<?, T> i(Class<T> cls) {
        return this.a.i().e(cls);
    }

    public j<Drawable> j(Bitmap bitmap) {
        return c().G0(bitmap);
    }

    public j<Drawable> k(Uri uri) {
        return c().H0(uri);
    }

    public j<Drawable> l(String str) {
        return c().K0(str);
    }

    public synchronized void m() {
        this.d.c();
    }

    public synchronized void n() {
        m();
        Iterator<k> it = this.e.a().iterator();
        while (it.hasNext()) {
            it.next().m();
        }
    }

    public synchronized void o() {
        this.d.d();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // mh.m
    public synchronized void onDestroy() {
        try {
            this.f.onDestroy();
            Iterator<ph.j<?>> it = this.f.b().iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            this.f.a();
            this.d.b();
            this.c.a(this);
            this.c.a(this.h);
            sh.l.v(this.g);
            this.a.s(this);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // mh.m
    public synchronized void onStart() {
        p();
        this.f.onStart();
    }

    @Override // mh.m
    public synchronized void onStop() {
        o();
        this.f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.k) {
            n();
        }
    }

    public synchronized void p() {
        this.d.f();
    }

    protected synchronized void q(com.bumptech.glide.request.i iVar) {
        this.j = iVar.e().b();
    }

    synchronized void r(ph.j<?> jVar, com.bumptech.glide.request.e eVar) {
        this.f.c(jVar);
        this.d.g(eVar);
    }

    synchronized boolean s(ph.j<?> jVar) {
        com.bumptech.glide.request.e request = jVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.d.a(request)) {
            return false;
        }
        this.f.d(jVar);
        jVar.setRequest(null);
        return true;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    k(com.bumptech.glide.b bVar, mh.l lVar, q qVar, r rVar, mh.d dVar, Context context) {
        this.f = new u();
        a aVar = new a();
        this.g = aVar;
        this.a = bVar;
        this.c = lVar;
        this.e = qVar;
        this.d = rVar;
        this.b = context;
        mh.c cVarA = dVar.a(context.getApplicationContext(), new c(rVar));
        this.h = cVarA;
        if (sh.l.q()) {
            sh.l.u(aVar);
        } else {
            lVar.b(this);
        }
        lVar.b(cVarA);
        this.i = new CopyOnWriteArrayList<>(bVar.i().c());
        q(bVar.i().d());
        bVar.o(this);
    }
}
