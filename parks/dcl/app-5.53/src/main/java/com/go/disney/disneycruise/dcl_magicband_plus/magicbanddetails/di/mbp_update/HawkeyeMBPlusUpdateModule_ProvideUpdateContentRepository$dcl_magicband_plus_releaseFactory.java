package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update;

import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContent;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMBPlusUpdateModule_ProvideUpdateContentRepository$dcl_magicband_plus_releaseFactory implements Factory<HawkeyeContentRepository<HawkeyeMbpUpdateContent>> {
    private final Provider<AssemblyServiceApiClient> clientProvider;
    private final HawkeyeMBPlusUpdateModule module;

    private HawkeyeMBPlusUpdateModule_ProvideUpdateContentRepository$dcl_magicband_plus_releaseFactory(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, Provider<AssemblyServiceApiClient> provider) {
        this.module = hawkeyeMBPlusUpdateModule;
        this.clientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeContentRepository<HawkeyeMbpUpdateContent> m999get() {
        return provideUpdateContentRepository$dcl_magicband_plus_release(this.module, (AssemblyServiceApiClient) this.clientProvider.get());
    }

    public static HawkeyeMBPlusUpdateModule_ProvideUpdateContentRepository$dcl_magicband_plus_releaseFactory create(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, Provider<AssemblyServiceApiClient> provider) {
        return new HawkeyeMBPlusUpdateModule_ProvideUpdateContentRepository$dcl_magicband_plus_releaseFactory(hawkeyeMBPlusUpdateModule, provider);
    }

    public static HawkeyeContentRepository<HawkeyeMbpUpdateContent> provideUpdateContentRepository$dcl_magicband_plus_release(HawkeyeMBPlusUpdateModule hawkeyeMBPlusUpdateModule, AssemblyServiceApiClient assemblyServiceApiClient) {
        return (HawkeyeContentRepository) Preconditions.checkNotNullFromProvides(hawkeyeMBPlusUpdateModule.provideUpdateContentRepository$dcl_magicband_plus_release(assemblyServiceApiClient));
    }
}
