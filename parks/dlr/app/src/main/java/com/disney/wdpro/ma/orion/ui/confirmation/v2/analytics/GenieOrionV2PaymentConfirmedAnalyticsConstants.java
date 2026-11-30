package com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics;

import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants;", "", "<init>", "()V", "STATE_TYPE_PLACEHOLDER", "", "STATE_PAYMENT_CONFIRMED_LOAD", "KEY_BOOKING_PARTY_SIZE", "KEY_BOOKING_DATE", "KEY_EVENTS", "KEY_FLOW_NAME", "KEY_LINK_CATEGORY", "KEY_M_PURCHASE", "KEY_MODIFICATION_CHANGE_TIME", "KEY_MODIFICATION_CHANGE_EXP", "KEY_MODIFICATION_CHANGE_DATE", "KEY_MODIFICATION_CHANGE_PRODUCT", "KEY_M_PURCHASE_ID", "KEY_PAGE_VARIANT", "KEY_PAYMENT_METHOD", "KEY_PRODUCT_STRING", "KEY_SEARCH_PARTY_SIZE", "KEY_SEARCH_DATE", "KEY_SEARCH_WINDOW_DAYS", "KEY_SERVICE_NAME", "VALUE_GENIE_PLUS_PURCHASE_PRODUCT_CATEGORY", "VALUE_PAM_PURCHASE_PRODUCT_CATEGORY", "VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME", "VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY", "VALUE_ORION_PRODUCT_CATEGORY", "VALUE_SERVICE_NAME", "getConfirmationLoadStateForFlowType", "flowType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "FlowType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenieOrionV2PaymentConfirmedAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final GenieOrionV2PaymentConfirmedAnalyticsConstants INSTANCE = new GenieOrionV2PaymentConfirmedAnalyticsConstants();

    @NotNull
    public static final String KEY_BOOKING_DATE = "booking.date";

    @NotNull
    public static final String KEY_BOOKING_PARTY_SIZE = "booking.partysize";

    @NotNull
    public static final String KEY_EVENTS = "&&events";

    @NotNull
    public static final String KEY_FLOW_NAME = "flow.name";

    @NotNull
    public static final String KEY_LINK_CATEGORY = "link.category";

    @NotNull
    public static final String KEY_MODIFICATION_CHANGE_DATE = "modification.chgdate";

    @NotNull
    public static final String KEY_MODIFICATION_CHANGE_EXP = "modification.chgexp";

    @NotNull
    public static final String KEY_MODIFICATION_CHANGE_PRODUCT = "modification.chgproduct";

    @NotNull
    public static final String KEY_MODIFICATION_CHANGE_TIME = "modification.chgtime";

    @NotNull
    public static final String KEY_M_PURCHASE = "m.purchase";

    @NotNull
    public static final String KEY_M_PURCHASE_ID = "m.purchaseid";

    @NotNull
    public static final String KEY_PAGE_VARIANT = "page.variant";

    @NotNull
    public static final String KEY_PAYMENT_METHOD = "paymentmethod";

    @NotNull
    public static final String KEY_PRODUCT_STRING = "&&products";

    @NotNull
    public static final String KEY_SEARCH_DATE = "search.date";

    @NotNull
    public static final String KEY_SEARCH_PARTY_SIZE = "search.partysize";

    @NotNull
    public static final String KEY_SEARCH_WINDOW_DAYS = "search.windowdays";

    @NotNull
    public static final String KEY_SERVICE_NAME = "service.name";

    @NotNull
    private static final String STATE_PAYMENT_CONFIRMED_LOAD = "commerce/experience/{state_type}/oneclickpurchase/confirmation ";

    @NotNull
    private static final String STATE_TYPE_PLACEHOLDER = "{state_type}";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME = "Genie_Plus_Purchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY = "GeniePlusPurchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_PRODUCT_CATEGORY = "gplus";

    @NotNull
    public static final String VALUE_ORION_PRODUCT_CATEGORY = "EA";

    @NotNull
    public static final String VALUE_PAM_PURCHASE_PRODUCT_CATEGORY = "pam";

    @NotNull
    public static final String VALUE_SERVICE_NAME = "OneClickPaymentModule";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/GenieOrionV2PaymentConfirmedAnalyticsConstants$FlowType;", "", "externalId", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "stateId", "", "flowName", "linkCategory", "<init>", "(Ljava/lang/String;ILcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExternalId", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "getStateId", "()Ljava/lang/String;", "getFlowName", "getLinkCategory", "GENIE", "INDIVIDUAL", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FlowType {
        GENIE(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.GENIE, "genieplus", "Genie_Plus_Purchase", "GeniePlusPurchase"),
        INDIVIDUAL(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.INDIVIDUAL, "expeditedaccess", "Genie_Expedited_Access", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY);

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

    private GenieOrionV2PaymentConfirmedAnalyticsConstants() {
    }

    @NotNull
    public final String getConfirmationLoadStateForFlowType(@NotNull FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return StringsKt.replace$default(STATE_PAYMENT_CONFIRMED_LOAD, STATE_TYPE_PLACEHOLDER, flowType.getStateId(), false, 4, (Object) null);
    }
}
