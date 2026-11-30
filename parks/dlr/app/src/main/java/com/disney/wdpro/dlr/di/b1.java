package com.disney.wdpro.dlr.di;

import android.app.Application;
import com.disney.wdpro.dlr.settings.DLREnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b1 implements tk0.e<my.a> {
    private final tk0.j<Application> applicationProvider;
    private final tk0.j<DLREnvironment> environmentProvider;
    private final a1 module;

    private b1(a1 a1Var, tk0.j<Application> jVar, tk0.j<DLREnvironment> jVar2) {
        this.module = a1Var;
        this.applicationProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static b1 a(a1 a1Var, tk0.j<Application> jVar, tk0.j<DLREnvironment> jVar2) {
        return new b1(a1Var, jVar, jVar2);
    }

    public static my.a c(a1 a1Var, Application application, DLREnvironment dLREnvironment) {
        return (my.a) tk0.i.e(a1Var.c(application, dLREnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public my.a get() {
        return c(this.module, (Application) this.applicationProvider.get(), (DLREnvironment) this.environmentProvider.get());
    }
}
