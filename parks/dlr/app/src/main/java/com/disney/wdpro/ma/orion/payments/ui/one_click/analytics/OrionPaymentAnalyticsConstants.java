package com.disney.wdpro.ma.orion.payments.ui.one_click.analytics;

import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003>?@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u000209J\u000e\u0010:\u001a\u00020\u00052\u0006\u00108\u001a\u000209J\u0016\u0010;\u001a\u00020\u00052\u0006\u00108\u001a\u0002092\u0006\u0010<\u001a\u00020=R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants;", MAAnalyticsSList.EMPTY, "<init>", "()V", "PRODUCT_STRING_KEY", MAAnalyticsSList.EMPTY, "KEY_EVENTS", "SERVICE_NAME_KEY", "PAGE_VARIANT_KEY", "ONE_SOURCE_ID_KEY", "FLOW_NAME_KEY", "LINK_CATEGORY_KEY", "USER_ALERT_KEY", "BOOKING_PARTY_SIZE_KEY", "M_PURCHASE_KEY", "M_PURCHASE_ID_KEY", "PAYMENT_METHOD_KEY", "ALERT_TITLE_KEY", "ALERT_MESSAGE_KEY", "PAGE_DETAIL_NAME_KEY", "SEARCH_WINDOW_DAYS_KEY", "SEARCH_DATE_KEY", "SEARCH_WINDOW_KEY", "SEARCH_TIME_KEY", "LOCATION_KEY", "DISCOVERY_SOURCE_KEY", "KEY_CONFLICT_MESSAGE", "SERVICE_NAME_VALUE", "ALERT_TITLE_VALUE", "TIMER_WARNING_MESSAGE_VALUE", "VALUE_ORION_PRODUCT_CATEGORY", "VALUE_GPLUS_PRODUCT_CATEGORY", "VALUE_PAM_PRODUCT_CATEGORY", "FLOW_NAME_GENIE_PLUS_PURCHASE_VALUE", "FLOW_NAME_PAM_PURCHASE_VALUE", "FLOW_NAME_EA_VALUE", "STATE_TYPE_PLACEHOLDER", "ONE_CLICK_LOAD_STATE", "PAYMENT_CONFIRMED_LOAD_STATE", "ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE", "NON_ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE", "CLOSE_ONE_CLICK_ACTION", "USE_DIFFERENT_PAYMENT_METHOD_ACTION", "PURCHASE_WITH_CARD_ON_FILE_ACTION", "PAYMENT_UNSUCCESSFUL_ACTION", "PAYMENT_ERROR_ACTION", "PAYMENT_CARD_DECLINED_TITLE", "PAYMENT_SERVICE_ERROR_TITLE", "ONE_CLICK_TIME_RUNNING_OUT_ACTION", "ONE_CLICK_BOOKING_FAILURE_ACTION", "ONE_CLICK_BOOKING_FAILURE_START_OVER_ACTION", "ONE_CLICK_TIME_HAS_RUN_OUT_ACTION", "ONE_CLICK_RUNNING_OUT_OF_TIME_CLOSE_ACTION", "ONE_CLICK_TIME_RUN_OUT_START_OVER_ACTION", "TERMS_ACCEPTED_ACTION", "getLoadStateForFlowType", "flowType", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "getConfirmationLoadStateForFlowType", "getTermsAndConditionsLoadStateForFlowType", "isOntario", MAAnalyticsSList.EMPTY, "PAMOrderError", "PageVariant", "FlowType", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentAnalyticsConstants {

    @NotNull
    public static final String ALERT_MESSAGE_KEY = "alert.message";

    @NotNull
    public static final String ALERT_TITLE_KEY = "alert.title";

    @NotNull
    public static final String ALERT_TITLE_VALUE = "TimerAlert";

    @NotNull
    public static final String BOOKING_PARTY_SIZE_KEY = "booking.partysize";

    @NotNull
    public static final String CLOSE_ONE_CLICK_ACTION = "OneClickModuleDismiss";

    @NotNull
    public static final String DISCOVERY_SOURCE_KEY = "discovery.source";

    @NotNull
    public static final String FLOW_NAME_EA_VALUE = "Genie_Expedited_Access";

    @NotNull
    public static final String FLOW_NAME_GENIE_PLUS_PURCHASE_VALUE = "Genie_Plus_Purchase";

    @NotNull
    public static final String FLOW_NAME_KEY = "flow.name";

    @NotNull
    public static final String FLOW_NAME_PAM_PURCHASE_VALUE = "Pam_Purchase";

    @NotNull
    public static final OrionPaymentAnalyticsConstants INSTANCE = new OrionPaymentAnalyticsConstants();

    @NotNull
    public static final String KEY_CONFLICT_MESSAGE = "conflict.message";

    @NotNull
    public static final String KEY_EVENTS = "&&events";

    @NotNull
    public static final String LINK_CATEGORY_KEY = "link.category";

    @NotNull
    public static final String LOCATION_KEY = "location";

    @NotNull
    public static final String M_PURCHASE_ID_KEY = "m.purchaseid";

    @NotNull
    public static final String M_PURCHASE_KEY = "m.purchase";

    @NotNull
    private static final String NON_ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE = "commerce/experience/{state_type}/termsandconditions";

    @NotNull
    public static final String ONE_CLICK_BOOKING_FAILURE_ACTION = "{scheme}_premierpass_purchase_orderfailure_load";

    @NotNull
    public static final String ONE_CLICK_BOOKING_FAILURE_START_OVER_ACTION = "{scheme}_premierpass_purchase_orderfailure_startover";

    @NotNull
    private static final String ONE_CLICK_LOAD_STATE = "commerce/experience/{state_type}/oneclickpurchase/load";

    @NotNull
    public static final String ONE_CLICK_RUNNING_OUT_OF_TIME_CLOSE_ACTION = "Review_RunningOutOfTime_Close";

    @NotNull
    public static final String ONE_CLICK_TIME_HAS_RUN_OUT_ACTION = "Review_TimeHasRunOut";

    @NotNull
    public static final String ONE_CLICK_TIME_RUNNING_OUT_ACTION = "Review_RunningOutOfTime";

    @NotNull
    public static final String ONE_CLICK_TIME_RUN_OUT_START_OVER_ACTION = "Review_TimeRunOut_StartOver";

    @NotNull
    public static final String ONE_SOURCE_ID_KEY = "onesourceid";

    @NotNull
    private static final String ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE = "commerce/experience/{state_type}/ontariotermsandconditions";

    @NotNull
    public static final String PAGE_DETAIL_NAME_KEY = "page.detailname";

    @NotNull
    public static final String PAGE_VARIANT_KEY = "page.variant";

    @NotNull
    public static final String PAYMENT_CARD_DECLINED_TITLE = "Card_Declined";

    @NotNull
    private static final String PAYMENT_CONFIRMED_LOAD_STATE = "commerce/experience/{state_type}/oneclickpurchase/confirmation ";

    @NotNull
    public static final String PAYMENT_ERROR_ACTION = "PaymentError";

    @NotNull
    public static final String PAYMENT_METHOD_KEY = "paymentmethod";

    @NotNull
    public static final String PAYMENT_SERVICE_ERROR_TITLE = "Service_Error";

    @NotNull
    public static final String PAYMENT_UNSUCCESSFUL_ACTION = "PaymentUnsuccessful";

    @NotNull
    public static final String PRODUCT_STRING_KEY = "&&products";

    @NotNull
    public static final String PURCHASE_WITH_CARD_ON_FILE_ACTION = "PurchaseWithCardOnFile";

    @NotNull
    public static final String SEARCH_DATE_KEY = "search.date";

    @NotNull
    public static final String SEARCH_TIME_KEY = "search.time";

    @NotNull
    public static final String SEARCH_WINDOW_DAYS_KEY = "search.windowdays";

    @NotNull
    public static final String SEARCH_WINDOW_KEY = "search.window";

    @NotNull
    public static final String SERVICE_NAME_KEY = "service.name";

    @NotNull
    public static final String SERVICE_NAME_VALUE = "OneClickPaymentModule";

    @NotNull
    private static final String STATE_TYPE_PLACEHOLDER = "{state_type}";

    @NotNull
    public static final String TERMS_ACCEPTED_ACTION = "AcceptTerms";

    @NotNull
    public static final String TIMER_WARNING_MESSAGE_VALUE = "Time_Running_Out";

    @NotNull
    public static final String USER_ALERT_KEY = "user.alert";

    @NotNull
    public static final String USE_DIFFERENT_PAYMENT_METHOD_ACTION = "UseADifferentPaymentMethod";

    @NotNull
    public static final String VALUE_GPLUS_PRODUCT_CATEGORY = "gplus";

    @NotNull
    public static final String VALUE_ORION_PRODUCT_CATEGORY = "EA";

    @NotNull
    public static final String VALUE_PAM_PRODUCT_CATEGORY = "pam";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", MAAnalyticsSList.EMPTY, "externalId", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "stateId", MAAnalyticsSList.EMPTY, "flowName", "linkCategory", "<init>", "(Ljava/lang/String;ILcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExternalId", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "getStateId", "()Ljava/lang/String;", "getFlowName", "getLinkCategory", "GENIE", "INDIVIDUAL", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FlowType {
        GENIE(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.GENIE, "genieplus", OrionPaymentAnalyticsConstants.FLOW_NAME_GENIE_PLUS_PURCHASE_VALUE, "GeniePlusPurchase"),
        INDIVIDUAL(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.INDIVIDUAL, "expeditedaccess", OrionPaymentAnalyticsConstants.FLOW_NAME_EA_VALUE, "ExpeditedAccess");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType externalId;

        @NotNull
        private final String flowName;

        @NotNull
        private final String linkCategory;

        @NotNull
        private final String stateId;

        FlowType(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType orderType, String str, String str2, String str3) {
            this.externalId = orderType;
            this.stateId = str;
            this.flowName = str2;
            this.linkCategory = str3;
        }

        @NotNull
        public static EnumEntries<FlowType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType getExternalId() {
            return this.externalId;
        }

        @NotNull
        public final String getFlowName() {
            return this.flowName;
        }

        @NotNull
        public final String getLinkCategory() {
            return this.linkCategory;
        }

        @NotNull
        public final String getStateId() {
            return this.stateId;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$PAMOrderError;", MAAnalyticsSList.EMPTY, "value", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "BOOKING_FAILURE", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PAMOrderError {
        BOOKING_FAILURE("The operation couldn’t be completed. Booking Failure");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        PAMOrderError(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<PAMOrderError> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$PageVariant;", MAAnalyticsSList.EMPTY, "value", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CARD_ON_FILE", "NO_CARD_ON_FILE", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PageVariant {
        CARD_ON_FILE("Card_On_File_Avail"),
        NO_CARD_ON_FILE("No_Card_On_File");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        PageVariant(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<PageVariant> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    private OrionPaymentAnalyticsConstants() {
    }

    @NotNull
    public final String getConfirmationLoadStateForFlowType(@NotNull FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return StringsKt.replace$default(PAYMENT_CONFIRMED_LOAD_STATE, STATE_TYPE_PLACEHOLDER, flowType.getStateId(), false, 4, (Object) null);
    }

    @NotNull
    public final String getLoadStateForFlowType(@NotNull FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return StringsKt.replace$default(ONE_CLICK_LOAD_STATE, STATE_TYPE_PLACEHOLDER, flowType.getStateId(), false, 4, (Object) null);
    }

    @NotNull
    public final String getTermsAndConditionsLoadStateForFlowType(@NotNull FlowType flowType, boolean isOntario) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return StringsKt.replace$default(isOntario ? ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE : NON_ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE, STATE_TYPE_PLACEHOLDER, flowType.getStateId(), false, 4, (Object) null);
    }
}
