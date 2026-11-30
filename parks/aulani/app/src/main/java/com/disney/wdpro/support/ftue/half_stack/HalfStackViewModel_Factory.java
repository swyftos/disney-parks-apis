package com.disney.wdpro.support.ftue.half_stack;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class HalfStackViewModel_Factory implements Factory<HalfStackViewModel> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FtueActionHelper> ftueActionHelperProvider;
    private final Provider<PermissionsRepository> repositoryProvider;

    public HalfStackViewModel_Factory(Provider<PermissionsRepository> repositoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        this.repositoryProvider = repositoryProvider;
        this.ftueActionHelperProvider = ftueActionHelperProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HalfStackViewModel m101get() {
        return provideInstance(this.repositoryProvider, this.ftueActionHelperProvider, this.analyticsHelperProvider);
    }

    public static HalfStackViewModel provideInstance(Provider<PermissionsRepository> repositoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return new HalfStackViewModel((PermissionsRepository) repositoryProvider.get(), (FtueActionHelper) ftueActionHelperProvider.get(), (AnalyticsHelper) analyticsHelperProvider.get());
    }

    public static HalfStackViewModel_Factory create(Provider<PermissionsRepository> repositoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return new HalfStackViewModel_Factory(repositoryProvider, ftueActionHelperProvider, analyticsHelperProvider);
    }

    public static HalfStackViewModel newHalfStackViewModel(PermissionsRepository repository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        return new HalfStackViewModel(repository, ftueActionHelper, analyticsHelper);
    }
}
