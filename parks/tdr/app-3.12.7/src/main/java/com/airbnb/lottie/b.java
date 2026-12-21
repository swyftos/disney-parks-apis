package com.airbnb.lottie;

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
import p173n2.g;
import p173n2.k;
import p329z2.d;

/* JADX INFO: compiled from: LottieTask.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Executor f23416e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<g<T>> f23417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<g<Throwable>> f23418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f23419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile k<T> f23420d;

    /* JADX INFO: compiled from: LottieTask.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f23420d == null) {
                return;
            }
            k kVar = b.this.f23420d;
            if (kVar.b() != null) {
                b.this.i(kVar.b());
            } else {
                b.this.g(kVar.a());
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieTask.java */
    private class C0270b extends FutureTask<k<T>> {
        C0270b(Callable<k<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (isCancelled()) {
                return;
            }
            try {
                b.this.l(get());
            } catch (InterruptedException | ExecutionException e10) {
                b.this.l(new k(e10));
            }
        }
    }

    public b(Callable<k<T>> callable) {
        this(callable, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f23418b);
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
        this.f23419c.post(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i(T t10) {
        Iterator it = new ArrayList(this.f23417a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(k<T> kVar) {
        if (this.f23420d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f23420d = kVar;
        h();
    }

    public synchronized b<T> e(g<Throwable> gVar) {
        try {
            if (this.f23420d != null && this.f23420d.a() != null) {
                gVar.a(this.f23420d.a());
            }
            this.f23418b.add(gVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized b<T> f(g<T> gVar) {
        try {
            if (this.f23420d != null && this.f23420d.b() != null) {
                gVar.a(this.f23420d.b());
            }
            this.f23417a.add(gVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized b<T> j(g<Throwable> gVar) {
        this.f23418b.remove(gVar);
        return this;
    }

    public synchronized b<T> k(g<T> gVar) {
        this.f23417a.remove(gVar);
        return this;
    }

    b(Callable<k<T>> callable, boolean z10) {
        this.f23417a = new LinkedHashSet(1);
        this.f23418b = new LinkedHashSet(1);
        this.f23419c = new Handler(Looper.getMainLooper());
        this.f23420d = null;
        if (!z10) {
            f23416e.execute(new C0270b(callable));
            return;
        }
        try {
            l(callable.call());
        } catch (Throwable th) {
            l(new k<>(th));
        }
    }
}
