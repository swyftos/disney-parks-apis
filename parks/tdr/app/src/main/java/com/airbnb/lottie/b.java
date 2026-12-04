package com.airbnb.lottie;

import A2.d;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p072o2.g;
import p072o2.k;

/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f13938e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<g<T>> f13939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<g<Throwable>> f13940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f13941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile k<T> f13942d;

    /* JADX INFO: compiled from: LottieTask.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f13942d == null) {
                return;
            }
            k kVar = b.this.f13942d;
            if (kVar.b() != null) {
                b.this.i(kVar.b());
            } else {
                b.this.g(kVar.a());
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieTask.java */
    private class C0149b extends FutureTask<k<T>> {
        C0149b(Callable<k<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                b.this.l(get());
            } catch (InterruptedException | ExecutionException e5) {
                b.this.l(new k(e5));
            }
        }
    }

    public b(Callable<k<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f13940b);
        if (arrayList.isEmpty()) {
            d.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(th);
        }
    }

    private void h() {
        this.f13941c.post(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i(T t5) {
        Iterator it = new ArrayList(this.f13939a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(t5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(k<T> kVar) {
        if (this.f13942d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f13942d = kVar;
        h();
    }

    public synchronized b<T> e(g<Throwable> gVar) {
        try {
            if (this.f13942d != null && this.f13942d.a() != null) {
                gVar.a(this.f13942d.a());
            }
            this.f13940b.add(gVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized b<T> f(g<T> gVar) {
        try {
            if (this.f13942d != null && this.f13942d.b() != null) {
                gVar.a(this.f13942d.b());
            }
            this.f13939a.add(gVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized b<T> j(g<Throwable> gVar) {
        this.f13940b.remove(gVar);
        return this;
    }

    public synchronized b<T> k(g<T> gVar) {
        this.f13939a.remove(gVar);
        return this;
    }

    b(Callable<k<T>> callable, boolean z4) {
        this.f13939a = new LinkedHashSet(1);
        this.f13940b = new LinkedHashSet(1);
        this.f13941c = new Handler(Looper.getMainLooper());
        this.f13942d = null;
        if (!z4) {
            f13938e.execute(new C0149b(callable));
            return;
        }
        try {
            l(callable.call());
        } catch (Throwable th) {
            l(new k<>(th));
        }
    }
}
