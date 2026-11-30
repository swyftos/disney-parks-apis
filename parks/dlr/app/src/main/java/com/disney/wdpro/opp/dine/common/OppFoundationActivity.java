package com.disney.wdpro.opp.dine.common;

import android.os.Bundle;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.support.activities.t;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0007R\"\u0010\u001a\u001a\u00020\b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppFoundationActivity;", "Lcom/disney/wdpro/support/activities/a;", "Lcom/disney/wdpro/opp/dine/common/OPPBaseFragment$OppActivityActionsProvider;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ActivityPanelBehavior;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$BackPressBlocker;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ArrivalWindowSelectedSetter;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "getOppActionsActivity", "()Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$OrderDetailActions;", "orderDetailActionsForOppActions", "()Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$OrderDetailActions;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeaderView", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "getArrivalWindowSelected", "()Ljava/lang/String;", "clearArrivalWindowSelection", "oppActions", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "getOppActions", "setOppActions", "(Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OppFoundationActivity extends com.disney.wdpro.support.activities.a implements OPPBaseFragment.OppActivityActionsProvider, OppActionsActivityImpl.ActivityPanelBehavior, OppActionsActivityImpl.BackPressBlocker, OppActionsActivityImpl.ArrivalWindowSelectedSetter {
    public static final int $stable = 8;
    protected OppActionsActivity oppActions;

    public void clearArrivalWindowSelection() {
    }

    @NotNull
    public String getArrivalWindowSelected() {
        return "";
    }

    @NotNull
    protected final OppActionsActivity getOppActions() {
        OppActionsActivity oppActionsActivity = this.oppActions;
        if (oppActionsActivity != null) {
            return oppActionsActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oppActions");
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment.OppActivityActionsProvider
    @NotNull
    public OppActionsActivity getOppActionsActivity() {
        return getOppActions();
    }

    @Nullable
    protected final SnowballHeader getSnowballHeaderView() {
        return ((t) this).snowballHeader;
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setOppActions(new OppActionsActivityImpl(getSnowballHeaderView(), this, this, this, null, this, null, null, orderDetailActionsForOppActions(), OppErrorCodes.DISNEY_ERR_CODE_INVALID_ORG, null));
        cp.a.c(getSnowballHeaderView());
    }

    @Nullable
    protected OppActionsActivityImpl.OrderDetailActions orderDetailActionsForOppActions() {
        return null;
    }

    protected final void setOppActions(@NotNull OppActionsActivity oppActionsActivity) {
        Intrinsics.checkNotNullParameter(oppActionsActivity, "<set-?>");
        this.oppActions = oppActionsActivity;
    }
}
