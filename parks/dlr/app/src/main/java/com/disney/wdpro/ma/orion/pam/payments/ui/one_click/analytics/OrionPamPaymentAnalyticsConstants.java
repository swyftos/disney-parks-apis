package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b=\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002IJB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EJ\u000e\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020HR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants;", "", "<init>", "()V", "PRODUCT_STRING_KEY", "", "KEY_EVENTS", "SERVICE_NAME_KEY", "PAGE_VARIANT_KEY", "ONE_SOURCE_ID_KEY", "FLOW_NAME_KEY", "LINK_CATEGORY_KEY", "BOOKING_PARTY_SIZE_KEY", "M_PURCHASE_KEY", "M_PURCHASE_ID_KEY", "PAYMENT_METHOD_KEY", "ALERT_TITLE_KEY", "ALERT_MESSAGE_KEY", "PAGE_DETAIL_NAME_KEY", "SEARCH_WINDOW_DAYS_KEY", "SEARCH_DATE_KEY", "SEARCH_WINDOW_KEY", "SEARCH_TIME_KEY", "LOCATION_KEY", "DISCOVERY_SOURCE_KEY", "KEY_CONFLICT_MESSAGE", "SEARCH_RESULT_KEY", "STORE_KEY", "SERVICE_NAME_VALUE", "ALERT_TITLE_VALUE", "TIMER_WARNING_MESSAGE_VALUE", "VALUE_ORION_PRODUCT_CATEGORY", "VALUE_GPLUS_PRODUCT_CATEGORY", "VALUE_PAM_PRODUCT_CATEGORY", "FLOW_NAME_GENIE_PLUS_PURCHASE_VALUE", "FLOW_NAME_PAM_PURCHASE_VALUE", "FLOW_NAME_WARRIOR_PURCHASE_VALUE", "FLOW_NAME_EA_VALUE", "VALUE_SINGLE_PASS_PRODUCT_CATEGORY", "VALUE_MULTI_PASS_PRODUCT_CATEGORY", "VALUE_PREMIER_PASS_PRODUCT_CATEGORY", "VALUE_PAM_PURCHASE_LINK_CATEGORY", "VALUE_PREMIER_PURCHASE_LINK_CATEGORY", "VALUE_PAM_MODIFICATION_LINK_CATEGORY", "VALUE_PREMIER_MODIFICATION_LINK_CATEGORY", "STATE_TYPE_PLACEHOLDER", "ONE_CLICK_LOAD_STATE", "ONE_CLICK_MODIFIED_LOAD_STATE", "PAYMENT_SAVE_BILLING_ADDRESS_STATE", "PAYMENT_CONFIRMED_LOAD_STATE", "PAYMENT_MODIFICATION_CONFIRMED_LOAD_STATE", "ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE", "NON_ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE", "CLOSE_ONE_CLICK_ACTION", "USE_DIFFERENT_PAYMENT_METHOD_ACTION", "PURCHASE_WITH_CARD_ON_FILE_ACTION", "PAYMENT_UNSUCCESSFUL_ACTION", "PAYMENT_ERROR_ACTION", "PAYMENT_CARD_DECLINED_TITLE", "PAYMENT_SERVICE_ERROR_TITLE", "ONE_CLICK_TIME_RUNNING_OUT_ACTION", "ONE_CLICK_TIME_HAS_RUN_OUT_ACTION", "ONE_CLICK_RUNNING_OUT_OF_TIME_CLOSE_ACTION", "ONE_CLICK_TIME_RUN_OUT_START_OVER_ACTION", "TERMS_ACCEPTED_ACTION", "getTermsAndConditionsLoadStateForFlowType", "flowType", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "isOntario", "", "mapToCategory", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "PageVariant", "FlowType", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentAnalyticsConstants {
    public static final int $stable = 0;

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
    public static final String FLOW_NAME_WARRIOR_PURCHASE_VALUE = "Warrior_Purchase";

    @NotNull
    public static final OrionPamPaymentAnalyticsConstants INSTANCE = new OrionPamPaymentAnalyticsConstants();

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
    public static final String ONE_CLICK_LOAD_STATE = "commerce/checkout/consumer/oneclick/review";

    @NotNull
    public static final String ONE_CLICK_MODIFIED_LOAD_STATE = "modification/checkout/consumer/oneclick/review";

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
    public static final String PAYMENT_CONFIRMED_LOAD_STATE = "commerce/checkout/consumer/oneclick/confirmation";

    @NotNull
    public static final String PAYMENT_ERROR_ACTION = "PaymentError";

    @NotNull
    public static final String PAYMENT_METHOD_KEY = "paymentmethod";

    @NotNull
    public static final String PAYMENT_MODIFICATION_CONFIRMED_LOAD_STATE = "modification/checkout/consumer/oneclick/confirmation";

    @NotNull
    public static final String PAYMENT_SAVE_BILLING_ADDRESS_STATE = "modification/checkout/consumer/oneclick/savedbillingaddresses";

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
    public static final String SEARCH_RESULT_KEY = "search.results";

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
    public static final String STORE_KEY = "store";

    @NotNull
    public static final String TERMS_ACCEPTED_ACTION = "AcceptTerms";

    @NotNull
    public static final String TIMER_WARNING_MESSAGE_VALUE = "Time_Running_Out";

    @NotNull
    public static final String USE_DIFFERENT_PAYMENT_METHOD_ACTION = "UseADifferentPaymentMethod";

    @NotNull
    public static final String VALUE_GPLUS_PRODUCT_CATEGORY = "gplus";

    @NotNull
    public static final String VALUE_MULTI_PASS_PRODUCT_CATEGORY = "mupa";

    @NotNull
    public static final String VALUE_ORION_PRODUCT_CATEGORY = "EA";

    @NotNull
    public static final String VALUE_PAM_MODIFICATION_LINK_CATEGORY = "LightningLaneModification";

    @NotNull
    public static final String VALUE_PAM_PRODUCT_CATEGORY = "pam";

    @NotNull
    public static final String VALUE_PAM_PURCHASE_LINK_CATEGORY = "LightningLanePurchase";

    @NotNull
    public static final String VALUE_PREMIER_MODIFICATION_LINK_CATEGORY = "LLPremierModification";

    @NotNull
    public static final String VALUE_PREMIER_PASS_PRODUCT_CATEGORY = "ppa";

    @NotNull
    public static final String VALUE_PREMIER_PURCHASE_LINK_CATEGORY = "LLPremierPurchase";

    @NotNull
    public static final String VALUE_SINGLE_PASS_PRODUCT_CATEGORY = "sipa";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$FlowType;", "", "externalId", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "stateId", "", "flowName", "linkCategory", "<init>", "(Ljava/lang/String;ILcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExternalId", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "getStateId", "()Ljava/lang/String;", "getFlowName", "getLinkCategory", "PAM", "ULTIMATE", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FlowType {
        PAM(OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.PAM, OrionPamPaymentAnalyticsConstants.VALUE_PAM_PRODUCT_CATEGORY, "PAMPurchase", "PreArrivalPlanning"),
        ULTIMATE(OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.ULTIMATE, "ultimate", "ULTPurchase", "Ultimate");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType externalId;

        @NotNull
        private final String flowName;

        @NotNull
        private final String linkCategory;

        @NotNull
        private final String stateId;

        FlowType(OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType orderType, String str, String str2, String str3) {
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
        public final OrionPamPaymentsSheetActivity.PaymentSheetConfiguration.OrderType getExternalId() {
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/analytics/OrionPamPaymentAnalyticsConstants$PageVariant;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CARD_ON_FILE", "NO_CARD_ON_FILE", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanningOrderProductDomainModel.ProductType.values().length];
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.MULTI_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlanningOrderProductDomainModel.ProductType.ULTIMATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private OrionPamPaymentAnalyticsConstants() {
    }

    @NotNull
    public final String getTermsAndConditionsLoadStateForFlowType(@NotNull FlowType flowType, boolean isOntario) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return StringsKt.replace$default(isOntario ? ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE : NON_ONTARIO_TERMS_CONDITIONS_SCREEN_LOAD_STATE, STATE_TYPE_PLACEHOLDER, flowType.getStateId(), false, 4, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String mapToCategory(@NotNull PlanningOrderProductDomainModel.ProductType productType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(productType, "productType");
        int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
        if (i == 1) {
            return VALUE_SINGLE_PASS_PRODUCT_CATEGORY;
        }
        if (i == 2) {
            return VALUE_MULTI_PASS_PRODUCT_CATEGORY;
        }
        if (i == 3) {
            return VALUE_PREMIER_PASS_PRODUCT_CATEGORY;
        }
        throw new NoWhenBranchMatchedException();
    }
}
