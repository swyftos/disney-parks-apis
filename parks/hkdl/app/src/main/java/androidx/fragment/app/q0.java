package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.p001lifecycle.e1;
import androidx.p001lifecycle.i1;
import androidx.p001lifecycle.u1;
import androidx.p001lifecycle.w1;
import androidx.p001lifecycle.x1;
import t5.CreationExtras;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class q0 implements androidx.p001lifecycle.s, g9.j, x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f8311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w1 f8312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f8313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u1.c f8314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.p001lifecycle.g0 f8315e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g9.i f8316f = null;

    q0(Fragment fragment, w1 w1Var, Runnable runnable) {
        this.f8311a = fragment;
        this.f8312b = w1Var;
        this.f8313c = runnable;
    }

    void a(androidx.lifecycle.u.a aVar) {
        this.f8315e.i(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b() {
        if (this.f8315e == null) {
            this.f8315e = new androidx.p001lifecycle.g0(this);
            g9.i iVarA = g9.i.a(this);
            this.f8316f = iVarA;
            iVarA.c();
            this.f8313c.run();
        }
    }

    boolean c() {
        return this.f8315e != null;
    }

    void d(Bundle bundle) {
        this.f8316f.d(bundle);
    }

    void e(Bundle bundle) {
        this.f8316f.e(bundle);
    }

    void f(androidx.lifecycle.u.b bVar) {
        this.f8315e.n(bVar);
    }

    @Override // androidx.p001lifecycle.s
    public CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f8311a.requireContext().getApplicationContext();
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
        t5.d dVar = new t5.d();
        if (application != null) {
            dVar.c(u1.a.f8555e, application);
        }
        dVar.c(e1.f8415a, this.f8311a);
        dVar.c(e1.f8416b, this);
        if (this.f8311a.getArguments() != null) {
            dVar.c(e1.f8417c, this.f8311a.getArguments());
        }
        return dVar;
    }

    @Override // androidx.p001lifecycle.s
    public u1.c getDefaultViewModelProviderFactory() {
        Application application;
        u1.c defaultViewModelProviderFactory = this.f8311a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f8311a.mDefaultFactory)) {
            this.f8314d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f8314d == null) {
            Context applicationContext = this.f8311a.requireContext().getApplicationContext();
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
            Fragment fragment = this.f8311a;
            this.f8314d = new i1(application, fragment, fragment.getArguments());
        }
        return this.f8314d;
    }

    public androidx.p001lifecycle.u getLifecycle() {
        b();
        return this.f8315e;
    }

    public g9.g getSavedStateRegistry() {
        b();
        return this.f8316f.b();
    }

    @Override // androidx.p001lifecycle.x1
    public w1 getViewModelStore() {
        b();
        return this.f8312b;
    }
}
