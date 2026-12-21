package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.MinorPermissionContent;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyDisclosure;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyDisclosureDetailsScreen;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacyDisclosureViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\r\u0010\u0010\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0011J\r\u0010\u0012\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0013J\r\u0010\u0014\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/PrivacyDisclosureViewModel;", "Landroidx/lifecycle/ViewModel;", "childPermissionAnalytics", "Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", "getChildPermissionAnalytics", "()Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "setChildPermissionAnalytics", "privacyScreenData", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "getPrivacyScreenData", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "trackStateAnalytics", "", "trackStateAnalytics$dcl_onboard_child_permissions_release", "trackActionNavigationButton", "trackActionNavigationButton$dcl_onboard_child_permissions_release", "trackActionPrivacyPolicyLinkButton", "trackActionPrivacyPolicyLinkButton$dcl_onboard_child_permissions_release", "trackActionChildrenOnlinePrivacyPolicyLinkButton", "trackActionChildrenOnlinePrivacyPolicyLinkButton$dcl_onboard_child_permissions_release", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PrivacyDisclosureViewModel extends ViewModel {
    private ChildPermissionAnalytics childPermissionAnalytics;
    private final MinorPermissionContentInfo privacyScreenData;

    @Inject
    public PrivacyDisclosureViewModel(ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "childPermissionAnalytics");
        this.childPermissionAnalytics = childPermissionAnalytics;
        this.privacyScreenData = MinorPermissionContent.INSTANCE.getMinorPermissionData();
    }

    public final ChildPermissionAnalytics getChildPermissionAnalytics() {
        return this.childPermissionAnalytics;
    }

    public final void setChildPermissionAnalytics(ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "<set-?>");
        this.childPermissionAnalytics = childPermissionAnalytics;
    }

    public final MinorPermissionContentInfo getPrivacyScreenData() {
        return this.privacyScreenData;
    }

    public final void trackStateAnalytics$dcl_onboard_child_permissions_release() {
        PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen;
        MinorPermissionContentInfo minorPermissionContentInfo = this.privacyScreenData;
        if (minorPermissionContentInfo == null || (privacyDisclosureDetailsScreen = minorPermissionContentInfo.getPrivacyDisclosureDetailsScreen()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(privacyDisclosureDetailsScreen.getStateAnalytics());
    }

    public final void trackActionNavigationButton$dcl_onboard_child_permissions_release() {
        PrivacyDisclosureDetailsScreen privacyDisclosureDetailsScreen;
        MinorPermissionContentInfo minorPermissionContentInfo = this.privacyScreenData;
        if (minorPermissionContentInfo == null || (privacyDisclosureDetailsScreen = minorPermissionContentInfo.getPrivacyDisclosureDetailsScreen()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(privacyDisclosureDetailsScreen.getDismissAnalytics());
    }

    public final void trackActionPrivacyPolicyLinkButton$dcl_onboard_child_permissions_release() {
        PrivacyDisclosure privacyDisclosure;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        String action;
        MinorPermissionContentInfo minorPermissionContentInfo = this.privacyScreenData;
        if (minorPermissionContentInfo == null || (privacyDisclosure = minorPermissionContentInfo.getPrivacyDisclosure()) == null || (ctas = privacyDisclosure.getCtas()) == null || (assemblyButtonModel = ctas.get("privacyPolicy")) == null || (action = assemblyButtonModel.getAction()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(action);
    }

    public final void trackActionChildrenOnlinePrivacyPolicyLinkButton$dcl_onboard_child_permissions_release() {
        PrivacyDisclosure privacyDisclosure;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        String action;
        MinorPermissionContentInfo minorPermissionContentInfo = this.privacyScreenData;
        if (minorPermissionContentInfo == null || (privacyDisclosure = minorPermissionContentInfo.getPrivacyDisclosure()) == null || (ctas = privacyDisclosure.getCtas()) == null || (assemblyButtonModel = ctas.get("childrensOnlinePrivacyPolicy")) == null || (action = assemblyButtonModel.getAction()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(action);
    }
}
