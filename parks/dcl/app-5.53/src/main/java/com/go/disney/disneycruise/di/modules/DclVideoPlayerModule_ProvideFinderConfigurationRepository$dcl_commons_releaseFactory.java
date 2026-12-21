package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.facility.repository.FinderConfigurationRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclVideoPlayerModule_ProvideFinderConfigurationRepository$dcl_commons_releaseFactory implements Factory<FinderConfigurationRepository> {
    private final Provider<Database> databaseProvider;
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideFinderConfigurationRepository$dcl_commons_releaseFactory(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider) {
        this.module = dclVideoPlayerModule;
        this.databaseProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FinderConfigurationRepository m1121get() {
        return provideFinderConfigurationRepository$dcl_commons_release(this.module, (Database) this.databaseProvider.get());
    }

    public static DclVideoPlayerModule_ProvideFinderConfigurationRepository$dcl_commons_releaseFactory create(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider) {
        return new DclVideoPlayerModule_ProvideFinderConfigurationRepository$dcl_commons_releaseFactory(dclVideoPlayerModule, provider);
    }

    public static FinderConfigurationRepository provideFinderConfigurationRepository$dcl_commons_release(DclVideoPlayerModule dclVideoPlayerModule, Database database) {
        return (FinderConfigurationRepository) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideFinderConfigurationRepository$dcl_commons_release(database));
    }
}
