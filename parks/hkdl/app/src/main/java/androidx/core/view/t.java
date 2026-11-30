package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f7621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList<v> f7622b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<v, a> f7623c = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.p001lifecycle.u f7624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.p001lifecycle.b0 f7625b;

        a(androidx.p001lifecycle.u uVar, androidx.p001lifecycle.b0 b0Var) {
            this.f7624a = uVar;
            this.f7625b = b0Var;
            uVar.a(b0Var);
        }

        void a() {
            this.f7624a.d(this.f7625b);
            this.f7625b = null;
        }
    }

    public t(Runnable runnable) {
        this.f7621a = runnable;
    }

    public static /* synthetic */ void a(t tVar, androidx.lifecycle.u.b bVar, v vVar, androidx.p001lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        tVar.getClass();
        if (aVar == androidx.lifecycle.u.a.upTo(bVar)) {
            tVar.c(vVar);
            return;
        }
        if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
            tVar.j(vVar);
        } else if (aVar == androidx.lifecycle.u.a.downFrom(bVar)) {
            tVar.f7622b.remove(vVar);
            tVar.f7621a.run();
        }
    }

    public static /* synthetic */ void b(t tVar, v vVar, androidx.p001lifecycle.e0 e0Var, androidx.lifecycle.u.a aVar) {
        tVar.getClass();
        if (aVar == androidx.lifecycle.u.a.ON_DESTROY) {
            tVar.j(vVar);
        }
    }

    public void c(v vVar) {
        this.f7622b.add(vVar);
        this.f7621a.run();
    }

    public void d(final v vVar, androidx.p001lifecycle.e0 e0Var) {
        c(vVar);
        androidx.p001lifecycle.u lifecycle = e0Var.getLifecycle();
        a aVarRemove = this.f7623c.remove(vVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7623c.put(vVar, new a(lifecycle, new androidx.p001lifecycle.b0() { // from class: androidx.core.view.s
            @Override // androidx.p001lifecycle.b0
            public final void onStateChanged(androidx.p001lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                t.b(this.f7618a, vVar, e0Var2, aVar);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void e(final v vVar, androidx.p001lifecycle.e0 e0Var, final androidx.lifecycle.u.b bVar) {
        androidx.p001lifecycle.u lifecycle = e0Var.getLifecycle();
        a aVarRemove = this.f7623c.remove(vVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7623c.put(vVar, new a(lifecycle, new androidx.p001lifecycle.b0() { // from class: androidx.core.view.r
            @Override // androidx.p001lifecycle.b0
            public final void onStateChanged(androidx.p001lifecycle.e0 e0Var2, androidx.lifecycle.u.a aVar) {
                t.a(this.f7614a, bVar, vVar, e0Var2, aVar);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator<v> it = this.f7622b.iterator();
        while (it.hasNext()) {
            it.next().a(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator<v> it = this.f7622b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator<v> it = this.f7622b.iterator();
        while (it.hasNext()) {
            if (it.next().d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator<v> it = this.f7622b.iterator();
        while (it.hasNext()) {
            it.next().c(menu);
        }
    }

    public void j(v vVar) {
        this.f7622b.remove(vVar);
        a aVarRemove = this.f7623c.remove(vVar);
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f7621a.run();
    }
}
