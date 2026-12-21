package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.athome.data.CountdownClockData;
import javax.inject.Inject;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CountdownClockViewModelFactory implements ViewModelProvider.Factory {
    private final CountdownClockData countdownClockData;

    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public CountdownClockViewModelFactory(CountdownClockData countdownClockData) {
        this.countdownClockData = countdownClockData;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (CountdownClockViewModel.class.isAssignableFrom(modelClass)) {
            return new CountdownClockViewModel(this.countdownClockData);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
