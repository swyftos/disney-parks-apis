package com.disney.wdpro.family_and_friends_ui.ui.fragment.base;

import android.os.Bundle;
import j70.a;
import j70.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseSecondLevelFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "Lj70/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPanelOpened", "onPanelClosed", "onYesCancel", "onNoReturn", "Lj70/a;", "confirmToReturnActions", "Lj70/a;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FriendBaseSecondLevelFragment extends FriendBaseFragment implements b {
    private a confirmToReturnActions;

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof a)) {
            throw new ClassCastException("Activity must implement ConfirmPanelConfiguration interface");
        }
        a activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration");
        this.confirmToReturnActions = activity;
    }

    public void onNoReturn() {
    }

    public void onPanelClosed() {
    }

    public void onPanelOpened() {
    }

    public void onResume() {
        super.onResume();
        a aVar = this.confirmToReturnActions;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmToReturnActions");
            aVar = null;
        }
        aVar.disableConfirmPanel();
    }

    public void onYesCancel() {
    }
}
