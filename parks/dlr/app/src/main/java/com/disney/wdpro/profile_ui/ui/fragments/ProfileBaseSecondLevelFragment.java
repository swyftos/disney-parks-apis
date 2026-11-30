package com.disney.wdpro.profile_ui.ui.fragments;

import android.os.Bundle;
import androidx.fragment.app.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004R\"\u0010\u0010\u001a\u00020\u000f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseSecondLevelFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "Lj70/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPanelOpened", "onPanelClosed", "onYesCancel", "onNoReturn", "Lj70/a;", "confirmToReturnActions", "Lj70/a;", "getConfirmToReturnActions", "()Lj70/a;", "setConfirmToReturnActions", "(Lj70/a;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileBaseSecondLevelFragment extends ProfileBaseFragment implements j70.b {
    protected j70.a confirmToReturnActions;

    @NotNull
    protected final j70.a getConfirmToReturnActions() {
        j70.a aVar = this.confirmToReturnActions;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("confirmToReturnActions");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!(getActivity() instanceof j70.a)) {
            throw new ClassCastException("Activity must implement ConfirmPanelConfiguration interface");
        }
        r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration");
        setConfirmToReturnActions((j70.a) activity);
    }

    public void onNoReturn() {
    }

    public void onPanelClosed() {
    }

    public void onPanelOpened() {
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onResume() {
        super.onResume();
        getConfirmToReturnActions().disableConfirmPanel();
    }

    public void onYesCancel() {
    }

    protected final void setConfirmToReturnActions(@NotNull j70.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.confirmToReturnActions = aVar;
    }
}
