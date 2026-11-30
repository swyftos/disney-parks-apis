package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideExperienceRepository$dcl_commons_releaseFactory implements Factory<ExperienceRepository> {
    private final Provider<Database> databaseProvider;
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideExperienceRepository$dcl_commons_releaseFactory(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider) {
        this.module = dclVideoPlayerModule;
        this.databaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public ExperienceRepository get() {
        return provideExperienceRepository$dcl_commons_release(this.module, this.databaseProvider.get());
    }

    public static DclVideoPlayerModule_ProvideExperienceRepository$dcl_commons_releaseFactory create(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider) {
        return new DclVideoPlayerModule_ProvideExperienceRepository$dcl_commons_releaseFactory(dclVideoPlayerModule, provider);
    }

    public static ExperienceRepository provideExperienceRepository$dcl_commons_release(DclVideoPlayerModule dclVideoPlayerModule, Database database) {
        return (ExperienceRepository) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideExperienceRepository$dcl_commons_release(database));
    }
}
