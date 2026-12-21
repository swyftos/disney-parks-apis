package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HowDoesItWorkViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final HowDoesItWorkUseCasesImpl howDoesItWorkUseCases;

    public HowDoesItWorkViewModelFactory(Application application, HowDoesItWorkUseCasesImpl howDoesItWorkUseCases) {
        this.application = application;
        this.howDoesItWorkUseCases = howDoesItWorkUseCases;
    }

    public HowDoesItWorkViewModel create(Class modelClass) {
        return new HowDoesItWorkViewModel(this.application, this.howDoesItWorkUseCases);
    }
}
