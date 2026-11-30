package com.disney.wdpro.support;

import androidx.lifecycle.ViewModel;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueModule_ProvideFtueActivityViewModelFactory implements Factory<ViewModel> {
    private final FtueModule module;
    private final Provider<PermissionsRepository> repositoryProvider;

    public FtueModule_ProvideFtueActivityViewModelFactory(FtueModule module, Provider<PermissionsRepository> repositoryProvider) {
        this.module = module;
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewModel m3get() {
        return provideInstance(this.module, this.repositoryProvider);
    }

    public static ViewModel provideInstance(FtueModule module, Provider<PermissionsRepository> repositoryProvider) {
        return proxyProvideFtueActivityViewModel(module, (PermissionsRepository) repositoryProvider.get());
    }

    public static FtueModule_ProvideFtueActivityViewModelFactory create(FtueModule module, Provider<PermissionsRepository> repositoryProvider) {
        return new FtueModule_ProvideFtueActivityViewModelFactory(module, repositoryProvider);
    }

    public static ViewModel proxyProvideFtueActivityViewModel(FtueModule instance, PermissionsRepository repository) {
        return (ViewModel) Preconditions.checkNotNull(instance.provideFtueActivityViewModel(repository), "Cannot return null from a non-@Nullable @Provides method");
    }
}
