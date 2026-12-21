package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalyticsConstants;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class MyAccountAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public MyAccountAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackLinkReservationState(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_ENTITY_TYPE_CONTEXT).addContextData(AnalyticsConstants.GENERAL_SELF_SERVICE_INITIATED).addContextData(AnalyticsConstants.LINK_STATEROOM_SERVICE_CONTEXT).trackState("invoyage/tools/linkyourstateroom");
    }

    public void trackLinkReservationAction(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_ENTITY_TYPE_CONTEXT).trackAction("LinkYourStateroom_Proceed_Click");
    }

    public void trackLinkReservationDismissAction(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_LINK_CATEGORY_CONTEXT).trackAction("Dismiss");
    }

    public void trackLinkReservationConfirmationState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState("invoyage/tools/linkyourstateroom/confirmation");
    }

    public void trackLinkStateroomLinkedLoad() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.LINK_STATEROOM_SELF_SERVICE_COMPLETED).addContextData(AnalyticsConstants.LINK_STATEROOM_SELF_SERVICE_TYPE).trackAction("LinkYourStateroom_Linked_Load");
    }

    public void trackProfileState(boolean folioAvailable) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("folio", folioAvailable ? "1" : "0").trackState("tools/account/profile");
    }

    public void trackProfileEditNameAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("EditName");
    }

    public void trackProfileNameChangeAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("NameChange");
    }

    public void trackProfileEditPermissionPinsAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("EditPermissionPins");
    }

    public void trackProfileTapMyFolioAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("MyFolio");
    }

    public void trackEditNameState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState("tools/account/profile/editname");
    }

    public void trackPermissionPinsState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState("tools/account/profile/permissionpins");
    }

    public void trackDeactivateGuestAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("DeactivateGuest");
    }

    public void trackActivateGuestAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("ActivateGuest");
    }

    public void trackRequestNewPermissionPinAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("RequestNewPermissionPin");
    }

    public void trackPreferenceCenterTapAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("CommunicationPreferences");
    }

    public void trackPaymentMethodTapAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction("PaymentMethod");
    }

    public void setCastawayId(String castawayId) {
        this.dclOnBoardAnalyticsHelper.setCastawayId(castawayId);
    }

    public void childPermissionCTAAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(ChildPermissionAnalyticsConstants.MY_ACCOUNT_CONTEXT).trackAction("ChildPermissions");
    }

    public void trackWiFiInfoLoad(String shipName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackAction(String.format("LinkYourStateroom_%s_WifiConnected_Load", shipName.replace("Disney", "").trim()));
    }

    public void trackChangeWiFi(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_ENTITY_TYPE_CONTEXT).trackAction("LinkYourStateroom_ChangeNetwork_Click");
    }

    public void trackGeneralErrorBannerLoad(String title, String message) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("alert.title", title).addContextData("alert.message", message).trackAction("LinkYourStateroom_UserAlert_Load");
    }

    private Map.Entry<String, String> getLinkReservationPageVariant(boolean dataMatch) {
        if (dataMatch) {
            return AnalyticsConstants.ACCOUNT_PAGE_VARIANT_DATA_MATCH_CONTEXT;
        }
        return AnalyticsConstants.ACCOUNT_PAGE_VARIANT_NO_DATA_MATCH_CONTEXT;
    }
}
