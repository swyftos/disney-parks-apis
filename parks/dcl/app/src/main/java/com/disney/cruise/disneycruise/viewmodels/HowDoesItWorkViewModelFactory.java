package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
