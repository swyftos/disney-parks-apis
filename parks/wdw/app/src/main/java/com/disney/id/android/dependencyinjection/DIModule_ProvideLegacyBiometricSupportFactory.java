package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.biometrics.V4BiometricSupport;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes32.dex */
public final class DIModule_ProvideLegacyBiometricSupportFactory implements e<V4BiometricSupport> {
    private final DIModule module;

    private DIModule_ProvideLegacyBiometricSupportFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideLegacyBiometricSupportFactory create(DIModule dIModule) {
        return new DIModule_ProvideLegacyBiometricSupportFactory(dIModule);
    }

    public static V4BiometricSupport provideLegacyBiometricSupport(DIModule dIModule) {
        return (V4BiometricSupport) i.e(dIModule.provideLegacyBiometricSupport());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public V4BiometricSupport m78get() {
        return provideLegacyBiometricSupport(this.module);
    }
}
