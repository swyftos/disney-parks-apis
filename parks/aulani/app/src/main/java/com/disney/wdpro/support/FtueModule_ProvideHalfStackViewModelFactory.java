package com.disney.wdpro.support;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import com.disney.wdpro.support.ftue.FtueActionHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueModule_ProvideHalfStackViewModelFactory implements Factory<ViewModel> {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<FtueActionHelper> ftueActionHelperProvider;
    private final FtueModule module;
    private final Provider<PermissionsRepository> repositoryProvider;

    public FtueModule_ProvideHalfStackViewModelFactory(FtueModule module, Provider<PermissionsRepository> repositoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
        this.ftueActionHelperProvider = ftueActionHelperProvider;
        this.analyticsHelperProvider = analyticsHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewModel m5get() {
        return provideInstance(this.module, this.repositoryProvider, this.ftueActionHelperProvider, this.analyticsHelperProvider);
    }

    public static ViewModel provideInstance(FtueModule module, Provider<PermissionsRepository> repositoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return proxyProvideHalfStackViewModel(module, (PermissionsRepository) repositoryProvider.get(), (FtueActionHelper) ftueActionHelperProvider.get(), (AnalyticsHelper) analyticsHelperProvider.get());
    }

    public static FtueModule_ProvideHalfStackViewModelFactory create(FtueModule module, Provider<PermissionsRepository> repositoryProvider, Provider<FtueActionHelper> ftueActionHelperProvider, Provider<AnalyticsHelper> analyticsHelperProvider) {
        return new FtueModule_ProvideHalfStackViewModelFactory(module, repositoryProvider, ftueActionHelperProvider, analyticsHelperProvider);
    }

    public static ViewModel proxyProvideHalfStackViewModel(FtueModule instance, PermissionsRepository repository, FtueActionHelper ftueActionHelper, AnalyticsHelper analyticsHelper) {
        return (ViewModel) Preconditions.checkNotNull(instance.provideHalfStackViewModel(repository, ftueActionHelper, analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }
}
