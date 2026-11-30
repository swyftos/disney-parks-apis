package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import javax.inject.Inject;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class DaySelectorViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final DaySelectorRepository repository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public DaySelectorViewModelFactory(Application application, DaySelectorRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        this.application = application;
        this.repository = repository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (DaySelectorViewModel.class.isAssignableFrom(modelClass)) {
            return new DaySelectorViewModel(this.application, this.repository, this.refreshSchedulerLiveData);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
