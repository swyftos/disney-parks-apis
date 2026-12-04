package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.C0868n;
import androidx.p005lifecycle.InterfaceC0861g;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class V implements InterfaceC0861g, S1.c, androidx.p005lifecycle.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f9442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.p005lifecycle.M f9443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f9444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.lifecycle.K.b f9445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C0868n f9446e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private S1.b f9447f = null;

    V(Fragment fragment, androidx.p005lifecycle.M m5, Runnable runnable) {
        this.f9442a = fragment;
        this.f9443b = m5;
        this.f9444c = runnable;
    }

    void a(AbstractC0862h.a aVar) {
        this.f9446e.h(aVar);
    }

    void b() {
        if (this.f9446e == null) {
            this.f9446e = new C0868n(this);
            S1.b bVarA = S1.b.a(this);
            this.f9447f = bVarA;
            bVarA.c();
            this.f9444c.run();
        }
    }

    boolean c() {
        return this.f9446e != null;
    }

    void d(Bundle bundle) {
        this.f9447f.d(bundle);
    }

    void e(Bundle bundle) {
        this.f9447f.e(bundle);
    }

    void f(AbstractC0862h.b bVar) {
        this.f9446e.m(bVar);
    }

    @Override // androidx.p005lifecycle.InterfaceC0861g
    public H0.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f9442a.requireContext().getApplicationContext();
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
        H0.d dVar = new H0.d();
        if (application != null) {
            dVar.c(androidx.lifecycle.K.a.f9684h, application);
        }
        dVar.c(androidx.p005lifecycle.B.f9635a, this.f9442a);
        dVar.c(androidx.p005lifecycle.B.f9636b, this);
        if (this.f9442a.getArguments() != null) {
            dVar.c(androidx.p005lifecycle.B.f9637c, this.f9442a.getArguments());
        }
        return dVar;
    }

    @Override // androidx.p005lifecycle.InterfaceC0861g
    public androidx.lifecycle.K.b getDefaultViewModelProviderFactory() {
        Application application;
        androidx.lifecycle.K.b defaultViewModelProviderFactory = this.f9442a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f9442a.mDefaultFactory)) {
            this.f9445d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f9445d == null) {
            Context applicationContext = this.f9442a.requireContext().getApplicationContext();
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
            Fragment fragment = this.f9442a;
            this.f9445d = new androidx.p005lifecycle.E(application, fragment, fragment.getArguments());
        }
        return this.f9445d;
    }

    @Override // androidx.p005lifecycle.InterfaceC0867m
    public AbstractC0862h getLifecycle() {
        b();
        return this.f9446e;
    }

    @Override // S1.c
    public androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f9447f.getSavedStateRegistry();
    }

    @Override // androidx.p005lifecycle.N
    public androidx.p005lifecycle.M getViewModelStore() {
        b();
        return this.f9443b;
    }
}
