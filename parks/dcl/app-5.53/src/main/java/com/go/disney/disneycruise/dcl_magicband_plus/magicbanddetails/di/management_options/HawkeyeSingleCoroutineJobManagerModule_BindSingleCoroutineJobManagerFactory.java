package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.SingleCoroutineJobManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory implements Factory<SingleCoroutineJobManager> {
    private final HawkeyeSingleCoroutineJobManagerModule module;

    private HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory(HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule) {
        this.module = hawkeyeSingleCoroutineJobManagerModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SingleCoroutineJobManager m984get() {
        return bindSingleCoroutineJobManager(this.module);
    }

    public static HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory create(HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule) {
        return new HawkeyeSingleCoroutineJobManagerModule_BindSingleCoroutineJobManagerFactory(hawkeyeSingleCoroutineJobManagerModule);
    }

    public static SingleCoroutineJobManager bindSingleCoroutineJobManager(HawkeyeSingleCoroutineJobManagerModule hawkeyeSingleCoroutineJobManagerModule) {
        return (SingleCoroutineJobManager) Preconditions.checkNotNullFromProvides(hawkeyeSingleCoroutineJobManagerModule.bindSingleCoroutineJobManager());
    }
}
