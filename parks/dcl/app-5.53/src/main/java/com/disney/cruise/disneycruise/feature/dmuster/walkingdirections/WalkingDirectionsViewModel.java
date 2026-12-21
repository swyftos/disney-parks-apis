package com.disney.cruise.disneycruise.feature.dmuster.walkingdirections;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MusterDrillAnalytics;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WalkingDirectionsViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "walkingDirectionsAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "walkingDirectionsNewRelicHandler", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;)V", "Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "getWalkingDirectionsAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MusterDrillAnalytics;", "Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "getWalkingDirectionsNewRelicHandler", "()Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "_directionsLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "_titleLiveData", "_titleAccessibilityLiveData", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nWalkingDirectionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkingDirectionsViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1872#2,2:105\n1567#2:107\n1598#2,4:108\n1872#2,3:112\n1874#2:115\n*S KotlinDebug\n*F\n+ 1 WalkingDirectionsViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsViewModel\n*L\n65#1:105,2\n72#1:107\n72#1:108,4\n84#1:112,3\n65#1:115\n*E\n"})
public final class WalkingDirectionsViewModel extends ViewModel {
    private MutableLiveData<List<RecyclerViewType>> _directionsLiveData;
    private MutableLiveData<String> _titleAccessibilityLiveData;
    private MutableLiveData<String> _titleLiveData;
    private final MusterDrillAnalytics walkingDirectionsAnalytics;
    private final WalkingDirectionsNewRelicHandler walkingDirectionsNewRelicHandler;

    @Inject
    public WalkingDirectionsViewModel(MusterDrillAnalytics musterDrillAnalytics, WalkingDirectionsNewRelicHandler walkingDirectionsNewRelicHandler) {
        Intrinsics.checkNotNullParameter(musterDrillAnalytics, "walkingDirectionsAnalytics");
        Intrinsics.checkNotNullParameter(walkingDirectionsNewRelicHandler, "walkingDirectionsNewRelicHandler");
        this.walkingDirectionsAnalytics = musterDrillAnalytics;
        this.walkingDirectionsNewRelicHandler = walkingDirectionsNewRelicHandler;
        this._directionsLiveData = new MutableLiveData<>();
        this._titleLiveData = new MutableLiveData<>();
        this._titleAccessibilityLiveData = new MutableLiveData<>();
    }
}
