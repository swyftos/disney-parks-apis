package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel;

import android.app.Application;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaySelectorViewModelFactory_Factory implements Factory<DaySelectorViewModelFactory> {
    private final Provider<Application> applicationProvider;
    private final Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider;
    private final Provider<DaySelectorRepository> repositoryProvider;

    private DaySelectorViewModelFactory_Factory(Provider<Application> applicationProvider, Provider<DaySelectorRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider) {
        this.applicationProvider = applicationProvider;
        this.repositoryProvider = repositoryProvider;
        this.refreshSchedulerLiveDataProvider = refreshSchedulerLiveDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DaySelectorViewModelFactory m1256get() {
        return newInstance((Application) this.applicationProvider.get(), (DaySelectorRepository) this.repositoryProvider.get(), (RefreshSchedulerLiveData) this.refreshSchedulerLiveDataProvider.get());
    }

    public static DaySelectorViewModelFactory_Factory create(Provider<Application> applicationProvider, Provider<DaySelectorRepository> repositoryProvider, Provider<RefreshSchedulerLiveData> refreshSchedulerLiveDataProvider) {
        return new DaySelectorViewModelFactory_Factory(applicationProvider, repositoryProvider, refreshSchedulerLiveDataProvider);
    }

    public static DaySelectorViewModelFactory newInstance(Application application, DaySelectorRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        return new DaySelectorViewModelFactory(application, repository, refreshSchedulerLiveData);
    }
}
