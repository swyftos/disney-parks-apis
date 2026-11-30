package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.core.biometrics.BiometricSupport;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class DIModule_ProvideBiometricSupportFactory implements e<BiometricSupport> {
    private final j<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideBiometricSupportFactory(DIModule dIModule, j<Context> jVar) {
        this.module = dIModule;
        this.appContextProvider = jVar;
    }

    public static DIModule_ProvideBiometricSupportFactory create(DIModule dIModule, j<Context> jVar) {
        return new DIModule_ProvideBiometricSupportFactory(dIModule, jVar);
    }

    public static BiometricSupport provideBiometricSupport(DIModule dIModule, Context context) {
        return (BiometricSupport) i.e(dIModule.provideBiometricSupport(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BiometricSupport m62get() {
        return provideBiometricSupport(this.module, (Context) this.appContextProvider.get());
    }
}
