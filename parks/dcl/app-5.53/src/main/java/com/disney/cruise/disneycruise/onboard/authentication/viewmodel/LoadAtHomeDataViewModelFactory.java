package com.disney.cruise.disneycruise.onboard.authentication.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.PrePopulationAnalytics;
import com.go.disney.disneycruise.biometrics.BiometricsManager;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadAtHomeDataViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "atHomeToOnboardEmbarking", "Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;", "biometricsManager", "Lcom/go/disney/disneycruise/biometrics/BiometricsManager;", "prePopulationAnalytics", "Lcom/disney/cruise/disneycruise/analytics/PrePopulationAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/embarking/AtHomeToOnboardEmbarking;Lcom/go/disney/disneycruise/biometrics/BiometricsManager;Lcom/disney/cruise/disneycruise/analytics/PrePopulationAnalytics;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LoadAtHomeDataViewModelFactory implements ViewModelProvider.Factory {
    private final AtHomeToOnboardEmbarking atHomeToOnboardEmbarking;
    private final BiometricsManager biometricsManager;
    private final PrePopulationAnalytics prePopulationAnalytics;

    @Inject
    public LoadAtHomeDataViewModelFactory(AtHomeToOnboardEmbarking atHomeToOnboardEmbarking, BiometricsManager biometricsManager, PrePopulationAnalytics prePopulationAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeToOnboardEmbarking, "atHomeToOnboardEmbarking");
        Intrinsics.checkNotNullParameter(biometricsManager, "biometricsManager");
        Intrinsics.checkNotNullParameter(prePopulationAnalytics, "prePopulationAnalytics");
        this.atHomeToOnboardEmbarking = atHomeToOnboardEmbarking;
        this.biometricsManager = biometricsManager;
        this.prePopulationAnalytics = prePopulationAnalytics;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (LoadAtHomeDataViewModel.class.isAssignableFrom(modelClass)) {
            return new LoadAtHomeDataViewModel(this.atHomeToOnboardEmbarking, this.biometricsManager, this.prePopulationAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
