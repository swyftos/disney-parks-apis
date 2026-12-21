package com.disney.cruise.disneycruise.feature.dmuster.map;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterMapViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "landingAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "musterMapNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "musterDrillRepository", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "getLandingAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "getMusterMapNewRelicHandler", "()Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapNewRelicHandler;", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "getMusterDrillRepository", "()Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterMapViewModelFactory implements ViewModelProvider.Factory {
    private final MusterDrillAnalytics landingAnalytics;
    private final MusterDrillRepository musterDrillRepository;
    private final MusterMapNewRelicHandler musterMapNewRelicHandler;

    public MusterMapViewModelFactory(MusterDrillAnalytics musterDrillAnalytics, MusterMapNewRelicHandler musterMapNewRelicHandler, MusterDrillRepository musterDrillRepository) {
        Intrinsics.checkNotNullParameter(musterDrillAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(musterMapNewRelicHandler, "musterMapNewRelicHandler");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        this.landingAnalytics = musterDrillAnalytics;
        this.musterMapNewRelicHandler = musterMapNewRelicHandler;
        this.musterDrillRepository = musterDrillRepository;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(MusterMapViewModel.class)) {
            return new MusterMapViewModel(this.landingAnalytics, this.musterMapNewRelicHandler, this.musterDrillRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
