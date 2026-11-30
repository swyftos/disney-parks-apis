package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import com.disney.wdpro.dash.dao.f0;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u0000 [2\u00020\u0001:\f[\\]^_`abcdefBå\u0001\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\b\u0010?\u001a\u00020\u0003H\u0016J\u0006\u0010@\u001a\u00020\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010J\u001a\u00020\u0006HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010O\u001a\u00020\u0006HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0006HÆ\u0003J\t\u0010R\u001a\u00020\u0006HÆ\u0003J\t\u0010S\u001a\u00020\u0006HÆ\u0003J\t\u0010T\u001a\u00020\u0006HÆ\u0003Jô\u0001\u0010U\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010VJ\u0013\u0010W\u001a\u00020\u00062\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Y\u001a\u00020ZHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0011\u0010\u001b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b;\u0010%R\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0011\u0010\u001d\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u0011\u0010\u001e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b>\u0010%¨\u0006g"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder;", "", "siteId", "", "originUrl", "returnToOriginOnError", "", HybridUtilities.PARAM_KEY_ITEMS, "", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item;", "paymentSessionInfo", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PaymentSessionInfo;", "bypassPayment", "useMock", "orderType", f0.ANALYTICS_PROPERTY, "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Analytics;", "bypassWebLoader", "retrieveUrl", "priceChangeResolutionDetails", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionDetails;", "businessContext", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$BusinessContext;", "orderConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$OrderConfiguration;", "showTimer", "confirmationReturnBackCtaUrl", "useAbandonApi", "showErrorModal", "suppressConfBackLink", "showExpandedState", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PaymentSessionInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Analytics;ZLjava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionDetails;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$BusinessContext;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$OrderConfiguration;ZLjava/lang/String;ZZZZ)V", "getSiteId", "()Ljava/lang/String;", "getOriginUrl", "getReturnToOriginOnError", "()Z", "getItems", "()Ljava/util/List;", "getPaymentSessionInfo", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PaymentSessionInfo;", "getBypassPayment", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUseMock", "getOrderType", "getAnalytics", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Analytics;", "getBypassWebLoader", "getRetrieveUrl", "getPriceChangeResolutionDetails", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionDetails;", "getBusinessContext", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$BusinessContext;", "getOrderConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$OrderConfiguration;", "getShowTimer", "getConfirmationReturnBackCtaUrl", "getUseAbandonApi", "getShowErrorModal", "getSuppressConfBackLink", "getShowExpandedState", "toString", "encodeTicketOrder", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PaymentSessionInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Analytics;ZLjava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionDetails;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$BusinessContext;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$OrderConfiguration;ZLjava/lang/String;ZZZZ)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder;", "equals", "other", "hashCode", "", "Companion", "Item", "PaymentSessionInfo", "Analytics", "BusinessContext", "OrderConfiguration", "Basket", "GpBasket", "PricingSummary", "PriceChangeResolutionDetails", "PriceChangeResolutionAction", "TotalCost", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final /* data */ class TicketOrder {

    @NotNull
    public static final String DEFAULT_RETURN_URL = "/cart";

    @Nullable
    private final Analytics analytics;

    @Nullable
    private final BusinessContext businessContext;

    @Nullable
    private final Boolean bypassPayment;
    private final boolean bypassWebLoader;

    @Nullable
    private final String confirmationReturnBackCtaUrl;

    @Nullable
    private final List<Item> items;

    @Nullable
    private final OrderConfiguration orderConfiguration;

    @Nullable
    private final String orderType;

    @NotNull
    private final String originUrl;

    @Nullable
    private final PaymentSessionInfo paymentSessionInfo;

    @Nullable
    private final PriceChangeResolutionDetails priceChangeResolutionDetails;

    @Nullable
    private final String retrieveUrl;
    private final boolean returnToOriginOnError;
    private final boolean showErrorModal;
    private final boolean showExpandedState;
    private final boolean showTimer;

    @Nullable
    private final String siteId;
    private final boolean suppressConfBackLink;
    private final boolean useAbandonApi;

    @Nullable
    private final Boolean useMock;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Analytics;", "", "modificationType", "", "events", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getModificationType", "()Ljava/lang/String;", "getEvents", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Analytics {

        @Nullable
        private final List<String> events;

        @Nullable
        private final String modificationType;

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public Analytics(@Nullable String str) {
            List list = null;
            this(str, list, 2, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = analytics.modificationType;
            }
            if ((i & 2) != 0) {
                list = analytics.events;
            }
            return analytics.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModificationType() {
            return this.modificationType;
        }

        @Nullable
        public final List<String> component2() {
            return this.events;
        }

        @NotNull
        public final Analytics copy(@Nullable String modificationType, @Nullable List<String> events) {
            return new Analytics(modificationType, events);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.areEqual(this.modificationType, analytics.modificationType) && Intrinsics.areEqual(this.events, analytics.events);
        }

        @Nullable
        public final List<String> getEvents() {
            return this.events;
        }

        @Nullable
        public final String getModificationType() {
            return this.modificationType;
        }

        public int hashCode() {
            String str = this.modificationType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.events;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Analytics(modificationType=" + this.modificationType + ", events=" + this.events + ")";
        }

        @JvmOverloads
        public Analytics(@Nullable String str, @Nullable List<String> list) {
            this.modificationType = str;
            this.events = list;
        }

        public /* synthetic */ Analytics(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : list);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Basket;", "", "basketId", "", "pricingSummary", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PricingSummary;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PricingSummary;)V", "getBasketId", "()Ljava/lang/String;", "getPricingSummary", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PricingSummary;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Basket {

        @Nullable
        private final String basketId;

        @Nullable
        private final PricingSummary pricingSummary;

        @JvmOverloads
        public Basket(@Nullable String str, @Nullable PricingSummary pricingSummary) {
            this.basketId = str;
            this.pricingSummary = pricingSummary;
        }

        public static /* synthetic */ Basket copy$default(Basket basket, String str, PricingSummary pricingSummary, int i, Object obj) {
            if ((i & 1) != 0) {
                str = basket.basketId;
            }
            if ((i & 2) != 0) {
                pricingSummary = basket.pricingSummary;
            }
            return basket.copy(str, pricingSummary);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBasketId() {
            return this.basketId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PricingSummary getPricingSummary() {
            return this.pricingSummary;
        }

        @NotNull
        public final Basket copy(@Nullable String basketId, @Nullable PricingSummary pricingSummary) {
            return new Basket(basketId, pricingSummary);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Basket)) {
                return false;
            }
            Basket basket = (Basket) other;
            return Intrinsics.areEqual(this.basketId, basket.basketId) && Intrinsics.areEqual(this.pricingSummary, basket.pricingSummary);
        }

        @Nullable
        public final String getBasketId() {
            return this.basketId;
        }

        @Nullable
        public final PricingSummary getPricingSummary() {
            return this.pricingSummary;
        }

        public int hashCode() {
            String str = this.basketId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PricingSummary pricingSummary = this.pricingSummary;
            return iHashCode + (pricingSummary != null ? pricingSummary.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Basket(basketId=" + this.basketId + ", pricingSummary=" + this.pricingSummary + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$BusinessContext;", "", "salesFlow", "", "storeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSalesFlow", "()Ljava/lang/String;", "getStoreId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BusinessContext {

        @Nullable
        private final String salesFlow;

        @Nullable
        private final String storeId;

        @JvmOverloads
        public BusinessContext(@Nullable String str, @Nullable String str2) {
            this.salesFlow = str;
            this.storeId = str2;
        }

        public static /* synthetic */ BusinessContext copy$default(BusinessContext businessContext, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = businessContext.salesFlow;
            }
            if ((i & 2) != 0) {
                str2 = businessContext.storeId;
            }
            return businessContext.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSalesFlow() {
            return this.salesFlow;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStoreId() {
            return this.storeId;
        }

        @NotNull
        public final BusinessContext copy(@Nullable String salesFlow, @Nullable String storeId) {
            return new BusinessContext(salesFlow, storeId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BusinessContext)) {
                return false;
            }
            BusinessContext businessContext = (BusinessContext) other;
            return Intrinsics.areEqual(this.salesFlow, businessContext.salesFlow) && Intrinsics.areEqual(this.storeId, businessContext.storeId);
        }

        @Nullable
        public final String getSalesFlow() {
            return this.salesFlow;
        }

        @Nullable
        public final String getStoreId() {
            return this.storeId;
        }

        public int hashCode() {
            String str = this.salesFlow;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.storeId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BusinessContext(salesFlow=" + this.salesFlow + ", storeId=" + this.storeId + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$GpBasket;", "", "checkoutId", "", "pricingSummary", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PricingSummary;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PricingSummary;)V", "getCheckoutId", "()Ljava/lang/String;", "getPricingSummary", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PricingSummary;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GpBasket {

        @Nullable
        private final String checkoutId;

        @Nullable
        private final PricingSummary pricingSummary;

        @JvmOverloads
        public GpBasket(@Nullable String str, @Nullable PricingSummary pricingSummary) {
            this.checkoutId = str;
            this.pricingSummary = pricingSummary;
        }

        public static /* synthetic */ GpBasket copy$default(GpBasket gpBasket, String str, PricingSummary pricingSummary, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gpBasket.checkoutId;
            }
            if ((i & 2) != 0) {
                pricingSummary = gpBasket.pricingSummary;
            }
            return gpBasket.copy(str, pricingSummary);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCheckoutId() {
            return this.checkoutId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PricingSummary getPricingSummary() {
            return this.pricingSummary;
        }

        @NotNull
        public final GpBasket copy(@Nullable String checkoutId, @Nullable PricingSummary pricingSummary) {
            return new GpBasket(checkoutId, pricingSummary);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GpBasket)) {
                return false;
            }
            GpBasket gpBasket = (GpBasket) other;
            return Intrinsics.areEqual(this.checkoutId, gpBasket.checkoutId) && Intrinsics.areEqual(this.pricingSummary, gpBasket.pricingSummary);
        }

        @Nullable
        public final String getCheckoutId() {
            return this.checkoutId;
        }

        @Nullable
        public final PricingSummary getPricingSummary() {
            return this.pricingSummary;
        }

        public int hashCode() {
            String str = this.checkoutId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PricingSummary pricingSummary = this.pricingSummary;
            return iHashCode + (pricingSummary != null ? pricingSummary.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GpBasket(checkoutId=" + this.checkoutId + ", pricingSummary=" + this.pricingSummary + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\b'()*+,-.BM\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006/"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item;", "", "type", "", "productId", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$ProductId;", "quantity", "", "partyMix", "", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$PartyMix;", "configuration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Configuration;", AnalyticsContextData.KEY_PRICE, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$ProductId;ILjava/util/List;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Configuration;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getProductId", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$ProductId;", "getQuantity", "()I", "getPartyMix", "()Ljava/util/List;", "getConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Configuration;", "getPrice", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "Configuration", "PartyMix", "UnitPrice", "ProductId", "Guest", "Experiences", "Park", "Experience", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Item {

        @Nullable
        private final Configuration configuration;

        @Nullable
        private final List<PartyMix> partyMix;

        @Nullable
        private final String price;

        @Nullable
        private final ProductId productId;
        private final int quantity;

        @Nullable
        private final String type;

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001B½\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÂ\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\tHÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019¨\u0006@"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Configuration;", "", UniversalCheckoutHelper.MY_PLANS_URL_START_DATE_PARAMETER, "", "endDate", "ticketAffiliation", "productType", "productName", "numberOfDays", "", "flex", "", "addon", "startTime", "endTime", "analyticsCode", "guests", "", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Guest;", "experiences", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Experiences;", "validityDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getTicketAffiliation", "getProductType", "getProductName", "getNumberOfDays", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFlex", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAddon", "getStartTime", "getEndTime", "getAnalyticsCode", "getGuests", "()Ljava/util/List;", "getExperiences", "getValidityDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Configuration;", "equals", "other", "hashCode", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Configuration {

            @Nullable
            private final String addon;

            @Nullable
            private final String analyticsCode;

            @Nullable
            private final String endDate;

            @Nullable
            private final String endTime;

            @Nullable
            private final List<Experiences> experiences;

            @Nullable
            private final Boolean flex;

            @Nullable
            private final List<Guest> guests;

            @Nullable
            private final Integer numberOfDays;

            @Nullable
            private final String productName;

            @Nullable
            private final String productType;

            @Nullable
            private final String startDate;

            @Nullable
            private final String startTime;

            @Nullable
            private final String ticketAffiliation;

            @Nullable
            private final String validityDate;

            @JvmOverloads
            public Configuration() {
                this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getStartDate() {
                return this.startDate;
            }

            @Nullable
            /* JADX INFO: renamed from: component10, reason: from getter */
            public final String getEndTime() {
                return this.endTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component11, reason: from getter */
            public final String getAnalyticsCode() {
                return this.analyticsCode;
            }

            @Nullable
            public final List<Guest> component12() {
                return this.guests;
            }

            @Nullable
            public final List<Experiences> component13() {
                return this.experiences;
            }

            @Nullable
            /* JADX INFO: renamed from: component14, reason: from getter */
            public final String getValidityDate() {
                return this.validityDate;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getEndDate() {
                return this.endDate;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getTicketAffiliation() {
                return this.ticketAffiliation;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getProductType() {
                return this.productType;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getProductName() {
                return this.productName;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Integer getNumberOfDays() {
                return this.numberOfDays;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final Boolean getFlex() {
                return this.flex;
            }

            @Nullable
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getAddon() {
                return this.addon;
            }

            @Nullable
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getStartTime() {
                return this.startTime;
            }

            @NotNull
            public final Configuration copy(@Nullable String startDate, @Nullable String endDate, @Nullable String ticketAffiliation, @Nullable String productType, @Nullable String productName, @Nullable Integer numberOfDays, @Nullable Boolean flex, @Nullable String addon, @Nullable String startTime, @Nullable String endTime, @Nullable String analyticsCode, @Nullable List<Guest> guests, @Nullable List<Experiences> experiences, @Nullable String validityDate) {
                return new Configuration(startDate, endDate, ticketAffiliation, productType, productName, numberOfDays, flex, addon, startTime, endTime, analyticsCode, guests, experiences, validityDate);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Configuration)) {
                    return false;
                }
                Configuration configuration = (Configuration) other;
                return Intrinsics.areEqual(this.startDate, configuration.startDate) && Intrinsics.areEqual(this.endDate, configuration.endDate) && Intrinsics.areEqual(this.ticketAffiliation, configuration.ticketAffiliation) && Intrinsics.areEqual(this.productType, configuration.productType) && Intrinsics.areEqual(this.productName, configuration.productName) && Intrinsics.areEqual(this.numberOfDays, configuration.numberOfDays) && Intrinsics.areEqual(this.flex, configuration.flex) && Intrinsics.areEqual(this.addon, configuration.addon) && Intrinsics.areEqual(this.startTime, configuration.startTime) && Intrinsics.areEqual(this.endTime, configuration.endTime) && Intrinsics.areEqual(this.analyticsCode, configuration.analyticsCode) && Intrinsics.areEqual(this.guests, configuration.guests) && Intrinsics.areEqual(this.experiences, configuration.experiences) && Intrinsics.areEqual(this.validityDate, configuration.validityDate);
            }

            @Nullable
            public final String getAddon() {
                return this.addon;
            }

            @Nullable
            public final String getAnalyticsCode() {
                return this.analyticsCode;
            }

            @Nullable
            public final String getEndDate() {
                return this.endDate;
            }

            @Nullable
            public final String getEndTime() {
                return this.endTime;
            }

            @Nullable
            public final List<Experiences> getExperiences() {
                return this.experiences;
            }

            @Nullable
            public final Boolean getFlex() {
                return this.flex;
            }

            @Nullable
            public final List<Guest> getGuests() {
                return this.guests;
            }

            @Nullable
            public final Integer getNumberOfDays() {
                return this.numberOfDays;
            }

            @Nullable
            public final String getProductName() {
                return this.productName;
            }

            @Nullable
            public final String getProductType() {
                return this.productType;
            }

            @Nullable
            public final String getStartDate() {
                return this.startDate;
            }

            @Nullable
            public final String getStartTime() {
                return this.startTime;
            }

            @Nullable
            public final String getTicketAffiliation() {
                return this.ticketAffiliation;
            }

            @Nullable
            public final String getValidityDate() {
                return this.validityDate;
            }

            public int hashCode() {
                String str = this.startDate;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.endDate;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.ticketAffiliation;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.productType;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.productName;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                Integer num = this.numberOfDays;
                int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
                Boolean bool = this.flex;
                int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
                String str6 = this.addon;
                int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.startTime;
                int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.endTime;
                int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
                String str9 = this.analyticsCode;
                int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
                List<Guest> list = this.guests;
                int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
                List<Experiences> list2 = this.experiences;
                int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
                String str10 = this.validityDate;
                return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Configuration(startDate=" + this.startDate + ", endDate=" + this.endDate + ", ticketAffiliation=" + this.ticketAffiliation + ", productType=" + this.productType + ", productName=" + this.productName + ", numberOfDays=" + this.numberOfDays + ", flex=" + this.flex + ", addon=" + this.addon + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", analyticsCode=" + this.analyticsCode + ", guests=" + this.guests + ", experiences=" + this.experiences + ", validityDate=" + this.validityDate + ")";
            }

            @JvmOverloads
            public Configuration(@Nullable String str) {
                this(str, null, null, null, null, null, null, null, null, null, null, null, null, null, 16382, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2) {
                this(str, str2, null, null, null, null, null, null, null, null, null, null, null, null, 16380, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this(str, str2, str3, null, null, null, null, null, null, null, null, null, null, null, 16376, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this(str, str2, str3, str4, null, null, null, null, null, null, null, null, null, null, 16368, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
                this(str, str2, str3, str4, str5, null, null, null, null, null, null, null, null, null, 16352, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num) {
                this(str, str2, str3, str4, str5, num, null, null, null, null, null, null, null, null, 16320, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool) {
                this(str, str2, str3, str4, str5, num, bool, null, null, null, null, null, null, null, 16256, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str6) {
                this(str, str2, str3, str4, str5, num, bool, str6, null, null, null, null, null, null, 16128, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7) {
                this(str, str2, str3, str4, str5, num, bool, str6, str7, null, null, null, null, null, 15872, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
                this(str, str2, str3, str4, str5, num, bool, str6, str7, str8, null, null, null, null, 15360, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
                this(str, str2, str3, str4, str5, num, bool, str6, str7, str8, str9, null, null, null, 14336, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable List<Guest> list) {
                this(str, str2, str3, str4, str5, num, bool, str6, str7, str8, str9, list, null, null, 12288, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable List<Guest> list, @Nullable List<Experiences> list2) {
                this(str, str2, str3, str4, str5, num, bool, str6, str7, str8, str9, list, list2, null, 8192, null);
            }

            @JvmOverloads
            public Configuration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Boolean bool, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable List<Guest> list, @Nullable List<Experiences> list2, @Nullable String str10) {
                this.startDate = str;
                this.endDate = str2;
                this.ticketAffiliation = str3;
                this.productType = str4;
                this.productName = str5;
                this.numberOfDays = num;
                this.flex = bool;
                this.addon = str6;
                this.startTime = str7;
                this.endTime = str8;
                this.analyticsCode = str9;
                this.guests = list;
                this.experiences = list2;
                this.validityDate = str10;
            }

            public /* synthetic */ Configuration(String str, String str2, String str3, String str4, String str5, Integer num, Boolean bool, String str6, String str7, String str8, String str9, List list, List list2, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : list, (i & 4096) != 0 ? null : list2, (i & 8192) != 0 ? null : str10);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Experience;", "", "id", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Experience {

            @Nullable
            private final String id;

            @Nullable
            private final String type;

            @JvmOverloads
            public Experience(@Nullable String str, @Nullable String str2) {
                this.id = str;
                this.type = str2;
            }

            public static /* synthetic */ Experience copy$default(Experience experience, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = experience.id;
                }
                if ((i & 2) != 0) {
                    str2 = experience.type;
                }
                return experience.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getType() {
                return this.type;
            }

            @NotNull
            public final Experience copy(@Nullable String id, @Nullable String type) {
                return new Experience(id, type);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Experience)) {
                    return false;
                }
                Experience experience = (Experience) other;
                return Intrinsics.areEqual(this.id, experience.id) && Intrinsics.areEqual(this.type, experience.type);
            }

            @Nullable
            public final String getId() {
                return this.id;
            }

            @Nullable
            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.type;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Experience(id=" + this.id + ", type=" + this.type + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Experiences;", "", "experience", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Experience;", "park", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Park;", "startTime", "", "endTime", "<init>", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Experience;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Park;Ljava/lang/String;Ljava/lang/String;)V", "getExperience", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Experience;", "getPark", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Park;", "getStartTime", "()Ljava/lang/String;", "getEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Experiences {

            @Nullable
            private final String endTime;

            @Nullable
            private final Experience experience;

            @Nullable
            private final Park park;

            @Nullable
            private final String startTime;

            @JvmOverloads
            public Experiences(@Nullable Experience experience, @Nullable Park park, @Nullable String str, @Nullable String str2) {
                this.experience = experience;
                this.park = park;
                this.startTime = str;
                this.endTime = str2;
            }

            public static /* synthetic */ Experiences copy$default(Experiences experiences, Experience experience, Park park, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    experience = experiences.experience;
                }
                if ((i & 2) != 0) {
                    park = experiences.park;
                }
                if ((i & 4) != 0) {
                    str = experiences.startTime;
                }
                if ((i & 8) != 0) {
                    str2 = experiences.endTime;
                }
                return experiences.copy(experience, park, str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Experience getExperience() {
                return this.experience;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Park getPark() {
                return this.park;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getStartTime() {
                return this.startTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getEndTime() {
                return this.endTime;
            }

            @NotNull
            public final Experiences copy(@Nullable Experience experience, @Nullable Park park, @Nullable String startTime, @Nullable String endTime) {
                return new Experiences(experience, park, startTime, endTime);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Experiences)) {
                    return false;
                }
                Experiences experiences = (Experiences) other;
                return Intrinsics.areEqual(this.experience, experiences.experience) && Intrinsics.areEqual(this.park, experiences.park) && Intrinsics.areEqual(this.startTime, experiences.startTime) && Intrinsics.areEqual(this.endTime, experiences.endTime);
            }

            @Nullable
            public final String getEndTime() {
                return this.endTime;
            }

            @Nullable
            public final Experience getExperience() {
                return this.experience;
            }

            @Nullable
            public final Park getPark() {
                return this.park;
            }

            @Nullable
            public final String getStartTime() {
                return this.startTime;
            }

            public int hashCode() {
                Experience experience = this.experience;
                int iHashCode = (experience == null ? 0 : experience.hashCode()) * 31;
                Park park = this.park;
                int iHashCode2 = (iHashCode + (park == null ? 0 : park.hashCode())) * 31;
                String str = this.startTime;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.endTime;
                return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Experiences(experience=" + this.experience + ", park=" + this.park + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Guest;", "", "id", "", "idType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getIdType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Guest {

            @Nullable
            private final String id;

            @Nullable
            private final String idType;

            @JvmOverloads
            public Guest(@Nullable String str, @Nullable String str2) {
                this.id = str;
                this.idType = str2;
            }

            public static /* synthetic */ Guest copy$default(Guest guest, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = guest.id;
                }
                if ((i & 2) != 0) {
                    str2 = guest.idType;
                }
                return guest.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getIdType() {
                return this.idType;
            }

            @NotNull
            public final Guest copy(@Nullable String id, @Nullable String idType) {
                return new Guest(id, idType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Guest)) {
                    return false;
                }
                Guest guest = (Guest) other;
                return Intrinsics.areEqual(this.id, guest.id) && Intrinsics.areEqual(this.idType, guest.idType);
            }

            @Nullable
            public final String getId() {
                return this.id;
            }

            @Nullable
            public final String getIdType() {
                return this.idType;
            }

            public int hashCode() {
                String str = this.id;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.idType;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Guest(id=" + this.id + ", idType=" + this.idType + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$Park;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Park {

            @Nullable
            private final String id;

            @JvmOverloads
            public Park(@Nullable String str) {
                this.id = str;
            }

            public static /* synthetic */ Park copy$default(Park park, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = park.id;
                }
                return park.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            public final Park copy(@Nullable String id) {
                return new Park(id);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Park) && Intrinsics.areEqual(this.id, ((Park) other).id);
            }

            @Nullable
            public final String getId() {
                return this.id;
            }

            public int hashCode() {
                String str = this.id;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Park(id=" + this.id + ")";
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003JN\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$PartyMix;", "", "ageGroup", "", "quantity", "", "entitlementIds", "", "id", "unitPrice", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$UnitPrice;", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$UnitPrice;)V", "getAgeGroup", "()Ljava/lang/String;", "getQuantity", "()I", "getEntitlementIds", "()Ljava/util/List;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUnitPrice", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$UnitPrice;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$UnitPrice;)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$PartyMix;", "equals", "", "other", "hashCode", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartyMix {

            @Nullable
            private final String ageGroup;

            @Nullable
            private final List<String> entitlementIds;

            @Nullable
            private final Integer id;
            private final int quantity;

            @Nullable
            private final UnitPrice unitPrice;

            @JvmOverloads
            public PartyMix(@Nullable String str) {
                this(str, 0, null, null, null, 30, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PartyMix copy$default(PartyMix partyMix, String str, int i, List list, Integer num, UnitPrice unitPrice, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = partyMix.ageGroup;
                }
                if ((i2 & 2) != 0) {
                    i = partyMix.quantity;
                }
                if ((i2 & 4) != 0) {
                    list = partyMix.entitlementIds;
                }
                if ((i2 & 8) != 0) {
                    num = partyMix.id;
                }
                if ((i2 & 16) != 0) {
                    unitPrice = partyMix.unitPrice;
                }
                UnitPrice unitPrice2 = unitPrice;
                List list2 = list;
                return partyMix.copy(str, i, list2, num, unitPrice2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAgeGroup() {
                return this.ageGroup;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getQuantity() {
                return this.quantity;
            }

            @Nullable
            public final List<String> component3() {
                return this.entitlementIds;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Integer getId() {
                return this.id;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final UnitPrice getUnitPrice() {
                return this.unitPrice;
            }

            @NotNull
            public final PartyMix copy(@Nullable String ageGroup, int quantity, @Nullable List<String> entitlementIds, @Nullable Integer id, @Nullable UnitPrice unitPrice) {
                return new PartyMix(ageGroup, quantity, entitlementIds, id, unitPrice);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PartyMix)) {
                    return false;
                }
                PartyMix partyMix = (PartyMix) other;
                return Intrinsics.areEqual(this.ageGroup, partyMix.ageGroup) && this.quantity == partyMix.quantity && Intrinsics.areEqual(this.entitlementIds, partyMix.entitlementIds) && Intrinsics.areEqual(this.id, partyMix.id) && Intrinsics.areEqual(this.unitPrice, partyMix.unitPrice);
            }

            @Nullable
            public final String getAgeGroup() {
                return this.ageGroup;
            }

            @Nullable
            public final List<String> getEntitlementIds() {
                return this.entitlementIds;
            }

            @Nullable
            public final Integer getId() {
                return this.id;
            }

            public final int getQuantity() {
                return this.quantity;
            }

            @Nullable
            public final UnitPrice getUnitPrice() {
                return this.unitPrice;
            }

            public int hashCode() {
                String str = this.ageGroup;
                int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31;
                List<String> list = this.entitlementIds;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.id;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                UnitPrice unitPrice = this.unitPrice;
                return iHashCode3 + (unitPrice != null ? unitPrice.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "PartyMix(ageGroup=" + this.ageGroup + ", quantity=" + this.quantity + ", entitlementIds=" + this.entitlementIds + ", id=" + this.id + ", unitPrice=" + this.unitPrice + ")";
            }

            @JvmOverloads
            public PartyMix(@Nullable String str, int i) {
                this(str, i, null, null, null, 28, null);
            }

            @JvmOverloads
            public PartyMix(@Nullable String str, int i, @Nullable List<String> list) {
                this(str, i, list, null, null, 24, null);
            }

            @JvmOverloads
            public PartyMix(@Nullable String str, int i, @Nullable List<String> list, @Nullable Integer num) {
                this(str, i, list, num, null, 16, null);
            }

            @JvmOverloads
            public PartyMix(@Nullable String str, int i, @Nullable List<String> list, @Nullable Integer num, @Nullable UnitPrice unitPrice) {
                this.ageGroup = str;
                this.quantity = i;
                this.entitlementIds = list;
                this.id = num;
                this.unitPrice = unitPrice;
            }

            public /* synthetic */ PartyMix(String str, int i, List list, Integer num, UnitPrice unitPrice, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : unitPrice);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$ProductId;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProductId {

            @Nullable
            private final String value;

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public ProductId() {
                String str = null;
                this(str, 1, str);
            }

            public static /* synthetic */ ProductId copy$default(ProductId productId, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = productId.value;
                }
                return productId.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final ProductId copy(@Nullable String value) {
                return new ProductId(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ProductId) && Intrinsics.areEqual(this.value, ((ProductId) other).value);
            }

            @Nullable
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                String str = this.value;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProductId(value=" + this.value + ")";
            }

            @JvmOverloads
            public ProductId(@Nullable String str) {
                this.value = str;
            }

            public /* synthetic */ ProductId(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Item$UnitPrice;", "", "total", "", "subtotal", "tax", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTotal", "()Ljava/lang/String;", "getSubtotal", "getTax", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnitPrice {

            @Nullable
            private final String subtotal;

            @Nullable
            private final String tax;

            @Nullable
            private final String total;

            @JvmOverloads
            public UnitPrice(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.total = str;
                this.subtotal = str2;
                this.tax = str3;
            }

            public static /* synthetic */ UnitPrice copy$default(UnitPrice unitPrice, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = unitPrice.total;
                }
                if ((i & 2) != 0) {
                    str2 = unitPrice.subtotal;
                }
                if ((i & 4) != 0) {
                    str3 = unitPrice.tax;
                }
                return unitPrice.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTotal() {
                return this.total;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSubtotal() {
                return this.subtotal;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getTax() {
                return this.tax;
            }

            @NotNull
            public final UnitPrice copy(@Nullable String total, @Nullable String subtotal, @Nullable String tax) {
                return new UnitPrice(total, subtotal, tax);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UnitPrice)) {
                    return false;
                }
                UnitPrice unitPrice = (UnitPrice) other;
                return Intrinsics.areEqual(this.total, unitPrice.total) && Intrinsics.areEqual(this.subtotal, unitPrice.subtotal) && Intrinsics.areEqual(this.tax, unitPrice.tax);
            }

            @Nullable
            public final String getSubtotal() {
                return this.subtotal;
            }

            @Nullable
            public final String getTax() {
                return this.tax;
            }

            @Nullable
            public final String getTotal() {
                return this.total;
            }

            public int hashCode() {
                String str = this.total;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.subtotal;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.tax;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "UnitPrice(total=" + this.total + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ")";
            }
        }

        @JvmOverloads
        public Item(@Nullable String str, @Nullable ProductId productId, int i, @Nullable List<PartyMix> list, @Nullable Configuration configuration) {
            this(str, productId, i, list, configuration, null, 32, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Item copy$default(Item item, String str, ProductId productId, int i, List list, Configuration configuration, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = item.type;
            }
            if ((i2 & 2) != 0) {
                productId = item.productId;
            }
            if ((i2 & 4) != 0) {
                i = item.quantity;
            }
            if ((i2 & 8) != 0) {
                list = item.partyMix;
            }
            if ((i2 & 16) != 0) {
                configuration = item.configuration;
            }
            if ((i2 & 32) != 0) {
                str2 = item.price;
            }
            Configuration configuration2 = configuration;
            String str3 = str2;
            return item.copy(str, productId, i, list, configuration2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ProductId getProductId() {
            return this.productId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getQuantity() {
            return this.quantity;
        }

        @Nullable
        public final List<PartyMix> component4() {
            return this.partyMix;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Configuration getConfiguration() {
            return this.configuration;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @NotNull
        public final Item copy(@Nullable String type, @Nullable ProductId productId, int quantity, @Nullable List<PartyMix> partyMix, @Nullable Configuration configuration, @Nullable String price) {
            return new Item(type, productId, quantity, partyMix, configuration, price);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.type, item.type) && Intrinsics.areEqual(this.productId, item.productId) && this.quantity == item.quantity && Intrinsics.areEqual(this.partyMix, item.partyMix) && Intrinsics.areEqual(this.configuration, item.configuration) && Intrinsics.areEqual(this.price, item.price);
        }

        @Nullable
        public final Configuration getConfiguration() {
            return this.configuration;
        }

        @Nullable
        public final List<PartyMix> getPartyMix() {
            return this.partyMix;
        }

        @Nullable
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        public final ProductId getProductId() {
            return this.productId;
        }

        public final int getQuantity() {
            return this.quantity;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ProductId productId = this.productId;
            int iHashCode2 = (((iHashCode + (productId == null ? 0 : productId.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31;
            List<PartyMix> list = this.partyMix;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            Configuration configuration = this.configuration;
            int iHashCode4 = (iHashCode3 + (configuration == null ? 0 : configuration.hashCode())) * 31;
            String str2 = this.price;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Item(type=" + this.type + ", productId=" + this.productId + ", quantity=" + this.quantity + ", partyMix=" + this.partyMix + ", configuration=" + this.configuration + ", price=" + this.price + ")";
        }

        @JvmOverloads
        public Item(@Nullable String str, @Nullable ProductId productId, @Nullable List<PartyMix> list, @Nullable Configuration configuration) {
            this(str, productId, 0, list, configuration, null, 36, null);
        }

        @JvmOverloads
        public Item(@Nullable String str, @Nullable ProductId productId, int i, @Nullable List<PartyMix> list, @Nullable Configuration configuration, @Nullable String str2) {
            this.type = str;
            this.productId = productId;
            this.quantity = i;
            this.partyMix = list;
            this.configuration = configuration;
            this.price = str2;
        }

        public /* synthetic */ Item(String str, ProductId productId, int i, List list, Configuration configuration, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, productId, (i2 & 4) != 0 ? 0 : i, list, configuration, (i2 & 32) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$OrderConfiguration;", "", "ea", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Basket;", "gp", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$GpBasket;", "totalCost", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$TotalCost;", "<init>", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Basket;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$GpBasket;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$TotalCost;)V", "getEa", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$Basket;", "getGp", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$GpBasket;", "getTotalCost", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$TotalCost;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderConfiguration {

        @Nullable
        private final Basket ea;

        @Nullable
        private final GpBasket gp;

        @Nullable
        private final TotalCost totalCost;

        @JvmOverloads
        public OrderConfiguration(@Nullable Basket basket) {
            this(basket, null, null, 6, null);
        }

        public static /* synthetic */ OrderConfiguration copy$default(OrderConfiguration orderConfiguration, Basket basket, GpBasket gpBasket, TotalCost totalCost, int i, Object obj) {
            if ((i & 1) != 0) {
                basket = orderConfiguration.ea;
            }
            if ((i & 2) != 0) {
                gpBasket = orderConfiguration.gp;
            }
            if ((i & 4) != 0) {
                totalCost = orderConfiguration.totalCost;
            }
            return orderConfiguration.copy(basket, gpBasket, totalCost);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Basket getEa() {
            return this.ea;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GpBasket getGp() {
            return this.gp;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TotalCost getTotalCost() {
            return this.totalCost;
        }

        @NotNull
        public final OrderConfiguration copy(@Nullable Basket ea, @Nullable GpBasket gp, @Nullable TotalCost totalCost) {
            return new OrderConfiguration(ea, gp, totalCost);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderConfiguration)) {
                return false;
            }
            OrderConfiguration orderConfiguration = (OrderConfiguration) other;
            return Intrinsics.areEqual(this.ea, orderConfiguration.ea) && Intrinsics.areEqual(this.gp, orderConfiguration.gp) && Intrinsics.areEqual(this.totalCost, orderConfiguration.totalCost);
        }

        @Nullable
        public final Basket getEa() {
            return this.ea;
        }

        @Nullable
        public final GpBasket getGp() {
            return this.gp;
        }

        @Nullable
        public final TotalCost getTotalCost() {
            return this.totalCost;
        }

        public int hashCode() {
            Basket basket = this.ea;
            int iHashCode = (basket == null ? 0 : basket.hashCode()) * 31;
            GpBasket gpBasket = this.gp;
            int iHashCode2 = (iHashCode + (gpBasket == null ? 0 : gpBasket.hashCode())) * 31;
            TotalCost totalCost = this.totalCost;
            return iHashCode2 + (totalCost != null ? totalCost.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderConfiguration(ea=" + this.ea + ", gp=" + this.gp + ", totalCost=" + this.totalCost + ")";
        }

        @JvmOverloads
        public OrderConfiguration(@Nullable Basket basket, @Nullable GpBasket gpBasket) {
            this(basket, gpBasket, null, 4, null);
        }

        @JvmOverloads
        public OrderConfiguration(@Nullable Basket basket, @Nullable GpBasket gpBasket, @Nullable TotalCost totalCost) {
            this.ea = basket;
            this.gp = gpBasket;
            this.totalCost = totalCost;
        }

        public /* synthetic */ OrderConfiguration(Basket basket, GpBasket gpBasket, TotalCost totalCost, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(basket, (i & 2) != 0 ? null : gpBasket, (i & 4) != 0 ? null : totalCost);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PaymentSessionInfo;", "", "clientId", "", "hmacSecret", "email", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "getHmacSecret", "getEmail", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentSessionInfo {

        @NotNull
        private final String clientId;

        @Nullable
        private final String email;

        @NotNull
        private final String hmacSecret;

        @JvmOverloads
        public PaymentSessionInfo(@Nullable String str) {
            this(null, null, str, 3, null);
        }

        public static /* synthetic */ PaymentSessionInfo copy$default(PaymentSessionInfo paymentSessionInfo, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = paymentSessionInfo.clientId;
            }
            if ((i & 2) != 0) {
                str2 = paymentSessionInfo.hmacSecret;
            }
            if ((i & 4) != 0) {
                str3 = paymentSessionInfo.email;
            }
            return paymentSessionInfo.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getClientId() {
            return this.clientId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHmacSecret() {
            return this.hmacSecret;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        public final PaymentSessionInfo copy(@NotNull String clientId, @NotNull String hmacSecret, @Nullable String email) {
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            Intrinsics.checkNotNullParameter(hmacSecret, "hmacSecret");
            return new PaymentSessionInfo(clientId, hmacSecret, email);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentSessionInfo)) {
                return false;
            }
            PaymentSessionInfo paymentSessionInfo = (PaymentSessionInfo) other;
            return Intrinsics.areEqual(this.clientId, paymentSessionInfo.clientId) && Intrinsics.areEqual(this.hmacSecret, paymentSessionInfo.hmacSecret) && Intrinsics.areEqual(this.email, paymentSessionInfo.email);
        }

        @NotNull
        public final String getClientId() {
            return this.clientId;
        }

        @Nullable
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        public final String getHmacSecret() {
            return this.hmacSecret;
        }

        public int hashCode() {
            int iHashCode = ((this.clientId.hashCode() * 31) + this.hmacSecret.hashCode()) * 31;
            String str = this.email;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PaymentSessionInfo(clientId=" + this.clientId + ", hmacSecret=" + this.hmacSecret + ", email=" + this.email + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public PaymentSessionInfo(@NotNull String str, @Nullable String str2) {
            this(str, null, str2, 2, null);
            Intrinsics.checkNotNullParameter(str, "clientId");
        }

        @JvmOverloads
        public PaymentSessionInfo(@NotNull String str, @NotNull String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(str, "clientId");
            Intrinsics.checkNotNullParameter(str2, "hmacSecret");
            this.clientId = str;
            this.hmacSecret = str2;
            this.email = str3;
        }

        public /* synthetic */ PaymentSessionInfo(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "TESTPAYUI-GREEN" : str, (i & 2) != 0 ? "paymentsheetsecret" : str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;", "", "type", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PriceChangeResolutionAction {

        @Nullable
        private final String type;

        @Nullable
        private final String url;

        @JvmOverloads
        public PriceChangeResolutionAction(@Nullable String str, @Nullable String str2) {
            this.type = str;
            this.url = str2;
        }

        public static /* synthetic */ PriceChangeResolutionAction copy$default(PriceChangeResolutionAction priceChangeResolutionAction, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = priceChangeResolutionAction.type;
            }
            if ((i & 2) != 0) {
                str2 = priceChangeResolutionAction.url;
            }
            return priceChangeResolutionAction.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final PriceChangeResolutionAction copy(@Nullable String type, @Nullable String url) {
            return new PriceChangeResolutionAction(type, url);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceChangeResolutionAction)) {
                return false;
            }
            PriceChangeResolutionAction priceChangeResolutionAction = (PriceChangeResolutionAction) other;
            return Intrinsics.areEqual(this.type, priceChangeResolutionAction.type) && Intrinsics.areEqual(this.url, priceChangeResolutionAction.url);
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.url;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PriceChangeResolutionAction(type=" + this.type + ", url=" + this.url + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionDetails;", "", "decline", "", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;", "accept", "<init>", "([Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;[Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;)V", "getDecline", "()[Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;", "[Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;", "getAccept", "component1", "component2", "copy", "([Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;[Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionAction;)Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PriceChangeResolutionDetails;", "equals", "", "other", "hashCode", "", "toString", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PriceChangeResolutionDetails {

        @Nullable
        private final PriceChangeResolutionAction[] accept;

        @Nullable
        private final PriceChangeResolutionAction[] decline;

        @JvmOverloads
        public PriceChangeResolutionDetails(@Nullable PriceChangeResolutionAction[] priceChangeResolutionActionArr, @Nullable PriceChangeResolutionAction[] priceChangeResolutionActionArr2) {
            this.decline = priceChangeResolutionActionArr;
            this.accept = priceChangeResolutionActionArr2;
        }

        public static /* synthetic */ PriceChangeResolutionDetails copy$default(PriceChangeResolutionDetails priceChangeResolutionDetails, PriceChangeResolutionAction[] priceChangeResolutionActionArr, PriceChangeResolutionAction[] priceChangeResolutionActionArr2, int i, Object obj) {
            if ((i & 1) != 0) {
                priceChangeResolutionActionArr = priceChangeResolutionDetails.decline;
            }
            if ((i & 2) != 0) {
                priceChangeResolutionActionArr2 = priceChangeResolutionDetails.accept;
            }
            return priceChangeResolutionDetails.copy(priceChangeResolutionActionArr, priceChangeResolutionActionArr2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PriceChangeResolutionAction[] getDecline() {
            return this.decline;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PriceChangeResolutionAction[] getAccept() {
            return this.accept;
        }

        @NotNull
        public final PriceChangeResolutionDetails copy(@Nullable PriceChangeResolutionAction[] decline, @Nullable PriceChangeResolutionAction[] accept) {
            return new PriceChangeResolutionDetails(decline, accept);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceChangeResolutionDetails)) {
                return false;
            }
            PriceChangeResolutionDetails priceChangeResolutionDetails = (PriceChangeResolutionDetails) other;
            return Intrinsics.areEqual(this.decline, priceChangeResolutionDetails.decline) && Intrinsics.areEqual(this.accept, priceChangeResolutionDetails.accept);
        }

        @Nullable
        public final PriceChangeResolutionAction[] getAccept() {
            return this.accept;
        }

        @Nullable
        public final PriceChangeResolutionAction[] getDecline() {
            return this.decline;
        }

        public int hashCode() {
            PriceChangeResolutionAction[] priceChangeResolutionActionArr = this.decline;
            int iHashCode = (priceChangeResolutionActionArr == null ? 0 : Arrays.hashCode(priceChangeResolutionActionArr)) * 31;
            PriceChangeResolutionAction[] priceChangeResolutionActionArr2 = this.accept;
            return iHashCode + (priceChangeResolutionActionArr2 != null ? Arrays.hashCode(priceChangeResolutionActionArr2) : 0);
        }

        @NotNull
        public String toString() {
            return "PriceChangeResolutionDetails(decline=" + Arrays.toString(this.decline) + ", accept=" + Arrays.toString(this.accept) + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$PricingSummary;", "", "subtotal", "", "<init>", "(Ljava/lang/String;)V", "getSubtotal", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PricingSummary {

        @Nullable
        private final String subtotal;

        @JvmOverloads
        public PricingSummary(@Nullable String str) {
            this.subtotal = str;
        }

        public static /* synthetic */ PricingSummary copy$default(PricingSummary pricingSummary, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pricingSummary.subtotal;
            }
            return pricingSummary.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubtotal() {
            return this.subtotal;
        }

        @NotNull
        public final PricingSummary copy(@Nullable String subtotal) {
            return new PricingSummary(subtotal);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PricingSummary) && Intrinsics.areEqual(this.subtotal, ((PricingSummary) other).subtotal);
        }

        @Nullable
        public final String getSubtotal() {
            return this.subtotal;
        }

        public int hashCode() {
            String str = this.subtotal;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingSummary(subtotal=" + this.subtotal + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/TicketOrder$TotalCost;", "", "subtotal", "", "tax", "total", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubtotal", "()Ljava/lang/String;", "getTax", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TotalCost {

        @Nullable
        private final String subtotal;

        @Nullable
        private final String tax;

        @Nullable
        private final String total;

        @JvmOverloads
        public TotalCost(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.subtotal = str;
            this.tax = str2;
            this.total = str3;
        }

        public static /* synthetic */ TotalCost copy$default(TotalCost totalCost, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = totalCost.subtotal;
            }
            if ((i & 2) != 0) {
                str2 = totalCost.tax;
            }
            if ((i & 4) != 0) {
                str3 = totalCost.total;
            }
            return totalCost.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubtotal() {
            return this.subtotal;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTax() {
            return this.tax;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTotal() {
            return this.total;
        }

        @NotNull
        public final TotalCost copy(@Nullable String subtotal, @Nullable String tax, @Nullable String total) {
            return new TotalCost(subtotal, tax, total);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TotalCost)) {
                return false;
            }
            TotalCost totalCost = (TotalCost) other;
            return Intrinsics.areEqual(this.subtotal, totalCost.subtotal) && Intrinsics.areEqual(this.tax, totalCost.tax) && Intrinsics.areEqual(this.total, totalCost.total);
        }

        @Nullable
        public final String getSubtotal() {
            return this.subtotal;
        }

        @Nullable
        public final String getTax() {
            return this.tax;
        }

        @Nullable
        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            String str = this.subtotal;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.tax;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.total;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TotalCost(subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this(str, str2, false, list, paymentSessionInfo, bool, bool2, null, null, false, null, null, null, null, false, null, false, false, false, false, 1048452, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TicketOrder copy$default(TicketOrder ticketOrder, String str, String str2, boolean z, List list, PaymentSessionInfo paymentSessionInfo, Boolean bool, Boolean bool2, String str3, Analytics analytics, boolean z2, String str4, PriceChangeResolutionDetails priceChangeResolutionDetails, BusinessContext businessContext, OrderConfiguration orderConfiguration, boolean z3, String str5, boolean z4, boolean z5, boolean z6, boolean z7, int i, Object obj) {
        boolean z8;
        boolean z9;
        String str6 = (i & 1) != 0 ? ticketOrder.siteId : str;
        String str7 = (i & 2) != 0 ? ticketOrder.originUrl : str2;
        boolean z10 = (i & 4) != 0 ? ticketOrder.returnToOriginOnError : z;
        List list2 = (i & 8) != 0 ? ticketOrder.items : list;
        PaymentSessionInfo paymentSessionInfo2 = (i & 16) != 0 ? ticketOrder.paymentSessionInfo : paymentSessionInfo;
        Boolean bool3 = (i & 32) != 0 ? ticketOrder.bypassPayment : bool;
        Boolean bool4 = (i & 64) != 0 ? ticketOrder.useMock : bool2;
        String str8 = (i & 128) != 0 ? ticketOrder.orderType : str3;
        Analytics analytics2 = (i & 256) != 0 ? ticketOrder.analytics : analytics;
        boolean z11 = (i & 512) != 0 ? ticketOrder.bypassWebLoader : z2;
        String str9 = (i & 1024) != 0 ? ticketOrder.retrieveUrl : str4;
        PriceChangeResolutionDetails priceChangeResolutionDetails2 = (i & 2048) != 0 ? ticketOrder.priceChangeResolutionDetails : priceChangeResolutionDetails;
        BusinessContext businessContext2 = (i & 4096) != 0 ? ticketOrder.businessContext : businessContext;
        OrderConfiguration orderConfiguration2 = (i & 8192) != 0 ? ticketOrder.orderConfiguration : orderConfiguration;
        String str10 = str6;
        boolean z12 = (i & 16384) != 0 ? ticketOrder.showTimer : z3;
        String str11 = (i & 32768) != 0 ? ticketOrder.confirmationReturnBackCtaUrl : str5;
        boolean z13 = (i & 65536) != 0 ? ticketOrder.useAbandonApi : z4;
        boolean z14 = (i & 131072) != 0 ? ticketOrder.showErrorModal : z5;
        boolean z15 = (i & 262144) != 0 ? ticketOrder.suppressConfBackLink : z6;
        if ((i & 524288) != 0) {
            z9 = z15;
            z8 = ticketOrder.showExpandedState;
        } else {
            z8 = z7;
            z9 = z15;
        }
        return ticketOrder.copy(str10, str7, z10, list2, paymentSessionInfo2, bool3, bool4, str8, analytics2, z11, str9, priceChangeResolutionDetails2, businessContext2, orderConfiguration2, z12, str11, z13, z14, z9, z8);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSiteId() {
        return this.siteId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getBypassWebLoader() {
        return this.bypassWebLoader;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRetrieveUrl() {
        return this.retrieveUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PriceChangeResolutionDetails getPriceChangeResolutionDetails() {
        return this.priceChangeResolutionDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final BusinessContext getBusinessContext() {
        return this.businessContext;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final OrderConfiguration getOrderConfiguration() {
        return this.orderConfiguration;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShowTimer() {
        return this.showTimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getConfirmationReturnBackCtaUrl() {
        return this.confirmationReturnBackCtaUrl;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getUseAbandonApi() {
        return this.useAbandonApi;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShowErrorModal() {
        return this.showErrorModal;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getSuppressConfBackLink() {
        return this.suppressConfBackLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOriginUrl() {
        return this.originUrl;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getShowExpandedState() {
        return this.showExpandedState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getReturnToOriginOnError() {
        return this.returnToOriginOnError;
    }

    @Nullable
    public final List<Item> component4() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaymentSessionInfo getPaymentSessionInfo() {
        return this.paymentSessionInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getBypassPayment() {
        return this.bypassPayment;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getUseMock() {
        return this.useMock;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final TicketOrder copy(@Nullable String siteId, @NotNull String originUrl, boolean returnToOriginOnError, @Nullable List<Item> items, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bypassPayment, @Nullable Boolean useMock, @Nullable String orderType, @Nullable Analytics analytics, boolean bypassWebLoader, @Nullable String retrieveUrl, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration, boolean showTimer, @Nullable String confirmationReturnBackCtaUrl, boolean useAbandonApi, boolean showErrorModal, boolean suppressConfBackLink, boolean showExpandedState) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        return new TicketOrder(siteId, originUrl, returnToOriginOnError, items, paymentSessionInfo, bypassPayment, useMock, orderType, analytics, bypassWebLoader, retrieveUrl, priceChangeResolutionDetails, businessContext, orderConfiguration, showTimer, confirmationReturnBackCtaUrl, useAbandonApi, showErrorModal, suppressConfBackLink, showExpandedState);
    }

    @NotNull
    public final String encodeTicketOrder() throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(toString(), ViewAndSignAgreementFragment.UTF_8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketOrder)) {
            return false;
        }
        TicketOrder ticketOrder = (TicketOrder) other;
        return Intrinsics.areEqual(this.siteId, ticketOrder.siteId) && Intrinsics.areEqual(this.originUrl, ticketOrder.originUrl) && this.returnToOriginOnError == ticketOrder.returnToOriginOnError && Intrinsics.areEqual(this.items, ticketOrder.items) && Intrinsics.areEqual(this.paymentSessionInfo, ticketOrder.paymentSessionInfo) && Intrinsics.areEqual(this.bypassPayment, ticketOrder.bypassPayment) && Intrinsics.areEqual(this.useMock, ticketOrder.useMock) && Intrinsics.areEqual(this.orderType, ticketOrder.orderType) && Intrinsics.areEqual(this.analytics, ticketOrder.analytics) && this.bypassWebLoader == ticketOrder.bypassWebLoader && Intrinsics.areEqual(this.retrieveUrl, ticketOrder.retrieveUrl) && Intrinsics.areEqual(this.priceChangeResolutionDetails, ticketOrder.priceChangeResolutionDetails) && Intrinsics.areEqual(this.businessContext, ticketOrder.businessContext) && Intrinsics.areEqual(this.orderConfiguration, ticketOrder.orderConfiguration) && this.showTimer == ticketOrder.showTimer && Intrinsics.areEqual(this.confirmationReturnBackCtaUrl, ticketOrder.confirmationReturnBackCtaUrl) && this.useAbandonApi == ticketOrder.useAbandonApi && this.showErrorModal == ticketOrder.showErrorModal && this.suppressConfBackLink == ticketOrder.suppressConfBackLink && this.showExpandedState == ticketOrder.showExpandedState;
    }

    @Nullable
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final BusinessContext getBusinessContext() {
        return this.businessContext;
    }

    @Nullable
    public final Boolean getBypassPayment() {
        return this.bypassPayment;
    }

    public final boolean getBypassWebLoader() {
        return this.bypassWebLoader;
    }

    @Nullable
    public final String getConfirmationReturnBackCtaUrl() {
        return this.confirmationReturnBackCtaUrl;
    }

    @Nullable
    public final List<Item> getItems() {
        return this.items;
    }

    @Nullable
    public final OrderConfiguration getOrderConfiguration() {
        return this.orderConfiguration;
    }

    @Nullable
    public final String getOrderType() {
        return this.orderType;
    }

    @NotNull
    public final String getOriginUrl() {
        return this.originUrl;
    }

    @Nullable
    public final PaymentSessionInfo getPaymentSessionInfo() {
        return this.paymentSessionInfo;
    }

    @Nullable
    public final PriceChangeResolutionDetails getPriceChangeResolutionDetails() {
        return this.priceChangeResolutionDetails;
    }

    @Nullable
    public final String getRetrieveUrl() {
        return this.retrieveUrl;
    }

    public final boolean getReturnToOriginOnError() {
        return this.returnToOriginOnError;
    }

    public final boolean getShowErrorModal() {
        return this.showErrorModal;
    }

    public final boolean getShowExpandedState() {
        return this.showExpandedState;
    }

    public final boolean getShowTimer() {
        return this.showTimer;
    }

    @Nullable
    public final String getSiteId() {
        return this.siteId;
    }

    public final boolean getSuppressConfBackLink() {
        return this.suppressConfBackLink;
    }

    public final boolean getUseAbandonApi() {
        return this.useAbandonApi;
    }

    @Nullable
    public final Boolean getUseMock() {
        return this.useMock;
    }

    public int hashCode() {
        String str = this.siteId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.originUrl.hashCode()) * 31) + Boolean.hashCode(this.returnToOriginOnError)) * 31;
        List<Item> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        PaymentSessionInfo paymentSessionInfo = this.paymentSessionInfo;
        int iHashCode3 = (iHashCode2 + (paymentSessionInfo == null ? 0 : paymentSessionInfo.hashCode())) * 31;
        Boolean bool = this.bypassPayment;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.useMock;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.orderType;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Analytics analytics = this.analytics;
        int iHashCode7 = (((iHashCode6 + (analytics == null ? 0 : analytics.hashCode())) * 31) + Boolean.hashCode(this.bypassWebLoader)) * 31;
        String str3 = this.retrieveUrl;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PriceChangeResolutionDetails priceChangeResolutionDetails = this.priceChangeResolutionDetails;
        int iHashCode9 = (iHashCode8 + (priceChangeResolutionDetails == null ? 0 : priceChangeResolutionDetails.hashCode())) * 31;
        BusinessContext businessContext = this.businessContext;
        int iHashCode10 = (iHashCode9 + (businessContext == null ? 0 : businessContext.hashCode())) * 31;
        OrderConfiguration orderConfiguration = this.orderConfiguration;
        int iHashCode11 = (((iHashCode10 + (orderConfiguration == null ? 0 : orderConfiguration.hashCode())) * 31) + Boolean.hashCode(this.showTimer)) * 31;
        String str4 = this.confirmationReturnBackCtaUrl;
        return ((((((((iHashCode11 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.useAbandonApi)) * 31) + Boolean.hashCode(this.showErrorModal)) * 31) + Boolean.hashCode(this.suppressConfBackLink)) * 31) + Boolean.hashCode(this.showExpandedState);
    }

    @NotNull
    public String toString() {
        String json = GsonInstrumentation.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, null, null, false, null, null, null, null, false, null, false, false, false, false, 1048448, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, null, false, null, null, null, null, false, null, false, false, false, false, 1048320, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, false, null, null, null, null, false, null, false, false, false, false, 1048064, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, null, null, null, null, false, null, false, false, false, false, 1047552, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, null, null, null, false, null, false, false, false, false, 1046528, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, null, null, false, null, false, false, false, false, 1044480, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, businessContext, null, false, null, false, false, false, false, 1040384, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, businessContext, orderConfiguration, false, null, false, false, false, false, 1032192, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration, boolean z3) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, businessContext, orderConfiguration, z3, null, false, false, false, false, 1015808, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration, boolean z3, @Nullable String str5) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, businessContext, orderConfiguration, z3, str5, false, false, false, false, 983040, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration, boolean z3, @Nullable String str5, boolean z4) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, businessContext, orderConfiguration, z3, str5, z4, false, false, false, 917504, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration, boolean z3, @Nullable String str5, boolean z4, boolean z5) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, businessContext, orderConfiguration, z3, str5, z4, z5, false, false, 786432, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration, boolean z3, @Nullable String str5, boolean z4, boolean z5, boolean z6) {
        this(str, str2, z, list, paymentSessionInfo, bool, bool2, str3, analytics, z2, str4, priceChangeResolutionDetails, businessContext, orderConfiguration, z3, str5, z4, z5, z6, false, 524288, null);
        Intrinsics.checkNotNullParameter(str2, "originUrl");
    }

    @JvmOverloads
    public TicketOrder(@Nullable String str, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this(str, null, false, list, paymentSessionInfo, bool, bool2, null, null, false, null, null, null, null, false, null, false, false, false, false, 1048454, null);
    }

    @JvmOverloads
    public TicketOrder(@Nullable String str, @NotNull String str2, boolean z, @Nullable List<Item> list, @Nullable PaymentSessionInfo paymentSessionInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str3, @Nullable Analytics analytics, boolean z2, @Nullable String str4, @Nullable PriceChangeResolutionDetails priceChangeResolutionDetails, @Nullable BusinessContext businessContext, @Nullable OrderConfiguration orderConfiguration, boolean z3, @Nullable String str5, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(str2, "originUrl");
        this.siteId = str;
        this.originUrl = str2;
        this.returnToOriginOnError = z;
        this.items = list;
        this.paymentSessionInfo = paymentSessionInfo;
        this.bypassPayment = bool;
        this.useMock = bool2;
        this.orderType = str3;
        this.analytics = analytics;
        this.bypassWebLoader = z2;
        this.retrieveUrl = str4;
        this.priceChangeResolutionDetails = priceChangeResolutionDetails;
        this.businessContext = businessContext;
        this.orderConfiguration = orderConfiguration;
        this.showTimer = z3;
        this.confirmationReturnBackCtaUrl = str5;
        this.useAbandonApi = z4;
        this.showErrorModal = z5;
        this.suppressConfBackLink = z6;
        this.showExpandedState = z7;
    }

    public /* synthetic */ TicketOrder(String str, String str2, boolean z, List list, PaymentSessionInfo paymentSessionInfo, Boolean bool, Boolean bool2, String str3, Analytics analytics, boolean z2, String str4, PriceChangeResolutionDetails priceChangeResolutionDetails, BusinessContext businessContext, OrderConfiguration orderConfiguration, boolean z3, String str5, boolean z4, boolean z5, boolean z6, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? DEFAULT_RETURN_URL : str2, (i & 4) != 0 ? true : z, list, paymentSessionInfo, bool, bool2, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : analytics, (i & 512) != 0 ? true : z2, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : priceChangeResolutionDetails, (i & 4096) != 0 ? null : businessContext, (i & 8192) != 0 ? null : orderConfiguration, (i & 16384) != 0 ? false : z3, (32768 & i) != 0 ? null : str5, (65536 & i) != 0 ? false : z4, (131072 & i) != 0 ? false : z5, (262144 & i) != 0 ? false : z6, (i & 524288) != 0 ? false : z7);
    }
}
