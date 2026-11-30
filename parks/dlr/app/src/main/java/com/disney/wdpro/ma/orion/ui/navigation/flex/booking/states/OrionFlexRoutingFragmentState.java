package com.disney.wdpro.ma.orion.ui.navigation.flex.booking.states;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.OrionFlexBookingRoutingFragment;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/states/OrionFlexRoutingFragmentState;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;", "config", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;)V", "getScreen", "()Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/aligator/c;)V", "", "shouldExcludeFromNavHistory", "()Z", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/OrionFlexBookingRoutingFragment$Companion$OrionFlexBookingRoutingFragmentNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexRoutingFragmentState implements MANavigationState<OrionNavigationScreenType> {
    public static final int $stable = 8;

    @NotNull
    private final OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData config;

    public OrionFlexRoutingFragmentState(@NotNull OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData orionFlexBookingRoutingFragmentNavData) {
        Intrinsics.checkNotNullParameter(orionFlexBookingRoutingFragmentNavData, "config");
        this.config = orionFlexBookingRoutingFragmentNavData;
    }

    @NotNull
    public final OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData getConfig() {
        return this.config;
    }

    public void navigate(@NotNull c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.v(OrionFlexBookingRoutingFragment.INSTANCE.createNewInstance(this.config)).m().navigate();
    }

    public boolean shouldExcludeFromNavHistory() {
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: getScreen, reason: merged with bridge method [inline-methods] */
    public OrionNavigationScreenType m478getScreen() {
        return OrionNavigationScreenType.FLEX_ROUTING;
    }
}
