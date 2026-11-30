package com.disney.wdpro.opp.dine.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.fnb.commons.util.r;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.widget.SnowballHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\b'\u0018\u0000 42\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u00014B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u000bJ\r\u0010)\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010\u000bR\u0016\u0010)\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010.R\"\u0010/\u001a\u00020\u000e8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0010\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/OppStackActivity;", "Lcom/disney/wdpro/support/activities/k;", "Lcom/disney/wdpro/opp/dine/common/OPPBaseFragment$OppActivityActionsProvider;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ActivityPanelBehavior;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$BackPressBlocker;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$NowBrickSetter;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$ArrivalWindowSelectedSetter;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$VNManagerActions;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$RecommendArrivalWindowActions;", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivityImpl$OrderDetailActions;", "<init>", "()V", "", "checkAndUpdateConfirmPanelStatus", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "getOppActionsActivity", "()Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "outState", "onSaveInstanceState", "enableConfirmPanel", "disableConfirmPanel", "focusCloseButtonInAccessibilityMode", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeaderView", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "block", "blockBackPress", "(Z)V", "currentState", "nowBrickSelected", "(Z)Z", "", "getArrivalWindowSelected", "()Ljava/lang/String;", "clearArrivalWindowSelection", "isConfirmPanelEnabled", "()Z", "recommendedArrivalWindowSelected", "navigateToCompletionDeeplink", "onBackPressed", "Z", "oppActions", "Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;", "getOppActions", "setOppActions", "(Lcom/disney/wdpro/opp/dine/common/OppActionsActivity;)V", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OppStackActivity extends k implements OPPBaseFragment.OppActivityActionsProvider, OppActionsActivityImpl.ActivityPanelBehavior, OppActionsActivityImpl.BackPressBlocker, OppActionsActivityImpl.NowBrickSetter, OppActionsActivityImpl.ArrivalWindowSelectedSetter, OppActionsActivityImpl.VNManagerActions, OppActionsActivityImpl.RecommendArrivalWindowActions, OppActionsActivityImpl.OrderDetailActions {

    @NotNull
    public static final String EXTRA_HIDE_DISMISS_ICON = "EXTRA_HIDE_DISMISS_ICON";

    @NotNull
    private static final String KEY_IS_CONFIRM_PANEL_ENABLED = "KEY_IS_CONFIRM_PANEL_ENABLED";
    private boolean isConfirmPanelEnabled;
    protected OppActionsActivity oppActions;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndUpdateConfirmPanelStatus() {
        if (getSupportFragmentManager().x0() > 0 || !this.isConfirmPanelEnabled) {
            super.disableConfirmPanel();
        } else {
            super.enableConfirmPanel();
        }
    }

    public void blockBackPress(boolean block) {
    }

    public void clearArrivalWindowSelection() {
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ActivityPanelBehavior
    public void disableConfirmPanel() {
        this.isConfirmPanelEnabled = false;
        checkAndUpdateConfirmPanelStatus();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ActivityPanelBehavior
    public void enableConfirmPanel() {
        this.isConfirmPanelEnabled = true;
        checkAndUpdateConfirmPanelStatus();
    }

    @Override // com.disney.wdpro.opp.dine.common.OppActionsActivityImpl.ActivityPanelBehavior
    public void focusCloseButtonInAccessibilityMode() {
        Toolbar toolbar;
        View childAt;
        Toolbar toolbar2;
        View childAt2;
        SnowballHeader snowballHeader = getSnowballHeader();
        if (snowballHeader != null && (toolbar2 = snowballHeader.getToolbar()) != null && (childAt2 = toolbar2.getChildAt(1)) != null) {
            childAt2.requestFocus();
        }
        SnowballHeader snowballHeader2 = getSnowballHeader();
        if (snowballHeader2 == null || (toolbar = snowballHeader2.getToolbar()) == null || (childAt = toolbar.getChildAt(1)) == null) {
            return;
        }
        childAt.sendAccessibilityEvent(8);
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
        return getSnowballHeader();
    }

    /* JADX INFO: renamed from: isConfirmPanelEnabled, reason: from getter */
    public final boolean getIsConfirmPanelEnabled() {
        return this.isConfirmPanelEnabled;
    }

    public void navigateToCompletionDeeplink() {
    }

    public boolean nowBrickSelected(boolean currentState) {
        return currentState;
    }

    public void onBackPressed() {
        MobileOrderOnBackPressedListener mobileOrderOnBackPressedListenerA = r.a(getSupportFragmentManager());
        MobileOrderOnBackPressedListener mobileOrderOnBackPressedListener = mobileOrderOnBackPressedListenerA instanceof MobileOrderOnBackPressedListener ? mobileOrderOnBackPressedListenerA : null;
        if (mobileOrderOnBackPressedListener == null) {
            super.onBackPressed();
        } else if (mobileOrderOnBackPressedListener.registeredToBackPressedEvent()) {
            mobileOrderOnBackPressedListener.onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(androidx.activity.e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Bundle extras;
        super.onCreate(savedInstanceState);
        setOppActions(new OppActionsActivityImpl(getSnowballHeaderView(), this, this, this, this, this, this, this, this));
        cp.a.c(getSnowballHeader());
        getSupportFragmentManager().m(new FragmentManager.o() { // from class: com.disney.wdpro.opp.dine.common.f
            public final void onBackStackChanged() {
                this.a.checkAndUpdateConfirmPanelStatus();
            }
        });
        if (savedInstanceState != null) {
            this.isConfirmPanelEnabled = savedInstanceState.getBoolean(KEY_IS_CONFIRM_PANEL_ENABLED, false);
        }
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || !extras.getBoolean(EXTRA_HIDE_DISMISS_ICON, false)) {
            return;
        }
        hideDismissNavigation();
        disableAutoDismissNavigation();
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        getSupportFragmentManager().v1(this);
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_IS_CONFIRM_PANEL_ENABLED, this.isConfirmPanelEnabled);
    }

    public boolean recommendedArrivalWindowSelected() {
        return false;
    }

    protected final void setOppActions(@NotNull OppActionsActivity oppActionsActivity) {
        Intrinsics.checkNotNullParameter(oppActionsActivity, "<set-?>");
        this.oppActions = oppActionsActivity;
    }
}
