package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.leave_queue.LeaveQueueMainAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/LeaveQueueFragmentModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "tripsFeatureFlag", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;)Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "provideSelectLinkedGuestAdapterFactory", "selectLinkedGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/leave_queue/LeaveQueueMainAdapter$Factory;", "provideLeaveQueueMainAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;)Lcom/disney/wdpro/virtualqueue/ui/leave_queue/LeaveQueueMainAdapter$Factory;", "provideLeaveQueueMainAdapterFactory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LeaveQueueFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final LeaveQueueMainAdapter.Factory provideLeaveQueueMainAdapterFactory$virtual_queue_lib_release(@NotNull LinkedGuestUtils linkedGuestUtils, @NotNull SelectLinkedGuestAdapter.Factory selectLinkedGuestAdapterFactory) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(selectLinkedGuestAdapterFactory, "selectLinkedGuestAdapterFactory");
        return new LeaveQueueMainAdapter.Factory(linkedGuestUtils, selectLinkedGuestAdapterFactory);
    }

    @NotNull
    public final SelectLinkedGuestAdapter.Factory provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(@NotNull n parkAppConfiguration, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull VQTripsFeatureFlag tripsFeatureFlag) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(tripsFeatureFlag, "tripsFeatureFlag");
        return new SelectLinkedGuestAdapter.Factory(parkAppConfiguration, linkedGuestUtils, tripsFeatureFlag);
    }
}
