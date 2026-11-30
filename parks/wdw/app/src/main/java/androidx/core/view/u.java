package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f7328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<w> f7329b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<w, a> f7330c = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.lifecycle.u f7331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.b0 f7332b;

        a(androidx.lifecycle.u uVar, androidx.lifecycle.b0 b0Var) {
            this.f7331a = uVar;
            this.f7332b = b0Var;
            uVar.a(b0Var);
        }

        void a() {
            this.f7331a.d(this.f7332b);
            this.f7332b = null;
        }
    }

    public u(Runnable runnable) {
        this.f7328a = runnable;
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
            uVar.f7329b.remove(wVar);
            uVar.f7328a.run();
        }
    }

    public static /* synthetic */ void b(u uVar, w wVar, androidx.lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        uVar.getClass();
        if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
            uVar.j(wVar);
        }
    }

    public void c(w wVar) {
        this.f7329b.add(wVar);
        this.f7328a.run();
    }

    public void d(final w wVar, androidx.lifecycle.e0 e0Var) {
        c(wVar);
        androidx.lifecycle.u lifecycle = e0Var.getLifecycle();
        a aVarRemove = this.f7330c.remove(wVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7330c.put(wVar, new a(lifecycle, new androidx.lifecycle.b0() { // from class: androidx.core.view.t
            public final void onStateChanged(androidx.lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                u.b(this.f7325a, wVar, e0Var2, aVar);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void e(final w wVar, androidx.lifecycle.e0 e0Var, final androidx.lifecycle.u.b bVar) {
        androidx.lifecycle.u lifecycle = e0Var.getLifecycle();
        a aVarRemove = this.f7330c.remove(wVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7330c.put(wVar, new a(lifecycle, new androidx.lifecycle.b0() { // from class: androidx.core.view.s
            public final void onStateChanged(androidx.lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                u.a(this.f7321a, bVar, wVar, e0Var2, aVar);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator<w> it = this.f7329b.iterator();
        while (it.hasNext()) {
            it.next().a(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator<w> it = this.f7329b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator<w> it = this.f7329b.iterator();
        while (it.hasNext()) {
            if (it.next().d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator<w> it = this.f7329b.iterator();
        while (it.hasNext()) {
            it.next().c(menu);
        }
    }

    public void j(w wVar) {
        this.f7329b.remove(wVar);
        a aVarRemove = this.f7330c.remove(wVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7328a.run();
    }
}
