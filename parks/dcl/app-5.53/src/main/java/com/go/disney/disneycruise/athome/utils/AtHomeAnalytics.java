package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.data.AnalyticsModel;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.model.UserData;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
public class AtHomeAnalytics {
    private AdobeAnalyticsHelper analyticsHelper;
    private AppMetricsHelper appMetricsHelper;
    private AtHomeAnalyticsUtils atHomeAnalyticsUtils;
    private AtHomeGuestData atHomeGuestData;
    private AuthenticationManager authenticationManager;
    private String castAwayID;
    private String castAwayLevel;
    private String pageVariant;
    private VoyageShipData voyageShipData;

    @Inject
    public AtHomeAnalytics(AdobeAnalyticsHelper adobeAnalyticsHelper, AuthenticationManager authenticationManager, AppMetricsHelper appMetricsHelper, AtHomeAnalyticsUtils atHomeAnalyticsUtils, AtHomeGuestData atHomeGuestData, VoyageShipData voyageShipData) {
        this.analyticsHelper = adobeAnalyticsHelper;
        this.authenticationManager = authenticationManager;
        this.appMetricsHelper = appMetricsHelper;
        this.atHomeAnalyticsUtils = atHomeAnalyticsUtils;
        this.atHomeGuestData = atHomeGuestData;
        this.voyageShipData = voyageShipData;
    }

    public void setGuestData(String clubId, String level) {
        this.castAwayID = clubId;
        this.castAwayLevel = level;
    }

    public boolean isInAppMessageEligible() {
        UserData userData = this.atHomeGuestData.getUserData();
        if (userData != null) {
            return Boolean.TRUE.equals(userData.isAdult());
        }
        return false;
    }

