package com.disney.cruise.disneycruise.feature.dmuster.walkingdirections;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WalkingDirectionsNewRelicHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "getAppMetricsHelper", "()Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nWalkingDirectionsNewRelicHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkingDirectionsNewRelicHandler.kt\ncom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1863#2,2:57\n*S KotlinDebug\n*F\n+ 1 WalkingDirectionsNewRelicHandler.kt\ncom/disney/cruise/disneycruise/feature/dmuster/walkingdirections/WalkingDirectionsNewRelicHandler\n*L\n28#1:57,2\n*E\n"})
public final class WalkingDirectionsNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;

    @Inject
    public WalkingDirectionsNewRelicHandler(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.appMetricsHelper = appMetricsHelper;
    }
}
