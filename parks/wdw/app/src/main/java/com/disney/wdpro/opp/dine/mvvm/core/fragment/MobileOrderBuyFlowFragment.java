package com.disney.wdpro.opp.dine.mvvm.core.fragment;

import android.content.Context;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBuyFlowFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", "buyFlowActions", "Lcom/disney/wdpro/opp/dine/common/buy_flow/BuyFlowBaseFragment$BuyFlowActions;", "getBuyFlowActions", "()Lcom/disney/wdpro/opp/dine/common/buy_flow/BuyFlowBaseFragment$BuyFlowActions;", "setBuyFlowActions", "(Lcom/disney/wdpro/opp/dine/common/buy_flow/BuyFlowBaseFragment$BuyFlowActions;)V", "onAttach", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "context", "Landroid/content/Context;", "enableScreenNavigationActions", "disableScreenNavigationActions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MobileOrderBuyFlowFragment extends MobileOrderBaseFragment {
    public static final int $stable = 8;
    protected BuyFlowBaseFragment.BuyFlowActions buyFlowActions;

    public void disableScreenNavigationActions() {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.disableHeader();
        }
        OppActionsActivity oppActions2 = getOppActions();
        if (oppActions2 != null) {
            oppActions2.blockBackPress(true);
        }
    }

    public void enableScreenNavigationActions() {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.enableHeader();
        }
        OppActionsActivity oppActions2 = getOppActions();
        if (oppActions2 != null) {
            oppActions2.blockBackPress(false);
        }
    }

    @NotNull
    protected final BuyFlowBaseFragment.BuyFlowActions getBuyFlowActions() {
        BuyFlowBaseFragment.BuyFlowActions buyFlowActions = this.buyFlowActions;
        if (buyFlowActions != null) {
            return buyFlowActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("buyFlowActions");
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        setBuyFlowActions((BuyFlowBaseFragment.BuyFlowActions) context);
    }

    protected final void setBuyFlowActions(@NotNull BuyFlowBaseFragment.BuyFlowActions buyFlowActions) {
        Intrinsics.checkNotNullParameter(buyFlowActions, "<set-?>");
        this.buyFlowActions = buyFlowActions;
    }
}
