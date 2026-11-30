package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import android.app.Activity;
import com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/x;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/z;", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lhy/a;", "deeplinkNavigator", "<init>", "(Lcom/disney/wdpro/aligator/c;Lhy/a;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y;", "destination", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y;)V", "Lcom/disney/wdpro/aligator/c;", "Lhy/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x implements z {
    public static final int $stable = 8;

    @NotNull
    private final hy.a deeplinkNavigator;

    @NotNull
    private final com.disney.wdpro.aligator.c navigator;

    public x(@NotNull com.disney.wdpro.aligator.c cVar, @NotNull hy.a aVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        Intrinsics.checkNotNullParameter(aVar, "deeplinkNavigator");
        this.navigator = cVar;
        this.deeplinkNavigator = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z
    public void a(@NotNull y destination) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (Intrinsics.areEqual(destination, y.a.INSTANCE)) {
            Activity activityH = this.navigator.h();
            if (activityH != null) {
                activityH.finish();
                return;
            }
            return;
        }
        if (destination instanceof y.ViewTroubleshootingHelp) {
            hy.a.b(this.deeplinkNavigator, ((y.ViewTroubleshootingHelp) destination).getDeeplink(), null, 2, null);
        } else {
            if (!(destination instanceof y.LinkingConfirmation)) {
                throw new NoWhenBranchMatchedException();
            }
            y.LinkingConfirmation linkingConfirmation = (y.LinkingConfirmation) destination;
            this.navigator.o(HawkeyeLinkingConfirmationFragment.INSTANCE.a(new HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams(linkingConfirmation.getGuestId(), linkingConfirmation.getVid().b(), linkingConfirmation.getBandAsset(), linkingConfirmation.getLaunchedFromManageMedia(), linkingConfirmation.getProductId(), linkingConfirmation.getIsPrimary(), linkingConfirmation.getIsMediaUpdated() ? HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.UPDATED : HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.PAIRED)));
        }
    }
}
