package com.disney.wdpro.park.dashboard.module.onboarding.client;

import android.content.Context;
import com.disney.wdpro.support.permissions.a0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f implements tk0.e<e> {
    private final j<Context> contextProvider;
    private final j<a0> permissionsUtilProvider;

    private f(j<Context> jVar, j<a0> jVar2) {
        this.contextProvider = jVar;
        this.permissionsUtilProvider = jVar2;
    }

    public static f a(j<Context> jVar, j<a0> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(Context context, a0 a0Var) {
        return new e(context, a0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.contextProvider.get(), (a0) this.permissionsUtilProvider.get());
    }
}
