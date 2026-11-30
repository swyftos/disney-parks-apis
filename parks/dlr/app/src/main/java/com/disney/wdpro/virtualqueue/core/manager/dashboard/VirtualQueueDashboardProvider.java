package com.disney.wdpro.virtualqueue.core.manager.dashboard;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardProvider;", "", "getVirtualQueueDashboardDataModel", "", "callback", "Lcom/disney/wdpro/virtualqueue/core/manager/dashboard/VirtualQueueDashboardListener;", "isOnProperty", "", "()Z", "setOnProperty", "(Z)V", "isLoggedIn", "setLoggedIn", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VirtualQueueDashboardProvider {
    void getVirtualQueueDashboardDataModel(@NotNull VirtualQueueDashboardListener callback);

    boolean isLoggedIn();

    boolean isOnProperty();

    void setLoggedIn(boolean z);

    void setOnProperty(boolean z);
}
