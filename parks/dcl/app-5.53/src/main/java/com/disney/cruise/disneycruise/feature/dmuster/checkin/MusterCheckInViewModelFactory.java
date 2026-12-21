package com.disney.cruise.disneycruise.feature.dmuster.checkin;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterCheckInViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010H\u0016¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "musterCheckInAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInAnalytics;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "musterDrillRepository", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "appFlowControlPreferences", "Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;", "<init>", "(Lcom/disney/cruise/disneycruise/feature/dmuster/checkin/MusterCheckInAnalytics;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;Lcom/disney/cruise/disneycruise/cache/AppFlowControlPreferences;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterCheckInViewModelFactory implements ViewModelProvider.Factory {
    private final AppFlowControlPreferences appFlowControlPreferences;
    private final AppMetricsHelper appMetricsHelper;
    private final MusterCheckInAnalytics musterCheckInAnalytics;
    private final MusterDrillRepository musterDrillRepository;

    public MusterCheckInViewModelFactory(MusterCheckInAnalytics musterCheckInAnalytics, AppMetricsHelper appMetricsHelper, MusterDrillRepository musterDrillRepository, AppFlowControlPreferences appFlowControlPreferences) {
        Intrinsics.checkNotNullParameter(musterCheckInAnalytics, "musterCheckInAnalytics");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        Intrinsics.checkNotNullParameter(appFlowControlPreferences, "appFlowControlPreferences");
        this.musterCheckInAnalytics = musterCheckInAnalytics;
        this.appMetricsHelper = appMetricsHelper;
        this.musterDrillRepository = musterDrillRepository;
        this.appFlowControlPreferences = appFlowControlPreferences;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(MusterCheckInViewModel.class)) {
            return new MusterCheckInViewModel(this.musterCheckInAnalytics, this.appMetricsHelper, this.musterDrillRepository, this.appFlowControlPreferences);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
