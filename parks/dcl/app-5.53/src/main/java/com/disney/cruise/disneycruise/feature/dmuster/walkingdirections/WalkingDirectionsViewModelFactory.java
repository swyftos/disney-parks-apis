package com.disney.cruise.disneycruise.feature.dmuster.walkingdirections;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalkingDirectionsViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "landingAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "walkingDirectionsNewRelicHandler", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "getLandingAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "getWalkingDirectionsNewRelicHandler", "()Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class WalkingDirectionsViewModelFactory implements ViewModelProvider.Factory {
    private final MusterDrillAnalytics landingAnalytics;
    private final WalkingDirectionsNewRelicHandler walkingDirectionsNewRelicHandler;

    public WalkingDirectionsViewModelFactory(MusterDrillAnalytics musterDrillAnalytics, WalkingDirectionsNewRelicHandler walkingDirectionsNewRelicHandler) {
        Intrinsics.checkNotNullParameter(musterDrillAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(walkingDirectionsNewRelicHandler, "walkingDirectionsNewRelicHandler");
        this.landingAnalytics = musterDrillAnalytics;
        this.walkingDirectionsNewRelicHandler = walkingDirectionsNewRelicHandler;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(WalkingDirectionsViewModel.class)) {
            return new WalkingDirectionsViewModel(this.landingAnalytics, this.walkingDirectionsNewRelicHandler);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
