package com.disney.wdpro.profile_ui.ui.fragments;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileBaseSecondLevelFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseSecondLevelFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelListener;", "()V", "confirmToReturnActions", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelConfiguration;", "getConfirmToReturnActions", "()Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelConfiguration;", "setConfirmToReturnActions", "(Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelConfiguration;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNoReturn", "onPanelClosed", "onPanelOpened", "onResume", "onYesCancel", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ProfileBaseSecondLevelFragment extends ProfileBaseFragment implements ConfirmPanelListener {
    protected ConfirmPanelConfiguration confirmToReturnActions;

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener
    public void onNoReturn() {
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener
    public void onPanelClosed() {
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener
    public void onPanelOpened() {
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener
    public void onYesCancel() {
    }

    protected final ConfirmPanelConfiguration getConfirmToReturnActions() {
        ConfirmPanelConfiguration confirmPanelConfiguration = this.confirmToReturnActions;
        if (confirmPanelConfiguration != null) {
            return confirmPanelConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("confirmToReturnActions");
        return null;
    }

    protected final void setConfirmToReturnActions(ConfirmPanelConfiguration confirmPanelConfiguration) {
        Intrinsics.checkNotNullParameter(confirmPanelConfiguration, "<set-?>");
        this.confirmToReturnActions = confirmPanelConfiguration;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() instanceof ConfirmPanelConfiguration) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration");
            setConfirmToReturnActions((ConfirmPanelConfiguration) activity);
            return;
        }
        throw new ClassCastException("Activity must implement ConfirmPanelConfiguration interface");
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment
    public void onResume() {
        super.onResume();
        getConfirmToReturnActions().disableConfirmPanel();
    }
}
