package com.disney.id.android.dagger;

import com.disney.id.android.BiometricSupport;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideBiometricSupportFactory implements e<BiometricSupport> {
    private final OneIDModule module;

    public OneIDModule_ProvideBiometricSupportFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideBiometricSupportFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideBiometricSupportFactory(oneIDModule);
    }

    public static BiometricSupport provideBiometricSupport(OneIDModule oneIDModule) {
        return (BiometricSupport) i.e(oneIDModule.provideBiometricSupport());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BiometricSupport m137get() {
        return provideBiometricSupport(this.module);
    }
}
