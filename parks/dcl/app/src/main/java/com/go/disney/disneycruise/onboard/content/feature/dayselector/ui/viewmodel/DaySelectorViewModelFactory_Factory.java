package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel;

import android.app.Application;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DaySelectorViewModelFactory_Factory implements Factory<DaySelectorViewModelFactory> {
    private final Provider<Application> applicationProvider;
    private final Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider;
    private final Provider<DaySelectorRepository> repositoryProvider;

    private DaySelectorViewModelFactory_Factory(Provider<Application> applicationProvider, Provider<DaySelectorRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider) {
        this.applicationProvider = applicationProvider;
        this.repositoryProvider = repositoryProvider;
        this.refreshSchedulerLiveDataProvider = refreshSchedulerLiveDataProvider;
    }

    @Override // javax.inject.Provider
    public DaySelectorViewModelFactory get() {
        return newInstance(this.applicationProvider.get(), this.repositoryProvider.get(), this.refreshSchedulerLiveDataProvider.get());
    }

    public static DaySelectorViewModelFactory_Factory create(Provider<Application> applicationProvider, Provider<DaySelectorRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider) {
        return new DaySelectorViewModelFactory_Factory(applicationProvider, repositoryProvider, refreshSchedulerLiveDataProvider);
    }

    public static DaySelectorViewModelFactory newInstance(Application application, DaySelectorRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        return new DaySelectorViewModelFactory(application, repository, refreshSchedulerLiveData);
    }
}
