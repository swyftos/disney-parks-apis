package com.disney.cruise.disneycruise.feature.dmuster;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.cruise.disneycruise.feature.dmuster.repositories.MusterDrillRepository;
import com.go.disney.disneycruise.util.ResourceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterLandingViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "landingAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "musterLandingNewRelicHandler", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "resourceProvider", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "musterDrillRepository", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;)V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "getLandingAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "getMusterLandingNewRelicHandler", "()Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingNewRelicHandler;", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "getResourceProvider", "()Lcom/go/disney/disneycruise/util/ResourceProvider;", "Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "getMusterDrillRepository", "()Lcom/disney/cruise/disneycruise/feature/dmuster/repositories/MusterDrillRepository;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterLandingViewModelFactory implements ViewModelProvider.Factory {
    private final MusterDrillAnalytics landingAnalytics;
    private final MusterDrillRepository musterDrillRepository;
    private final MusterLandingNewRelicHandler musterLandingNewRelicHandler;
    private final ResourceProvider resourceProvider;

    public MusterLandingViewModelFactory(MusterDrillAnalytics musterDrillAnalytics, MusterLandingNewRelicHandler musterLandingNewRelicHandler, ResourceProvider resourceProvider, MusterDrillRepository musterDrillRepository) {
        Intrinsics.checkNotNullParameter(musterDrillAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(musterLandingNewRelicHandler, "musterLandingNewRelicHandler");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(musterDrillRepository, "musterDrillRepository");
        this.landingAnalytics = musterDrillAnalytics;
        this.musterLandingNewRelicHandler = musterLandingNewRelicHandler;
        this.resourceProvider = resourceProvider;
        this.musterDrillRepository = musterDrillRepository;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(MusterLandingViewModel.class)) {
            return new MusterLandingViewModel(this.landingAnalytics, this.musterLandingNewRelicHandler, this.resourceProvider, this.musterDrillRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
