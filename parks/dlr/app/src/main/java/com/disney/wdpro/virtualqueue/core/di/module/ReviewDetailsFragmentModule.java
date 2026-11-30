package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.router.VQTripsFeatureFlag;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.create_party.CreatePartyMainAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/ReviewDetailsFragmentModule;", "", "<init>", "()V", "Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;", "provideIneligibleGuestAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;)Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;", "provideIneligibleGuestAdapterFactory", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;", "tripsFeatureFlag", "Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/virtualqueue/core/router/VQTripsFeatureFlag;)Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;", "provideSelectLinkedGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "selectLinkedGuestAdapter", "ineligibleGuestAdapter", "Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "provideCreatePartyMainAdapterFactory$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/ui/common/LinkedGuestUtils;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/common/SelectLinkedGuestAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/common/IneligibleGuestAdapter$Factory;)Lcom/disney/wdpro/virtualqueue/ui/create_party/CreatePartyMainAdapter$Factory;", "provideCreatePartyMainAdapterFactory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewDetailsFragmentModule {
    public static final int $stable = 0;

    @NotNull
    public final CreatePartyMainAdapter.Factory provideCreatePartyMainAdapterFactory$virtual_queue_lib_release(@NotNull LinkedGuestUtils linkedGuestUtils, @NotNull n parkAppConfiguration, @NotNull FacilityUtils facilityUtils, @NotNull SelectLinkedGuestAdapter.Factory selectLinkedGuestAdapter, @NotNull IneligibleGuestAdapter.Factory ineligibleGuestAdapter) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(selectLinkedGuestAdapter, "selectLinkedGuestAdapter");
        Intrinsics.checkNotNullParameter(ineligibleGuestAdapter, "ineligibleGuestAdapter");
        return new CreatePartyMainAdapter.Factory(linkedGuestUtils, parkAppConfiguration, facilityUtils, selectLinkedGuestAdapter, ineligibleGuestAdapter);
    }

    @NotNull
    public final IneligibleGuestAdapter.Factory provideIneligibleGuestAdapterFactory$virtual_queue_lib_release(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        return new IneligibleGuestAdapter.Factory(linkedGuestUtils);
    }

    @NotNull
    public final SelectLinkedGuestAdapter.Factory provideSelectLinkedGuestAdapterFactory$virtual_queue_lib_release(@NotNull n parkAppConfiguration, @NotNull LinkedGuestUtils linkedGuestUtils, @NotNull VQTripsFeatureFlag tripsFeatureFlag) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        Intrinsics.checkNotNullParameter(tripsFeatureFlag, "tripsFeatureFlag");
        return new SelectLinkedGuestAdapter.Factory(parkAppConfiguration, linkedGuestUtils, tripsFeatureFlag);
    }
}
