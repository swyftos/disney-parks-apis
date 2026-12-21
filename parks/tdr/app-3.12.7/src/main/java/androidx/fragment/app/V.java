package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.C2341n;
import androidx.p013lifecycle.InterfaceC2334g;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class V implements InterfaceC2334g, R1.c, androidx.p013lifecycle.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f18794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.p013lifecycle.M f18795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f18796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.lifecycle.K.b f18797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C2341n f18798e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private R1.b f18799f = null;

    V(Fragment fragment, androidx.p013lifecycle.M m10, Runnable runnable) {
        this.f18794a = fragment;
        this.f18795b = m10;
        this.f18796c = runnable;
    }

    void a(AbstractC2335h.a aVar) {
        this.f18798e.h(aVar);
    }

    void b() {
        if (this.f18798e == null) {
            this.f18798e = new C2341n(this);
            R1.b bVarA = R1.b.a(this);
            this.f18799f = bVarA;
            bVarA.c();
            this.f18796c.run();
        }
    }

    boolean c() {
        return this.f18798e != null;
    }

    void d(Bundle bundle) {
        this.f18799f.d(bundle);
    }

    void e(Bundle bundle) {
        this.f18799f.e(bundle);
    }

    void f(AbstractC2335h.b bVar) {
        this.f18798e.m(bVar);
    }

    @Override // androidx.p013lifecycle.InterfaceC2334g
    public G0.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f18794a.requireContext().getApplicationContext();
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
        G0.d dVar = new G0.d();
        if (application != null) {
            dVar.c(androidx.lifecycle.K.a.f19036h, application);
        }
        dVar.c(androidx.p013lifecycle.B.f18987a, this.f18794a);
        dVar.c(androidx.p013lifecycle.B.f18988b, this);
        if (this.f18794a.getArguments() != null) {
            dVar.c(androidx.p013lifecycle.B.f18989c, this.f18794a.getArguments());
        }
        return dVar;
    }

    @Override // androidx.p013lifecycle.InterfaceC2334g
    public androidx.lifecycle.K.b getDefaultViewModelProviderFactory() {
        Application application;
        androidx.lifecycle.K.b defaultViewModelProviderFactory = this.f18794a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f18794a.mDefaultFactory)) {
            this.f18797d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f18797d == null) {
            Context applicationContext = this.f18794a.requireContext().getApplicationContext();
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
            Fragment fragment = this.f18794a;
            this.f18797d = new androidx.p013lifecycle.E(application, fragment, fragment.getArguments());
        }
        return this.f18797d;
    }

    @Override // androidx.p013lifecycle.InterfaceC2340m
    public AbstractC2335h getLifecycle() {
        b();
        return this.f18798e;
    }

    @Override // R1.c
    public androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f18799f.getSavedStateRegistry();
    }

    @Override // androidx.p013lifecycle.N
    public androidx.p013lifecycle.M getViewModelStore() {
        b();
        return this.f18795b;
    }
}
