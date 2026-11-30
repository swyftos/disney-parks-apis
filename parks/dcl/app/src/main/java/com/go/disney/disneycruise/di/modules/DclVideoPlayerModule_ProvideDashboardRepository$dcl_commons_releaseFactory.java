package com.go.disney.disneycruise.di.modules;

import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.facility.repository.DashboardRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideDashboardRepository$dcl_commons_releaseFactory implements Factory<DashboardRepository> {
    private final Provider<AppVersionUtils> appVersionUtilsProvider;
    private final Provider<Database> databaseProvider;
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideDashboardRepository$dcl_commons_releaseFactory(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider, Provider<AppVersionUtils> provider2) {
        this.module = dclVideoPlayerModule;
        this.databaseProvider = provider;
        this.appVersionUtilsProvider = provider2;
    }

    @Override // javax.inject.Provider
    public DashboardRepository get() {
        return provideDashboardRepository$dcl_commons_release(this.module, this.databaseProvider.get(), this.appVersionUtilsProvider.get());
    }

    public static DclVideoPlayerModule_ProvideDashboardRepository$dcl_commons_releaseFactory create(DclVideoPlayerModule dclVideoPlayerModule, Provider<Database> provider, Provider<AppVersionUtils> provider2) {
        return new DclVideoPlayerModule_ProvideDashboardRepository$dcl_commons_releaseFactory(dclVideoPlayerModule, provider, provider2);
    }

    public static DashboardRepository provideDashboardRepository$dcl_commons_release(DclVideoPlayerModule dclVideoPlayerModule, Database database, AppVersionUtils appVersionUtils) {
        return (DashboardRepository) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideDashboardRepository$dcl_commons_release(database, appVersionUtils));
    }
}
