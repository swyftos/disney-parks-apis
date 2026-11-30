package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory implements Factory<SingleCoroutineJobManager> {
    private final HawkeyeSingleCoroutineJobManagerModule module;

    private HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory(HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule) {
        this.module = hawkeyeSingleCoroutineJobManagerModule;
    }

    @Override // javax.inject.Provider
    public SingleCoroutineJobManager get() {
        return bindSingleCoroutineJobManager(this.module);
    }

    public static HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory create(HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule) {
        return new HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory(hawkeyeSingleCoroutineJobManagerModule);
    }

    public static SingleCoroutineJobManager bindSingleCoroutineJobManager(HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule) {
        return (SingleCoroutineJobManager) Preconditions.checkNotNullFromProvides(hawkeyeSingleCoroutineJobManagerModule.bindSingleCoroutineJobManager());
    }
}
