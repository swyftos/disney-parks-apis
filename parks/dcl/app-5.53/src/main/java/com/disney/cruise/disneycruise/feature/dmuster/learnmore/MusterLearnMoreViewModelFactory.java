package com.disney.cruise.disneycruise.feature.dmuster.learnmore;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterLearnMoreViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/learnmore/MusterLearnMoreViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "learnMoreAnalytics", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "getLearnMoreAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterLearnMoreViewModelFactory implements ViewModelProvider.Factory {
    private final MusterDrillAnalytics learnMoreAnalytics;

    public MusterLearnMoreViewModelFactory(MusterDrillAnalytics musterDrillAnalytics) {
        Intrinsics.checkNotNullParameter(musterDrillAnalytics, "learnMoreAnalytics");
        this.learnMoreAnalytics = musterDrillAnalytics;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(MusterLearnMoreViewModel.class)) {
            return new MusterLearnMoreViewModel(this.learnMoreAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
