package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2;

import androidx.lifecycle.r1;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailableDates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006J\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0006R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseSharedViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "isDayPrior", "()Z", "close", "", "setCloseNavigation", "(Z)V", "shouldShowCloseNavigationIcon", "removeCloseNavigationIcon", "isAddAnother", "setAddAnotherFlow", "isAddAnotherFlow", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;", "dayPriorState", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;", "getDayPriorState", "()Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;", "setDayPriorState", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailableDates$OrionGeniePlusDayPriorMode;)V", "closeNavigationIcon", "Z", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2PurchaseSharedViewModel extends r1 {
    public static final int $stable = 8;
    private boolean isAddAnotherFlow;

    @NotNull
    private OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode dayPriorState = OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode.TODAY_ONLY;
    private boolean closeNavigationIcon = true;

    @NotNull
    public final OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode getDayPriorState() {
        return this.dayPriorState;
    }

    /* JADX INFO: renamed from: isAddAnotherFlow, reason: from getter */
    public final boolean getIsAddAnotherFlow() {
        return this.isAddAnotherFlow;
    }

    public final boolean isDayPrior() {
        return this.dayPriorState == OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode.DAY_PRIOR;
    }

    public final void removeCloseNavigationIcon() {
        setCloseNavigation(false);
    }

    public final void setAddAnotherFlow(boolean isAddAnother) {
        this.isAddAnotherFlow = isAddAnother;
    }

    public final void setCloseNavigation(boolean close) {
        this.closeNavigationIcon = close;
    }

    public final void setDayPriorState(@NotNull OrionGeniePlusAvailableDates.OrionGeniePlusDayPriorMode orionGeniePlusDayPriorMode) {
        Intrinsics.checkNotNullParameter(orionGeniePlusDayPriorMode, "<set-?>");
        this.dayPriorState = orionGeniePlusDayPriorMode;
    }

    /* JADX INFO: renamed from: shouldShowCloseNavigationIcon, reason: from getter */
    public final boolean getCloseNavigationIcon() {
        return this.closeNavigationIcon;
    }
}
