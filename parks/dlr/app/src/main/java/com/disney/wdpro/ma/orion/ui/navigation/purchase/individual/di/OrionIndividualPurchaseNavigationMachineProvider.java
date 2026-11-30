package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualPurchaseNavigationStateMachine;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationStateMachine;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/di/OrionIndividualPurchaseNavigationMachineProvider;", "", "config", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine$Config;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine$Config;)V", "get", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine;", "listener", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "path", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationFlow;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIndividualPurchaseNavigationMachineProvider {
    public static final int $stable = 0;

    @NotNull
    private final OrionIndividualPurchaseNavigationStateMachine.Config config;

    public OrionIndividualPurchaseNavigationMachineProvider(@NotNull OrionIndividualPurchaseNavigationStateMachine.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @NotNull
    public final OrionIndividualPurchaseNavigationStateMachine get(@NotNull MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType> listener, @NotNull MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> path) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(path, "path");
        return new OrionIndividualPurchaseNavigationStateMachine(listener, path, this.config);
    }
}
