package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.view.e1;
import androidx.view.i1;
import androidx.view.u1;
import androidx.view.w1;
import androidx.view.x1;
import z5.CreationExtras;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class r0 implements androidx.view.s, n9.j, x1 {
    private final Fragment a;
    private final w1 b;
    private final Runnable c;
    private u1.c d;
    private androidx.view.g0 e = null;
    private n9.i f = null;

    r0(Fragment fragment, w1 w1Var, Runnable runnable) {
        this.a = fragment;
        this.b = w1Var;
        this.c = runnable;
    }

    void a(androidx.lifecycle.u.a aVar) {
        this.e.i(aVar);
    }

    void b() {
        if (this.e == null) {
            this.e = new androidx.view.g0(this);
            n9.i iVarA = n9.i.a(this);
            this.f = iVarA;
            iVarA.c();
            this.c.run();
        }
    }

    boolean c() {
        return this.e != null;
    }

    void d(Bundle bundle) {
        this.f.d(bundle);
    }

    void e(Bundle bundle) {
        this.f.e(bundle);
    }

    void f(androidx.lifecycle.u.b bVar) {
        this.e.n(bVar);
    }

    @Override // androidx.view.s
    public CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        z5.d dVar = new z5.d();
        if (application != null) {
            dVar.c(u1.a.e, application);
        }
        dVar.c(e1.a, this.a);
        dVar.c(e1.b, this);
        if (this.a.getArguments() != null) {
            dVar.c(e1.c, this.a.getArguments());
        }
        return dVar;
    }

    @Override // androidx.view.s
    public u1.c getDefaultViewModelProviderFactory() {
        Application application;
        u1.c defaultViewModelProviderFactory = this.a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.a.mDefaultFactory)) {
            this.d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.d == null) {
            Context applicationContext = this.a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.a;
            this.d = new i1(application, fragment, fragment.getArguments());
        }
        return this.d;
    }

    @Override // androidx.view.e0
    public androidx.view.u getLifecycle() {
        b();
        return this.e;
    }

    @Override // n9.j
    public n9.g getSavedStateRegistry() {
        b();
        return this.f.getSavedStateRegistry();
    }

    @Override // androidx.view.x1
    public w1 getViewModelStore() {
        b();
        return this.b;
    }
}
