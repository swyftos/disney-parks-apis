package com.go.disney.disneycruise.onboard.childpermission.ui.fragments;

import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.BannerHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionBaseFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H$J\b\u0010\u0007\u001a\u00020\u0005H\u0004¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionBaseFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "onResume", "", "trackState", "showGeneralServiceErrorBannerModal", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class ChildPermissionBaseFragment extends DclFragment {
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    protected abstract void trackState();

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        trackState();
    }

    protected final void showGeneralServiceErrorBannerModal() {
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        bannerHelper.showGeneralServiceErrorBannerModal(fragmentActivityRequireActivity, this);
    }
}
