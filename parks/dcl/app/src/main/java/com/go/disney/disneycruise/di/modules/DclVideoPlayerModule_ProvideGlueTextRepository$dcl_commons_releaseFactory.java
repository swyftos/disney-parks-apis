package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.facility.repository.GlueTextRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideGlueTextRepository$dcl_commons_releaseFactory implements Factory<GlueTextRepository> {
    private final Provider<Database> databaseProvider;
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideGlueTextRepository$dcl_commons_releaseFactory(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider) {
        this.module = dclVideoPlayerModule;
        this.databaseProvider = provider;
    }

    @Override // javax.inject.Provider
    public GlueTextRepository get() {
        return provideGlueTextRepository$dcl_commons_release(this.module, this.databaseProvider.get());
    }

    public static DclVideoPlayerModule_ProvideGlueTextRepository$dcl_commons_releaseFactory create(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider) {
        return new DclVideoPlayerModule_ProvideGlueTextRepository$dcl_commons_releaseFactory(dclVideoPlayerModule, provider);
    }

    public static GlueTextRepository provideGlueTextRepository$dcl_commons_release(DclVideoPlayerModule dclVideoPlayerModule, Database database) {
        return (GlueTextRepository) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideGlueTextRepository$dcl_commons_release(database));
    }
}
