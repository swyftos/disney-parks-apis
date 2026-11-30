package com.disney.wdpro.mmdp.changetheme.di;

import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeDesignConfigurationModule_ProvideOverrideIsActiveFlag$mmdp_lib_releaseFactory implements e<Boolean> {
    private final MmdpChangeDesignConfigurationModule module;
    private final j<MmdpSecretConfig> secretConfigProvider;

    private MmdpChangeDesignConfigurationModule_ProvideOverrideIsActiveFlag$mmdp_lib_releaseFactory(MmdpChangeDesignConfigurationModule mmdpChangeDesignConfigurationModule, j<MmdpSecretConfig> jVar) {
        this.module = mmdpChangeDesignConfigurationModule;
        this.secretConfigProvider = jVar;
    }

    public static MmdpChangeDesignConfigurationModule_ProvideOverrideIsActiveFlag$mmdp_lib_releaseFactory create(MmdpChangeDesignConfigurationModule mmdpChangeDesignConfigurationModule, j<MmdpSecretConfig> jVar) {
        return new MmdpChangeDesignConfigurationModule_ProvideOverrideIsActiveFlag$mmdp_lib_releaseFactory(mmdpChangeDesignConfigurationModule, jVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Boolean m24get() {
        return Boolean.valueOf(this.module.provideOverrideIsActiveFlag$mmdp_lib_release((MmdpSecretConfig) this.secretConfigProvider.get()));
    }
}
