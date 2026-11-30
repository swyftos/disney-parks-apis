package com.disney.wdpro.recommender.core.manager.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataRefreshResult;", "", "success", "", "dataModel", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataModel;", "<init>", "(ZLcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataModel;)V", "getSuccess", "()Z", "getDataModel", "()Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderVirtualQueueDashboardDataModel;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderVirtualQueueDashboardDataRefreshResult {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderVirtualQueueDashboardDataModel dataModel;
    private final boolean success;

    public RecommenderVirtualQueueDashboardDataRefreshResult(boolean z, @NotNull RecommenderVirtualQueueDashboardDataModel recommenderVirtualQueueDashboardDataModel) {
        Intrinsics.checkNotNullParameter(recommenderVirtualQueueDashboardDataModel, "dataModel");
        this.success = z;
        this.dataModel = recommenderVirtualQueueDashboardDataModel;
    }

    @NotNull
    public final RecommenderVirtualQueueDashboardDataModel getDataModel() {
        return this.dataModel;
    }

    public final boolean getSuccess() {
        return this.success;
    }
}
