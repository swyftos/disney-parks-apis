package com.go.disney.disneycruise.onboard.content.feature.dayselector.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.DaySelectorRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import javax.inject.Inject;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DaySelectorViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final DaySelectorRepository repository;

    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public DaySelectorViewModelFactory(Application application, DaySelectorRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        this.application = application;
        this.repository = repository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (DaySelectorViewModel.class.isAssignableFrom(modelClass)) {
            return new DaySelectorViewModel(this.application, this.repository, this.refreshSchedulerLiveData);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
