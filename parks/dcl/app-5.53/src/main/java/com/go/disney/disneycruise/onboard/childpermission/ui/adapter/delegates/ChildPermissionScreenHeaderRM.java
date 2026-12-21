package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionScreenAdapter;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyInterstitialScreen;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionScreenHeaderRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenHeaderRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;)V", "getItem", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/PrivacyInterstitialScreen;", "getViewType", "", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChildPermissionScreenHeaderRM implements RecyclerViewType, Serializable {
    private final PrivacyInterstitialScreen item;

    public ChildPermissionScreenHeaderRM(PrivacyInterstitialScreen privacyInterstitialScreen) {
        Intrinsics.checkNotNullParameter(privacyInterstitialScreen, "item");
        this.item = privacyInterstitialScreen;
    }

    public final PrivacyInterstitialScreen getItem() {
        return this.item;
    }

    public int getViewType() {
        return ChildPermissionScreenAdapter.AppPermissionViewType.APP_PERMISSION_HEADER.ordinal();
    }
}
