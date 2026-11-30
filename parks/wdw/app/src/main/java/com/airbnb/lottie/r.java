package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import be.b0;
import be.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes24.dex */
public class r<T> {
    public static Executor e;
    private final Set<b0<T>> a;
    private final Set<b0<Throwable>> b;
    private final Handler c;
    private volatile f0<T> d;

    private static class a<T> extends FutureTask<f0<T>> {
        private r<T> a;

        a(r<T> rVar, Callable<f0<T>> callable) {
            super(callable);
            this.a = rVar;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                if (isCancelled()) {
                    this.a = null;
                    return;
                }
                try {
                    this.a.l(get());
                } catch (InterruptedException | ExecutionException e) {
                    this.a.l(new f0(e));
                }
                this.a = null;
            } catch (Throwable th) {
                this.a = null;
                throw th;
            }
        }
    }

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            e = new androidx.profileinstaller.g();
        } else {
            e = Executors.newCachedThreadPool(new pe.f());
        }
    }

    public r(Callable<f0<T>> callable) {
        this(callable, false);
    }

    private synchronized void f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.b);
        if (arrayList.isEmpty()) {
            pe.e.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b0) it.next()).onResult(th);
        }
    }

    private void g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            h();
        } else {
            this.c.post(new Runnable() { // from class: be.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        f0<T> f0Var = this.d;
        if (f0Var == null) {
            return;
        }
        if (f0Var.b() != null) {
            i(f0Var.b());
        } else {
            f(f0Var.a());
        }
    }

    private synchronized void i(T t) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((b0) it.next()).onResult(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(f0<T> f0Var) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = f0Var;
        g();
    }

    public synchronized r<T> c(b0<Throwable> b0Var) {
        try {
            f0<T> f0Var = this.d;
            if (f0Var != null && f0Var.a() != null) {
                b0Var.onResult(f0Var.a());
            }
            this.b.add(b0Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized r<T> d(b0<T> b0Var) {
        try {
            f0<T> f0Var = this.d;
            if (f0Var != null && f0Var.b() != null) {
                b0Var.onResult(f0Var.b());
            }
            this.a.add(b0Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public f0<T> e() {
        return this.d;
    }

    public synchronized r<T> j(b0<Throwable> b0Var) {
        this.b.remove(b0Var);
        return this;
    }

    public synchronized r<T> k(b0<T> b0Var) {
        this.a.remove(b0Var);
        return this;
    }

    public r(T t) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        l(new f0<>(t));
    }

    r(Callable<f0<T>> callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (z) {
            try {
                l(callable.call());
                return;
            } catch (Throwable th) {
                l(new f0<>(th));
                return;
            }
        }
        e.execute(new a(this, callable));
    }
}