    public Map<String, String> getBaseContextData() {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(AnalyticsConstants.CASTAWAY_ID, this.castAwayID);
        String str = this.castAwayLevel;
        if (str != null && !android.text.TextUtils.isEmpty(str)) {
            mapNewHashMap.put(AnalyticsConstants.CASTAWAY_LEVEL, AnalyticsModel.getCastAwayLevel(this.castAwayLevel));
        }
        mapNewHashMap.put(AnalyticsConstants.GUEST_SWID, this.authenticationManager.getUserSwid());
        int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$util$AtHomeStateEngine[this.atHomeGuestData.getAtHomeStateEngine().ordinal()];
        if (i == 1) {
            mapNewHashMap.put("appstate", AnalyticsConstants.NO_RESERVATION);
        } else if (i == 2) {
            mapNewHashMap.put("appstate", AnalyticsConstants.APP_STATE_AT_HOME);
        } else if (i == 3) {
            mapNewHashMap.put("appstate", "Post-Voyage");
        }
        mapNewHashMap.put(AnalyticsConstants.IN_APP_MESSAGE_ELIGIBLE, String.valueOf(isInAppMessageEligible()));
        return mapNewHashMap;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.utils.AtHomeAnalytics$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$util$AtHomeStateEngine;

        static {
            int[] iArr = new int[AtHomeStateEngine.values().length];
            $SwitchMap$com$go$disney$disneycruise$util$AtHomeStateEngine = iArr;
            try {
                iArr[AtHomeStateEngine.NO_RESERVATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$util$AtHomeStateEngine[AtHomeStateEngine.CURRENT_RESERVATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$util$AtHomeStateEngine[AtHomeStateEngine.PAST_RESERVATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public Map<String, String> getSingleReservationContextData() {
        AnalyticsModel analyticsModel = new AnalyticsModel(this.atHomeAnalyticsUtils.getSelectedReservation(), this);
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.putAll(getBaseContextData());
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
            mapNewHashMap.put(AnalyticsConstants.ARRIVAL_WINDOW, AtHomeDateUtils.getAnalyticsEmbarkationWindow(this.voyageShipData.getEmbarkationDate()));
            mapNewHashMap.put(AnalyticsConstants.ARRIVAL_DATE, AtHomeDateUtils.getAnalyticsFormattedDateFromDate(this.voyageShipData.getEmbarkationDate()));
            mapNewHashMap.put(AnalyticsConstants.GUEST_RESERVATION_NUMBER, this.voyageShipData.getVoyageNumber());
            mapNewHashMap.put(AnalyticsConstants.SHIPNAME, this.voyageShipData.getAtHomeShipName());
            mapNewHashMap.put(AnalyticsConstants.CRUISE_DURATION, this.voyageShipData.getVoyageDuration());
            return mapNewHashMap;
        }
        mapNewHashMap.put(AnalyticsConstants.GUEST_RESERVATION_NUMBER, analyticsModel.getConfirmationNumber());
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_WINDOW, String.valueOf(analyticsModel.getArrivalWindow()));
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_DATE, analyticsModel.getStartDate());
        mapNewHashMap.put("voyagenumber", analyticsModel.getVoyageNumber());
        return mapNewHashMap;
    }

    public Map<String, String> getSingleReservationContextData(Item item) {
        AnalyticsModel analyticsModel = new AnalyticsModel(item, this);
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.putAll(getBaseContextData());
        mapNewHashMap.put(AnalyticsConstants.GUEST_RESERVATION_NUMBER, analyticsModel.getConfirmationNumber());
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_WINDOW, String.valueOf(analyticsModel.getArrivalWindow()));
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_DATE, analyticsModel.getStartDate());
        mapNewHashMap.put("voyagenumber", analyticsModel.getVoyageNumber());
        return mapNewHashMap;
    }

    public Map<String, String> getSinglePastReservationContextData(PastVoyageItem item) {
        AnalyticsModel analyticsModel = new AnalyticsModel(item, this);
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.putAll(getBaseContextData());
        mapNewHashMap.put(AnalyticsConstants.GUEST_RESERVATION_NUMBER, analyticsModel.getPastVoyageConfirmationNumber());
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_DATE, analyticsModel.getPastVoyageStartDate());
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_WINDOW, AnalyticsConstants.PAST_RESERVATION_ARRIVAL_WINDOW);
        mapNewHashMap.put(AnalyticsConstants.SHIPNAME, this.voyageShipData.getAtHomeShipName());
        mapNewHashMap.put(AnalyticsConstants.CRUISE_DURATION, this.voyageShipData.getVoyageDuration());
        return mapNewHashMap;
    }

    private Map<String, String> getMultipleReservationContextData() {
        ReservationDataClass reservationsData = this.atHomeAnalyticsUtils.getReservationsData();
        return reservationsData != null ? getMultipleReservationContextData(reservationsData) : Maps.newHashMap();
    }

    private Map<String, String> getMultipleReservationContextData(ReservationDataClass reservationDataClass) {
        AnalyticsModel analyticsModel = new AnalyticsModel(reservationDataClass, this);
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.putAll(getBaseContextData());
        int itemsSize = analyticsModel.getItemsSize();
        String[] strArr = new String[itemsSize];
        String[] strArr2 = new String[itemsSize];
        String[] strArr3 = new String[itemsSize];
        String[] strArr4 = new String[itemsSize];
        for (int i = 0; i < itemsSize; i++) {
            strArr[i] = analyticsModel.getConfirmationNo(i);
            strArr2[i] = analyticsModel.getStartDate(i);
            strArr3[i] = String.valueOf(analyticsModel.getArrivalWindow(i));
            strArr4[i] = analyticsModel.getVoyageNumber(i);
        }
        mapNewHashMap.put(AnalyticsConstants.GUEST_RESERVATION_NUMBER, android.text.TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, strArr));
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_WINDOW, android.text.TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, strArr3));
        mapNewHashMap.put(AnalyticsConstants.ARRIVAL_DATE, android.text.TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, strArr2));
        mapNewHashMap.put("voyagenumber", android.text.TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, strArr4));
        return mapNewHashMap;
    }

    public AdobeAnalyticsHelper.AnalyticsBuilder createBasicAnalytics() {
        return this.analyticsHelper.newAnalytics().addContextData(getBaseContextData());
    }

    public AdobeAnalyticsHelper.AnalyticsBuilder createSingleReservationAnalytics() {
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.CURRENT_RESERVATION || this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
            return this.analyticsHelper.newAnalytics().addContextData(getSingleReservationContextData());
        }
        return this.analyticsHelper.newAnalytics().addContextData(getBaseContextData());
    }

    public AdobeAnalyticsHelper.AnalyticsBuilder createSingleReservationAnalytics(Item item) {
        return this.analyticsHelper.newAnalytics().addContextData(getSingleReservationContextData(item));
    }

    public AdobeAnalyticsHelper.AnalyticsBuilder createPastSingleReservationAnalytics(PastVoyageItem item) {
        return this.analyticsHelper.newAnalytics().addContextData(getSinglePastReservationContextData(item));
    }

    public AdobeAnalyticsHelper.AnalyticsBuilder createMultiReservationBaseAnalytics() {
        return this.analyticsHelper.newAnalytics().addContextData(getMultipleReservationContextData());
    }

    public AdobeAnalyticsHelper.AnalyticsBuilder createMultiReservationBaseAnalytics(ReservationDataClass reservationDataClass) {
        return this.analyticsHelper.newAnalytics().addContextData(getMultipleReservationContextData(reservationDataClass));
    }

    public Map<String, String> createServiceActionContext(String category, String entityType, String selfServiceType, String selfServiceStatus, String selfServiceStatusValue) {
        HashMap mapNewHashMap = Maps.newHashMap();
        if (category != null) {
            mapNewHashMap.put("link.category=", category);
        }
        if (entityType != null) {
            mapNewHashMap.put(AnalyticsConstants.ENTITY_TYPE, entityType);
        }
        if (selfServiceType != null) {
            mapNewHashMap.put(AnalyticsConstants.SELF_SERVICE_TYPE, selfServiceType);
        }
        if (selfServiceStatus != null && selfServiceStatusValue != null) {
            mapNewHashMap.put(selfServiceStatus, selfServiceStatusValue);
        }
        return mapNewHashMap;
    }

    public Map<String, String> createPageVariantContext(String pageVariant) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(AnalyticsConstants.PAGE_VARIANT, pageVariant);
        return mapNewHashMap;
    }

    public void setPageVariant(String pageVariant) {
        this.pageVariant = pageVariant;
    }

    public String getPageVariant() {
        return this.pageVariant;
    }

    public void sendSWID(String swid) {
        if (swid != null) {
            this.analyticsHelper.setSwidTrackingInfo(swid);
            this.analyticsHelper.setSwidLinkageFields(swid);
            this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.KEY_SWID, swid);
        }
    }

    public void clearSWID() {
        this.analyticsHelper.setSwidTrackingInfo("");
        this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.KEY_SWID, "N/A");
    }

    public void recordHandledException(Exception e) {
        this.appMetricsHelper.recordHandledException(e);
    }

    public void setSingleReservationId(Item item) {
        AnalyticsModel analyticsModel = new AnalyticsModel(item, this);
        if (!Strings.isNullOrEmpty(item.getConfirmationNumber())) {
            this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.KEY_RESERVATION_NUMBER, item.getConfirmationNumber());
        }
        AtHomeStateEngine atHomeStateEngine = this.atHomeGuestData.getAtHomeStateEngine();
        Objects.requireNonNull(atHomeStateEngine);
        if (atHomeStateEngine.getState().equals("Post-Voyage")) {
            return;
        }
        setVoyageAttributes(analyticsModel.getShipName(), analyticsModel.getVoyageNumber());
    }

    public void setVoyageAttributes(String shipName, String voyageNumber) {
        this.appMetricsHelper.setCustomAttribute("shipName", shipName);
        this.appMetricsHelper.setCustomAttribute("voyageNumber", voyageNumber);
    }

    public void setMultipleReservationIds() {
        ReservationDataClass reservationsData = this.atHomeAnalyticsUtils.getReservationsData();
        if (reservationsData == null || reservationsData.getItems() == null || reservationsData.getItems().size() <= 0) {
            this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.KEY_RESERVATION_NUMBER, "N/A");
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Item> it = reservationsData.getItems().iterator();
        while (it.hasNext()) {
            String confirmationNumber = it.next().getConfirmationNumber();
            if (Strings.isNullOrEmpty(confirmationNumber)) {
                this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.KEY_RESERVATION_NUMBER, "N/A");
                return;
            } else {
                sb.append(confirmationNumber);
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
            }
        }
        this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.KEY_RESERVATION_NUMBER, sb.substring(0, sb.length() - 1));
    }

    public void setDefaultValueToReservationIds() {
        this.appMetricsHelper.setCustomAttribute(AnalyticsConstants.KEY_RESERVATION_NUMBER, "N/A");
    }

    public void recordPageLoadingWebFlows(String activityType, double loadTimeWeb, String error) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put("activity-type", activityType);
        mapNewHashMap.put(AnalyticsConstants.LOAD_TIME_WEB, Double.valueOf(loadTimeWeb / 1000.0d));
        Item selectedReservation = this.atHomeAnalyticsUtils.getSelectedReservation();
        if (selectedReservation != null) {
            mapNewHashMap.put(AnalyticsConstants.KEY_RESERVATION_NUMBER, selectedReservation.getConfirmationNumber());
        }
        if (error != null) {
            mapNewHashMap.put(AnalyticsConstants.WEB_FLOW_ERROR, error);
        }
        this.appMetricsHelper.recordCustomEvent(AnalyticsConstants.WEB_FLOW_EVENT_TYPE, AnalyticsConstants.AT_HOME_WEB_FLOW_EVENT_NAME, mapNewHashMap);
    }

    public void recordInvalidDataInAtHomeReservationList(String confirmationNumber, String reason) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(AnalyticsConstants.REASON_EVENT_ATTRIBUTE, reason);
        mapNewHashMap.put("confirmationNumber", confirmationNumber);
        this.appMetricsHelper.recordCustomEvent(AnalyticsConstants.INVALID_DATA_EVENT_TYPE, AnalyticsConstants.AT_HOME_RESERVATIONS_LIST_EVENT_NAME, mapNewHashMap);
    }

    public boolean isNotNullOrEmptyReservations() {
        return this.atHomeAnalyticsUtils.isNotNullOrEmptyReservations();
    }

    private Map<String, String> getMagicBandCardContextData(String state) {
        HashMap mapNewHashMap = Maps.newHashMap();
        String str = AnalyticsConstants.MAGIC_BAND_CARD_STATES.get(state);
        mapNewHashMap.put("link.category=", "Dashboard");
        mapNewHashMap.put(AnalyticsConstants.PAGE_VARIANT, str);
        mapNewHashMap.put(AnalyticsConstants.CASTAWAY_ID, this.castAwayID);
        mapNewHashMap.put(AnalyticsConstants.CASTAWAY_LEVEL, this.castAwayLevel);
        return mapNewHashMap;
    }

    private Map<String, String> getBiteSizeCardContextData() {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put("link.category=", "Dashboard");
        mapNewHashMap.put(AnalyticsConstants.PAGE_VARIANT, AnalyticsConstants.PURCHASED);
        mapNewHashMap.put(AnalyticsConstants.CASTAWAY_ID, this.castAwayID);
        mapNewHashMap.put(AnalyticsConstants.CASTAWAY_LEVEL, this.castAwayLevel);
        return mapNewHashMap;
    }

    private Map<String, String> getOpenMDXContextData() {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put("link.category=", AnalyticsConstants.MAGIC_BANDS_MDX);
        return mapNewHashMap;
    }

    private Map<String, String> getPortArrivalCardContextData() {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(AnalyticsConstants.SELF_SERVICE_TYPE, AnalyticsConstants.PORT_ARRIVAL_TYPE);
        mapNewHashMap.put(AnalyticsConstants.ENTITY_TYPE, AnalyticsConstants.PORT_ARRIVAL_TYPE);
        mapNewHashMap.put(AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1));
        return mapNewHashMap;
    }

    public void trackSquareCardViewed(String state) {
        this.analyticsHelper.newAnalytics().addContextData(getMagicBandCardContextData(state)).trackAction(AnalyticsConstants.MAGIC_BAND_CARD_VIEWED);
    }

    public void trackBiteSizeCardViewed() {
        this.analyticsHelper.newAnalytics().addContextData(getBiteSizeCardContextData()).trackAction(AnalyticsConstants.MAGIC_BAND_CARD_VIEWED);
    }

    public void trackSquareCardLearnMore(String state) {
        this.analyticsHelper.newAnalytics().addContextData(getMagicBandCardContextData(state)).trackAction(AnalyticsConstants.MAGIC_BAND_CARD_LEARN_MORE);
    }

    public void trackSquareCardPurchase(String state) {
        this.analyticsHelper.newAnalytics().addContextData(getMagicBandCardContextData(state)).trackAction(AnalyticsConstants.MAGIC_BAND_CARD_PURCHASE);
    }

    public void trackBiteSizeCardManageBands() {
        this.analyticsHelper.newAnalytics().addContextData(getBiteSizeCardContextData()).trackAction(AnalyticsConstants.MAGIC_BAND_CARD_MANAGE_BANDS);
    }

    public void trackBiteSizeCardLearnMore() {
        this.analyticsHelper.newAnalytics().addContextData(getBiteSizeCardContextData()).trackAction(AnalyticsConstants.MAGIC_BAND_CARD_LEARN_MORE);
    }

    public void trackOpenMDXFromMagicBandHalfStack() {
        this.analyticsHelper.newAnalytics().addContextData(getOpenMDXContextData()).trackAction(AnalyticsConstants.MAGIC_BANDS_OPEN_MDX);
    }

    public void trackCloseMagicBandHalfStack() {
        this.analyticsHelper.newAnalytics().addContextData(AnalyticsConstants.MANAGE_DISNEYBAND_LINK_CATEGORY).trackAction(AnalyticsConstants.CLOSE_MANAGE_DISNEYBAND_HALFSTACK);
    }

    public void trackOpenMagicBandHalfStack() {
        this.analyticsHelper.newAnalytics().addContextData(AnalyticsConstants.MANAGE_DISNEYBAND_LINK_CATEGORY).trackAction(AnalyticsConstants.MANAGE_DISNEYBAND_HALFSTACK);
    }

    public void trackConnectToShipAction() {
        createBasicAnalytics().addContextData(AnalyticsConstants.CONNECT_TO_SHIP_LINK_CATEGORY).trackAction(AnalyticsConstants.CONNECT_TO_SHIP);
    }

    public void trackProhibitedItemsAcknowledgedAction(String category) {
        createSingleReservationAnalytics().addContextData(createServiceActionContext(category, null, AnalyticsConstants.PROHIBITED_ITEMS_SERVICE_TYPE, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsConstants.PROHIBITED_ITEMS_ACKNOWLEDGE_ACTION);
    }

    public void trackProhibitedItemsDetailsAction(String category) {
        createSingleReservationAnalytics().addContextData(createServiceActionContext(category, AnalyticsConstants.PROHIBITED_ITEMS_SERVICE_TYPE, null, null, null)).trackAction("view");
    }

    public void trackPortArrivalAction() {
        createSingleReservationAnalytics().addContextData(getPortArrivalCardContextData()).trackAction(AnalyticsConstants.PORT_ARRIVAL_ACTION);
    }

    public void recordSuccessAccountActivity() {
        recordAccountActivity(AnalyticsConstants.ACCOUNT_ACTIVITY_SUCCESS_STATE);
    }

    public void recordFailureAccountActivity() {
        recordAccountActivity(AnalyticsConstants.ACCOUNT_ACTIVITY_FAILURE_STATE);
    }

    public void recordCanceledAccountActivity() {
        recordAccountActivity(AnalyticsConstants.ACCOUNT_ACTIVITY_CANCELED_STATE);
    }

    private void recordAccountActivity(String state) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put("state", state);
        this.appMetricsHelper.recordCustomEvent("AccountActivity", AnalyticsConstants.ACCOUNT_ACTIVITY_AT_HOME_EVENT_NAME, mapNewHashMap);
    }

    public void recordLowTrustCheck(boolean isLowTrust, AccessTokenStatus tokenStatus) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(AnalyticsConstants.LOW_TRUST_NAME, Boolean.valueOf(isLowTrust));
        mapNewHashMap.put(AnalyticsConstants.EXPIRES_IN_NAME, Integer.valueOf(tokenStatus.getHighTrustExpiresIn()));
        this.appMetricsHelper.recordCustomEvent(AnalyticsConstants.AT_HOME_FORBIDDEN_SCOPE_EVENT_TYPE, AnalyticsConstants.AT_HOME_FORBIDDEN_SCOPE_EVENT_NAME, mapNewHashMap);
    }

    public void recordReservationListIntent(String errorMsg) {
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(AnalyticsConstants.TOKEN_ERROR_NAME, errorMsg);
        this.appMetricsHelper.recordCustomEvent(AnalyticsConstants.AT_HOME_FORBIDDEN_SCOPE_EVENT_TYPE, AnalyticsConstants.AT_HOME_FORBIDDEN_SCOPE_EVENT_NAME, mapNewHashMap);
    }

    public void trackAddDeepLinkClicked() {
        createBasicAnalytics().addContextData(AnalyticsConstants.RESERVATION_LIST_LINK_CATEGORY_CONTEXT).addContextData(AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1)).addContextData(AnalyticsConstants.SELF_SERVICE_TYPE, "addreservation").trackAction("addreservation");
    }

    public void trackUrlClicked() {
        createBasicAnalytics().addContextData(AnalyticsConstants.RESERVATION_LIST_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.ACTION_MY_PLANS_FIND_A_CRUISE);
    }
}
