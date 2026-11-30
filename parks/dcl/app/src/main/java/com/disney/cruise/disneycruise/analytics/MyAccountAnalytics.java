package com.disney.cruise.disneycruise.analytics;

import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalyticsConstants;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class MyAccountAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public MyAccountAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    public void trackLinkReservationState(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_ENTITY_TYPE_CONTEXT).addContextData(AnalyticsConstants.GENERAL_SELF_SERVICE_INITIATED).addContextData(AnalyticsConstants.LINK_STATEROOM_SERVICE_CONTEXT).trackState(AnalyticsConstants.LINK_RESERVATION_STATE);
    }

    public void trackLinkReservationAction(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_ENTITY_TYPE_CONTEXT).trackAction(AnalyticsConstants.LINK_RESERVATION_ACTION);
    }

    public void trackLinkReservationDismissAction(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_LINK_CATEGORY_CONTEXT).trackAction("Dismiss");
    }

    public void trackLinkReservationConfirmationState() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackState(AnalyticsConstants.LINK_RESERVATION_CONFIRMATION_STATE);
    }

    public void trackLinkStateroomLinkedLoad() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.LINK_STATEROOM_SELF_SERVICE_COMPLETED).addContextData(AnalyticsConstants.LINK_STATEROOM_SELF_SERVICE_TYPE).trackAction(AnalyticsConstants.LINK_STATEROOM_LINKED_LOAD_ACTION);
    }

    public void trackProfileState(boolean folioAvailable) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.FOLIO_PRESENCE, folioAvailable ? "1" : "0").trackState("tools/account/profile");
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
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(AnalyticsConstants.PROFILE_CONTEXT).trackAction(AnalyticsConstants.PAYMENT_METHOD_ACTION);
    }

    public void setCastawayId(String castawayId) {
        this.dclOnBoardAnalyticsHelper.setCastawayId(castawayId);
    }

    public void childPermissionCTAAction() {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(ChildPermissionAnalyticsConstants.MY_ACCOUNT_CONTEXT).trackAction(ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS);
    }

    public void trackWiFiInfoLoad(String shipName) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().trackAction(String.format(AnalyticsConstants.SHIP_WIFI_LINK_STATEROON_INFO_LOAD, shipName.replace(ConfigValueConstants.AFFILIATE_ID_DEFAULT, "").trim()));
    }

    public void trackChangeWiFi(boolean dataMatch) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(getLinkReservationPageVariant(dataMatch)).addContextData(AnalyticsConstants.ACCOUNT_ENTITY_TYPE_CONTEXT).trackAction(AnalyticsConstants.SHIP_WIFI_CHANGE_NETWORK);
    }

    public void trackGeneralErrorBannerLoad(String title, String message) {
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData("alert.title", title).addContextData("alert.message", message).trackAction(AnalyticsConstants.SHIP_WIFI_USER_ALERT_LOAD);
    }

    private Map.Entry<String, String> getLinkReservationPageVariant(boolean dataMatch) {
        if (dataMatch) {
            return AnalyticsConstants.ACCOUNT_PAGE_VARIANT_DATA_MATCH_CONTEXT;
        }
        return AnalyticsConstants.ACCOUNT_PAGE_VARIANT_NO_DATA_MATCH_CONTEXT;
    }
}
