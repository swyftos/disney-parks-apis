package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f7511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<w> f7512b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<w, a> f7513c = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.u f7514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.b0 f7515b;

        a(androidx.lifecycle.u uVar, androidx.lifecycle.b0 b0Var) {
            this.f7514a = uVar;
            this.f7515b = b0Var;
            uVar.a(b0Var);
        }

        void a() {
            this.f7514a.d(this.f7515b);
            this.f7515b = null;
        }
    }

    public u(Runnable runnable) {
        this.f7511a = runnable;
    }

    public static /* synthetic */ void a(u uVar, androidx.lifecycle.u.b bVar, w wVar, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        uVar.getClass();
        if (aVar == androidx.lifecycle.u.a.upTo(bVar)) {
            uVar.c(wVar);
            return;
        }
        if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
            uVar.j(wVar);
        } else if (aVar == androidx.lifecycle.u.a.downFrom(bVar)) {
            uVar.f7512b.remove(wVar);
            uVar.f7511a.run();
        }
    }

    public static /* synthetic */ void b(u uVar, w wVar, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        uVar.getClass();
        if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
            uVar.j(wVar);
        }
    }

    public void c(w wVar) {
        this.f7512b.add(wVar);
        this.f7511a.run();
    }

    public void d(final w wVar, androidx.lifecycle.e0 e0Var) {
        c(wVar);
        androidx.lifecycle.u lifecycle = e0Var.getLifecycle();
        a aVarRemove = this.f7513c.remove(wVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7513c.put(wVar, new a(lifecycle, new androidx.lifecycle.b0() { // from class: androidx.core.view.t
            public final void onStateChanged(androidx.lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                u.b(this.f7508a, wVar, e0Var2, aVar);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void e(final w wVar, androidx.lifecycle.e0 e0Var, final androidx.lifecycle.u.b bVar) {
        androidx.lifecycle.u lifecycle = e0Var.getLifecycle();
        a aVarRemove = this.f7513c.remove(wVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7513c.put(wVar, new a(lifecycle, new androidx.lifecycle.b0() { // from class: androidx.core.view.s
            public final void onStateChanged(androidx.lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                u.a(this.f7504a, bVar, wVar, e0Var2, aVar);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator<w> it = this.f7512b.iterator();
        while (it.hasNext()) {
            it.next().a(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator<w> it = this.f7512b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator<w> it = this.f7512b.iterator();
        while (it.hasNext()) {
            if (it.next().d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator<w> it = this.f7512b.iterator();
        while (it.hasNext()) {
            it.next().c(menu);
        }
    }

    public void j(w wVar) {
        this.f7512b.remove(wVar);
        a aVarRemove = this.f7513c.remove(wVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7511a.run();
    }
}
