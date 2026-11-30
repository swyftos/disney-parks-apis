package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.athome.data.CountdownClockData;
import javax.inject.Inject;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class CountdownClockViewModelFactory implements ViewModelProvider.Factory {
    private final CountdownClockData countdownClockData;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public CountdownClockViewModelFactory(CountdownClockData countdownClockData) {
        this.countdownClockData = countdownClockData;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (CountdownClockViewModel.class.isAssignableFrom(modelClass)) {
            return new CountdownClockViewModel(this.countdownClockData);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
