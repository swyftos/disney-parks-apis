package com.disney.wdpro.hawkeye.ui.hub.container.dlr;

import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusFragmentCompose;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/container/dlr/d;", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;", "destination", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator$a;)V", "Lcom/disney/wdpro/aligator/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements HawkeyeScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.aligator.c navigator;

    @Inject
    public d(@NotNull com.disney.wdpro.aligator.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.navigator = cVar;
    }

    @Override // com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator
    public void a(@NotNull HawkeyeScreenNavigator.a destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination instanceof HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination) {
            HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination dLRMbpDetailsScreenDestination = (HawkeyeScreenNavigator.a.DLRMbpDetailsScreenDestination) destination;
            this.navigator.o(HawkeyeMagicBandPlusFragmentCompose.INSTANCE.a(dLRMbpDetailsScreenDestination.getSwid(), dLRMbpDetailsScreenDestination.getSelectedMbpVid(), dLRMbpDetailsScreenDestination.a(), true));
        } else if (Intrinsics.areEqual(destination, HawkeyeScreenNavigator.a.c.INSTANCE)) {
            this.navigator.o(com.disney.wdpro.hawkeye.ui.hub.magicbands.h.INSTANCE.a());
        }
    }
}
