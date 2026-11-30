package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCasesImpl;

/* JADX INFO: loaded from: classes3.dex */
public class VacationPlanningDeskRefactorViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final FutureCruiseLandingUseCasesImpl futureCruiseLandingUseCases;

    public VacationPlanningDeskRefactorViewModelFactory(Application application, FutureCruiseLandingUseCasesImpl futureCruiseLandingUseCases) {
        this.application = application;
        this.futureCruiseLandingUseCases = futureCruiseLandingUseCases;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public VacationPlanningDeskRefactorViewModel create(Class modelClass) {
        return new VacationPlanningDeskRefactorViewModel(this.application, this.futureCruiseLandingUseCases);
    }
}
