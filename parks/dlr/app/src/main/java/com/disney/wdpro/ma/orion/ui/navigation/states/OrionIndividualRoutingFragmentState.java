package com.disney.wdpro.ma.orion.ui.navigation.states;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.OrionIndividualRoutingFragment;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation.OrionIndividualRoutingFragmentNavData;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import com.disney.wdpro.support.anim.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/states/OrionIndividualRoutingFragmentState;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;", "config", "", "shouldPushToStack", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;Z)V", "getScreen", "()Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/aligator/c;", "navigator", "", "navigate", "(Lcom/disney/wdpro/aligator/c;)V", "shouldExcludeFromNavHistory", "()Z", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;", "Z", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIndividualRoutingFragmentState implements MANavigationState<OrionNavigationScreenType> {
    public static final int $stable = 8;

    @NotNull
    private final OrionIndividualRoutingFragmentNavData config;
    private final boolean shouldPushToStack;

    public OrionIndividualRoutingFragmentState(@NotNull OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData, boolean z) {
        Intrinsics.checkNotNullParameter(orionIndividualRoutingFragmentNavData, "config");
        this.config = orionIndividualRoutingFragmentNavData;
        this.shouldPushToStack = z;
    }

    @NotNull
    public final OrionIndividualRoutingFragmentNavData getConfig() {
        return this.config;
    }

    public void navigate(@NotNull c navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        if (this.shouldPushToStack) {
            navigator.v(OrionIndividualRoutingFragment.INSTANCE.createNewInstance(this.config)).withAnimations(new e()).navigate();
        } else {
            navigator.v(OrionIndividualRoutingFragment.INSTANCE.createNewInstance(this.config)).m().navigate();
        }
    }

    public boolean shouldExcludeFromNavHistory() {
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: getScreen, reason: merged with bridge method [inline-methods] */
    public OrionNavigationScreenType m513getScreen() {
        return OrionNavigationScreenType.INDIVIDUAL_ROUTING;
    }

    public /* synthetic */ OrionIndividualRoutingFragmentState(OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orionIndividualRoutingFragmentNavData, (i & 2) != 0 ? false : z);
    }
}
