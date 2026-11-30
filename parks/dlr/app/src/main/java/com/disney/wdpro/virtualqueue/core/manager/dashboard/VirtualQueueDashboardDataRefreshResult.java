package com.disney.wdpro.virtualqueue.core.manager.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardDataRefreshResult;", "", "success", "", "dataModel", "Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardDataModel;", "<init>", "(ZLcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardDataModel;)V", "getSuccess", "()Z", "getDataModel", "()Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardDataModel;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueDashboardDataRefreshResult {
    public static final int $stable = 8;

    @NotNull
    private final VirtualQueueDashboardDataModel dataModel;
    private final boolean success;

    public VirtualQueueDashboardDataRefreshResult(boolean z, @NotNull VirtualQueueDashboardDataModel virtualQueueDashboardDataModel) {
        Intrinsics.checkNotNullParameter(virtualQueueDashboardDataModel, "dataModel");
        this.success = z;
        this.dataModel = virtualQueueDashboardDataModel;
    }

    @NotNull
    public final VirtualQueueDashboardDataModel getDataModel() {
        return this.dataModel;
    }

    public final boolean getSuccess() {
        return this.success;
    }
}
