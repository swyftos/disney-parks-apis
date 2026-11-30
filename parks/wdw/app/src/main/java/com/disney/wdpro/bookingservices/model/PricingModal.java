package com.disney.wdpro.bookingservices.model;

import com.disney.wdpro.dine.util.DineCrashHelper;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal;", "Ljava/io/Serializable;", "contentType", "", "items", "", "Lcom/disney/wdpro/bookingservices/model/PricingModal$Item;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getContentType", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Item", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PricingModal implements Serializable {

    @NotNull
    private final String contentType;

    @NotNull
    private final List<Item> items;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u000256Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003J\u008d\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00100\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\u0007HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00067"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal$Item;", "Ljava/io/Serializable;", "contentType", "", "displayName", "itemType", "numberOfDays", "", "partyMix", "", "Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix;", "productTypeId", "sortingOrder", DineCrashHelper.DINE_RESERVATION_TYPE, "currentPricing", "Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$Pricing;", "updatedPricing", "paymentPlan", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", "getContentType", "()Ljava/lang/String;", "getDisplayName", "getItemType", "getNumberOfDays", "()I", "getPartyMix", "()Ljava/util/List;", "getProductTypeId", "getSortingOrder", "getType", "getCurrentPricing", "getUpdatedPricing", "getPaymentPlan", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", "PartyMix", "Pricing", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Item implements Serializable {

        @NotNull
        private final String contentType;

        @Nullable
        private final List<Pricing> currentPricing;

        @NotNull
        private final String displayName;

        @NotNull
        private final String itemType;
        private final int numberOfDays;

        @NotNull
        private final List<PartyMix> partyMix;
        private final boolean paymentPlan;

        @NotNull
        private final String productTypeId;
        private final int sortingOrder;

        @NotNull
        private final String type;

        @Nullable
        private final List<Pricing> updatedPricing;

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0003234B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010+\u001a\u00020\u0011HÆ\u0003Jo\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010-\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u000bHÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00065"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix;", "Ljava/io/Serializable;", "ageGroup", "", "itemId", "alternateIdentifiers", "Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$AlternateIdentifiers;", "productName", "productId", "Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$ProductId;", "quantity", "", "currentPricing", "", "Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$Pricing;", "updatedPricing", "paymentPlan", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$AlternateIdentifiers;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$ProductId;ILjava/util/List;Ljava/util/List;Z)V", "getAgeGroup", "()Ljava/lang/String;", "getItemId", "getAlternateIdentifiers", "()Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$AlternateIdentifiers;", "getProductName", "getProductId", "()Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$ProductId;", "getQuantity", "()I", "getCurrentPricing", "()Ljava/util/List;", "getUpdatedPricing", "getPaymentPlan", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "Pricing", "AlternateIdentifiers", "ProductId", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartyMix implements Serializable {

            @NotNull
            private final String ageGroup;

            @NotNull
            private final AlternateIdentifiers alternateIdentifiers;

            @NotNull
            private final List<Pricing> currentPricing;

            @NotNull
            private final String itemId;
            private final boolean paymentPlan;

            @NotNull
            private final ProductId productId;

            @NotNull
            private final String productName;
            private final int quantity;

            @NotNull
            private final List<Pricing> updatedPricing;

            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$AlternateIdentifiers;", "Ljava/io/Serializable;", "analytics", "", "Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$AlternateIdentifiers$Analytics;", "<init>", "(Ljava/util/List;)V", "getAnalytics", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Analytics", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class AlternateIdentifiers implements Serializable {

                @NotNull
                private final List<Analytics> analytics;

                @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$AlternateIdentifiers$Analytics;", "Ljava/io/Serializable;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class Analytics implements Serializable {

                    @NotNull
                    private final String value;

                    public Analytics(@NotNull String str) {
                        Intrinsics.checkNotNullParameter(str, "value");
                        this.value = str;
                    }

                    public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = analytics.value;
                        }
                        return analytics.copy(str);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getValue() {
                        return this.value;
                    }

                    @NotNull
                    public final Analytics copy(@NotNull String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        return new Analytics(value);
                    }

                    public boolean equals(@Nullable Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Analytics) && Intrinsics.areEqual(this.value, ((Analytics) other).value);
                    }

                    @NotNull
                    public final String getValue() {
                        return this.value;
                    }

                    public int hashCode() {
                        return this.value.hashCode();
                    }

                    @NotNull
                    public String toString() {
                        return "Analytics(value=" + this.value + ")";
                    }
                }

                public AlternateIdentifiers(@NotNull List<Analytics> list) {
                    Intrinsics.checkNotNullParameter(list, "analytics");
                    this.analytics = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ AlternateIdentifiers copy$default(AlternateIdentifiers alternateIdentifiers, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = alternateIdentifiers.analytics;
                    }
                    return alternateIdentifiers.copy(list);
                }

                @NotNull
                public final List<Analytics> component1() {
                    return this.analytics;
                }

                @NotNull
                public final AlternateIdentifiers copy(@NotNull List<Analytics> analytics) {
                    Intrinsics.checkNotNullParameter(analytics, "analytics");
                    return new AlternateIdentifiers(analytics);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof AlternateIdentifiers) && Intrinsics.areEqual(this.analytics, ((AlternateIdentifiers) other).analytics);
                }

                @NotNull
                public final List<Analytics> getAnalytics() {
                    return this.analytics;
                }

                public int hashCode() {
                    return this.analytics.hashCode();
                }

                @NotNull
                public String toString() {
                    return "AlternateIdentifiers(analytics=" + this.analytics + ")";
                }
            }

            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$Pricing;", "Ljava/io/Serializable;", "unit", "", "tax", "total", "currency", "localCurrency", "", "downPayment", "monthlyPayment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getUnit", "()Ljava/lang/String;", "getTax", "getTotal", "getCurrency", "getLocalCurrency", "()Z", "getDownPayment", "getMonthlyPayment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class Pricing implements Serializable {

                @NotNull
                private final String currency;

                @Nullable
                private final String downPayment;
                private final boolean localCurrency;

                @Nullable
                private final String monthlyPayment;

                @NotNull
                private final String tax;

                @NotNull
                private final String total;

                @NotNull
                private final String unit;

                public Pricing(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @Nullable String str5, @Nullable String str6) {
                    Intrinsics.checkNotNullParameter(str, "unit");
                    Intrinsics.checkNotNullParameter(str2, "tax");
                    Intrinsics.checkNotNullParameter(str3, "total");
                    Intrinsics.checkNotNullParameter(str4, "currency");
                    this.unit = str;
                    this.tax = str2;
                    this.total = str3;
                    this.currency = str4;
                    this.localCurrency = z;
                    this.downPayment = str5;
                    this.monthlyPayment = str6;
                }

                public static /* synthetic */ Pricing copy$default(Pricing pricing, String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = pricing.unit;
                    }
                    if ((i & 2) != 0) {
                        str2 = pricing.tax;
                    }
                    if ((i & 4) != 0) {
                        str3 = pricing.total;
                    }
                    if ((i & 8) != 0) {
                        str4 = pricing.currency;
                    }
                    if ((i & 16) != 0) {
                        z = pricing.localCurrency;
                    }
                    if ((i & 32) != 0) {
                        str5 = pricing.downPayment;
                    }
                    if ((i & 64) != 0) {
                        str6 = pricing.monthlyPayment;
                    }
                    String str7 = str5;
                    String str8 = str6;
                    boolean z2 = z;
                    String str9 = str3;
                    return pricing.copy(str, str2, str9, str4, z2, str7, str8);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getUnit() {
                    return this.unit;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getTax() {
                    return this.tax;
                }

                @NotNull
                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getTotal() {
                    return this.total;
                }

                @NotNull
                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getCurrency() {
                    return this.currency;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final boolean getLocalCurrency() {
                    return this.localCurrency;
                }

                @Nullable
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getDownPayment() {
                    return this.downPayment;
                }

                @Nullable
                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getMonthlyPayment() {
                    return this.monthlyPayment;
                }

                @NotNull
                public final Pricing copy(@NotNull String unit, @NotNull String tax, @NotNull String total, @NotNull String currency, boolean localCurrency, @Nullable String downPayment, @Nullable String monthlyPayment) {
                    Intrinsics.checkNotNullParameter(unit, "unit");
                    Intrinsics.checkNotNullParameter(tax, "tax");
                    Intrinsics.checkNotNullParameter(total, "total");
                    Intrinsics.checkNotNullParameter(currency, "currency");
                    return new Pricing(unit, tax, total, currency, localCurrency, downPayment, monthlyPayment);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Pricing)) {
                        return false;
                    }
                    Pricing pricing = (Pricing) other;
                    return Intrinsics.areEqual(this.unit, pricing.unit) && Intrinsics.areEqual(this.tax, pricing.tax) && Intrinsics.areEqual(this.total, pricing.total) && Intrinsics.areEqual(this.currency, pricing.currency) && this.localCurrency == pricing.localCurrency && Intrinsics.areEqual(this.downPayment, pricing.downPayment) && Intrinsics.areEqual(this.monthlyPayment, pricing.monthlyPayment);
                }

                @NotNull
                public final String getCurrency() {
                    return this.currency;
                }

                @Nullable
                public final String getDownPayment() {
                    return this.downPayment;
                }

                public final boolean getLocalCurrency() {
                    return this.localCurrency;
                }

                @Nullable
                public final String getMonthlyPayment() {
                    return this.monthlyPayment;
                }

                @NotNull
                public final String getTax() {
                    return this.tax;
                }

                @NotNull
                public final String getTotal() {
                    return this.total;
                }

                @NotNull
                public final String getUnit() {
                    return this.unit;
                }

                public int hashCode() {
                    int iHashCode = ((((((((this.unit.hashCode() * 31) + this.tax.hashCode()) * 31) + this.total.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.localCurrency)) * 31;
                    String str = this.downPayment;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.monthlyPayment;
                    return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "Pricing(unit=" + this.unit + ", tax=" + this.tax + ", total=" + this.total + ", currency=" + this.currency + ", localCurrency=" + this.localCurrency + ", downPayment=" + this.downPayment + ", monthlyPayment=" + this.monthlyPayment + ")";
                }
            }

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$PartyMix$ProductId;", "Ljava/io/Serializable;", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ProductId implements Serializable {

                @NotNull
                private final String type;

                @NotNull
                private final String value;

                public ProductId(@NotNull String str, @NotNull String str2) {
                    Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(str2, "value");
                    this.type = str;
                    this.value = str2;
                }

                public static /* synthetic */ ProductId copy$default(ProductId productId, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = productId.type;
                    }
                    if ((i & 2) != 0) {
                        str2 = productId.value;
                    }
                    return productId.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getValue() {
                    return this.value;
                }

                @NotNull
                public final ProductId copy(@NotNull String type, @NotNull String value) {
                    Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(value, "value");
                    return new ProductId(type, value);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ProductId)) {
                        return false;
                    }
                    ProductId productId = (ProductId) other;
                    return Intrinsics.areEqual(this.type, productId.type) && Intrinsics.areEqual(this.value, productId.value);
                }

                @NotNull
                public final String getType() {
                    return this.type;
                }

                @NotNull
                public final String getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return (this.type.hashCode() * 31) + this.value.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ProductId(type=" + this.type + ", value=" + this.value + ")";
                }
            }

            public PartyMix(@NotNull String str, @NotNull String str2, @NotNull AlternateIdentifiers alternateIdentifiers, @NotNull String str3, @NotNull ProductId productId, int i, @NotNull List<Pricing> list, @NotNull List<Pricing> list2, boolean z) {
                Intrinsics.checkNotNullParameter(str, "ageGroup");
                Intrinsics.checkNotNullParameter(str2, "itemId");
                Intrinsics.checkNotNullParameter(alternateIdentifiers, "alternateIdentifiers");
                Intrinsics.checkNotNullParameter(str3, "productName");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(list, "currentPricing");
                Intrinsics.checkNotNullParameter(list2, "updatedPricing");
                this.ageGroup = str;
                this.itemId = str2;
                this.alternateIdentifiers = alternateIdentifiers;
                this.productName = str3;
                this.productId = productId;
                this.quantity = i;
                this.currentPricing = list;
                this.updatedPricing = list2;
                this.paymentPlan = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PartyMix copy$default(PartyMix partyMix, String str, String str2, AlternateIdentifiers alternateIdentifiers, String str3, ProductId productId, int i, List list, List list2, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = partyMix.ageGroup;
                }
                if ((i2 & 2) != 0) {
                    str2 = partyMix.itemId;
                }
                if ((i2 & 4) != 0) {
                    alternateIdentifiers = partyMix.alternateIdentifiers;
                }
                if ((i2 & 8) != 0) {
                    str3 = partyMix.productName;
                }
                if ((i2 & 16) != 0) {
                    productId = partyMix.productId;
                }
                if ((i2 & 32) != 0) {
                    i = partyMix.quantity;
                }
                if ((i2 & 64) != 0) {
                    list = partyMix.currentPricing;
                }
                if ((i2 & 128) != 0) {
                    list2 = partyMix.updatedPricing;
                }
                if ((i2 & 256) != 0) {
                    z = partyMix.paymentPlan;
                }
                List list3 = list2;
                boolean z2 = z;
                int i3 = i;
                List list4 = list;
                ProductId productId2 = productId;
                AlternateIdentifiers alternateIdentifiers2 = alternateIdentifiers;
                return partyMix.copy(str, str2, alternateIdentifiers2, str3, productId2, i3, list4, list3, z2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAgeGroup() {
                return this.ageGroup;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getItemId() {
                return this.itemId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final AlternateIdentifiers getAlternateIdentifiers() {
                return this.alternateIdentifiers;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getProductName() {
                return this.productName;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final ProductId getProductId() {
                return this.productId;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final int getQuantity() {
                return this.quantity;
            }

            @NotNull
            public final List<Pricing> component7() {
                return this.currentPricing;
            }

            @NotNull
            public final List<Pricing> component8() {
                return this.updatedPricing;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final boolean getPaymentPlan() {
                return this.paymentPlan;
            }

            @NotNull
            public final PartyMix copy(@NotNull String ageGroup, @NotNull String itemId, @NotNull AlternateIdentifiers alternateIdentifiers, @NotNull String productName, @NotNull ProductId productId, int quantity, @NotNull List<Pricing> currentPricing, @NotNull List<Pricing> updatedPricing, boolean paymentPlan) {
                Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
                Intrinsics.checkNotNullParameter(itemId, "itemId");
                Intrinsics.checkNotNullParameter(alternateIdentifiers, "alternateIdentifiers");
                Intrinsics.checkNotNullParameter(productName, "productName");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(currentPricing, "currentPricing");
                Intrinsics.checkNotNullParameter(updatedPricing, "updatedPricing");
                return new PartyMix(ageGroup, itemId, alternateIdentifiers, productName, productId, quantity, currentPricing, updatedPricing, paymentPlan);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PartyMix)) {
                    return false;
                }
                PartyMix partyMix = (PartyMix) other;
                return Intrinsics.areEqual(this.ageGroup, partyMix.ageGroup) && Intrinsics.areEqual(this.itemId, partyMix.itemId) && Intrinsics.areEqual(this.alternateIdentifiers, partyMix.alternateIdentifiers) && Intrinsics.areEqual(this.productName, partyMix.productName) && Intrinsics.areEqual(this.productId, partyMix.productId) && this.quantity == partyMix.quantity && Intrinsics.areEqual(this.currentPricing, partyMix.currentPricing) && Intrinsics.areEqual(this.updatedPricing, partyMix.updatedPricing) && this.paymentPlan == partyMix.paymentPlan;
            }

            @NotNull
            public final String getAgeGroup() {
                return this.ageGroup;
            }

            @NotNull
            public final AlternateIdentifiers getAlternateIdentifiers() {
                return this.alternateIdentifiers;
            }

            @NotNull
            public final List<Pricing> getCurrentPricing() {
                return this.currentPricing;
            }

            @NotNull
            public final String getItemId() {
                return this.itemId;
            }

            public final boolean getPaymentPlan() {
                return this.paymentPlan;
            }

            @NotNull
            public final ProductId getProductId() {
                return this.productId;
            }

            @NotNull
            public final String getProductName() {
                return this.productName;
            }

            public final int getQuantity() {
                return this.quantity;
            }

            @NotNull
            public final List<Pricing> getUpdatedPricing() {
                return this.updatedPricing;
            }

            public int hashCode() {
                return (((((((((((((((this.ageGroup.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.alternateIdentifiers.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.productId.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.currentPricing.hashCode()) * 31) + this.updatedPricing.hashCode()) * 31) + Boolean.hashCode(this.paymentPlan);
            }

            @NotNull
            public String toString() {
                return "PartyMix(ageGroup=" + this.ageGroup + ", itemId=" + this.itemId + ", alternateIdentifiers=" + this.alternateIdentifiers + ", productName=" + this.productName + ", productId=" + this.productId + ", quantity=" + this.quantity + ", currentPricing=" + this.currentPricing + ", updatedPricing=" + this.updatedPricing + ", paymentPlan=" + this.paymentPlan + ")";
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/PricingModal$Item$Pricing;", "Ljava/io/Serializable;", "total", "", "currency", "localCurrency", "", "unit", "tax", "downPayment", "monthlyPayment", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTotal", "()Ljava/lang/String;", "getCurrency", "getLocalCurrency", "()Z", "getUnit", "getTax", "getDownPayment", "getMonthlyPayment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Pricing implements Serializable {

            @NotNull
            private final String currency;

            @Nullable
            private final String downPayment;
            private final boolean localCurrency;

            @Nullable
            private final String monthlyPayment;

            @Nullable
            private final String tax;

            @NotNull
            private final String total;

            @Nullable
            private final String unit;

            public Pricing(@NotNull String str, @NotNull String str2, boolean z, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
                Intrinsics.checkNotNullParameter(str, "total");
                Intrinsics.checkNotNullParameter(str2, "currency");
                this.total = str;
                this.currency = str2;
                this.localCurrency = z;
                this.unit = str3;
                this.tax = str4;
                this.downPayment = str5;
                this.monthlyPayment = str6;
            }

            public static /* synthetic */ Pricing copy$default(Pricing pricing, String str, String str2, boolean z, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pricing.total;
                }
                if ((i & 2) != 0) {
                    str2 = pricing.currency;
                }
                if ((i & 4) != 0) {
                    z = pricing.localCurrency;
                }
                if ((i & 8) != 0) {
                    str3 = pricing.unit;
                }
                if ((i & 16) != 0) {
                    str4 = pricing.tax;
                }
                if ((i & 32) != 0) {
                    str5 = pricing.downPayment;
                }
                if ((i & 64) != 0) {
                    str6 = pricing.monthlyPayment;
                }
                String str7 = str5;
                String str8 = str6;
                String str9 = str4;
                boolean z2 = z;
                return pricing.copy(str, str2, z2, str3, str9, str7, str8);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTotal() {
                return this.total;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCurrency() {
                return this.currency;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getLocalCurrency() {
                return this.localCurrency;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getUnit() {
                return this.unit;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getTax() {
                return this.tax;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getDownPayment() {
                return this.downPayment;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getMonthlyPayment() {
                return this.monthlyPayment;
            }

            @NotNull
            public final Pricing copy(@NotNull String total, @NotNull String currency, boolean localCurrency, @Nullable String unit, @Nullable String tax, @Nullable String downPayment, @Nullable String monthlyPayment) {
                Intrinsics.checkNotNullParameter(total, "total");
                Intrinsics.checkNotNullParameter(currency, "currency");
                return new Pricing(total, currency, localCurrency, unit, tax, downPayment, monthlyPayment);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Pricing)) {
                    return false;
                }
                Pricing pricing = (Pricing) other;
                return Intrinsics.areEqual(this.total, pricing.total) && Intrinsics.areEqual(this.currency, pricing.currency) && this.localCurrency == pricing.localCurrency && Intrinsics.areEqual(this.unit, pricing.unit) && Intrinsics.areEqual(this.tax, pricing.tax) && Intrinsics.areEqual(this.downPayment, pricing.downPayment) && Intrinsics.areEqual(this.monthlyPayment, pricing.monthlyPayment);
            }

            @NotNull
            public final String getCurrency() {
                return this.currency;
            }

            @Nullable
            public final String getDownPayment() {
                return this.downPayment;
            }

            public final boolean getLocalCurrency() {
                return this.localCurrency;
            }

            @Nullable
            public final String getMonthlyPayment() {
                return this.monthlyPayment;
            }

            @Nullable
            public final String getTax() {
                return this.tax;
            }

            @NotNull
            public final String getTotal() {
                return this.total;
            }

            @Nullable
            public final String getUnit() {
                return this.unit;
            }

            public int hashCode() {
                int iHashCode = ((((this.total.hashCode() * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.localCurrency)) * 31;
                String str = this.unit;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.tax;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.downPayment;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.monthlyPayment;
                return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Pricing(total=" + this.total + ", currency=" + this.currency + ", localCurrency=" + this.localCurrency + ", unit=" + this.unit + ", tax=" + this.tax + ", downPayment=" + this.downPayment + ", monthlyPayment=" + this.monthlyPayment + ")";
            }
        }

        public Item(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, @NotNull List<PartyMix> list, @NotNull String str4, int i2, @NotNull String str5, @Nullable List<Pricing> list2, @Nullable List<Pricing> list3, boolean z) {
            Intrinsics.checkNotNullParameter(str, "contentType");
            Intrinsics.checkNotNullParameter(str2, "displayName");
            Intrinsics.checkNotNullParameter(str3, "itemType");
            Intrinsics.checkNotNullParameter(list, "partyMix");
            Intrinsics.checkNotNullParameter(str4, "productTypeId");
            Intrinsics.checkNotNullParameter(str5, DineCrashHelper.DINE_RESERVATION_TYPE);
            this.contentType = str;
            this.displayName = str2;
            this.itemType = str3;
            this.numberOfDays = i;
            this.partyMix = list;
            this.productTypeId = str4;
            this.sortingOrder = i2;
            this.type = str5;
            this.currentPricing = list2;
            this.updatedPricing = list3;
            this.paymentPlan = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, int i, List list, String str4, int i2, String str5, List list2, List list3, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = item.contentType;
            }
            if ((i3 & 2) != 0) {
                str2 = item.displayName;
            }
            if ((i3 & 4) != 0) {
                str3 = item.itemType;
            }
            if ((i3 & 8) != 0) {
                i = item.numberOfDays;
            }
            if ((i3 & 16) != 0) {
                list = item.partyMix;
            }
            if ((i3 & 32) != 0) {
                str4 = item.productTypeId;
            }
            if ((i3 & 64) != 0) {
                i2 = item.sortingOrder;
            }
            if ((i3 & 128) != 0) {
                str5 = item.type;
            }
            if ((i3 & 256) != 0) {
                list2 = item.currentPricing;
            }
            if ((i3 & 512) != 0) {
                list3 = item.updatedPricing;
            }
            if ((i3 & 1024) != 0) {
                z = item.paymentPlan;
            }
            List list4 = list3;
            boolean z2 = z;
            String str6 = str5;
            List list5 = list2;
            String str7 = str4;
            int i4 = i2;
            List list6 = list;
            String str8 = str3;
            return item.copy(str, str2, str8, i, list6, str7, i4, str6, list5, list4, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        @Nullable
        public final List<Pricing> component10() {
            return this.updatedPricing;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getPaymentPlan() {
            return this.paymentPlan;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getItemType() {
            return this.itemType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getNumberOfDays() {
            return this.numberOfDays;
        }

        @NotNull
        public final List<PartyMix> component5() {
            return this.partyMix;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getProductTypeId() {
            return this.productTypeId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getSortingOrder() {
            return this.sortingOrder;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final List<Pricing> component9() {
            return this.currentPricing;
        }

        @NotNull
        public final Item copy(@NotNull String contentType, @NotNull String displayName, @NotNull String itemType, int numberOfDays, @NotNull List<PartyMix> partyMix, @NotNull String productTypeId, int sortingOrder, @NotNull String type, @Nullable List<Pricing> currentPricing, @Nullable List<Pricing> updatedPricing, boolean paymentPlan) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            Intrinsics.checkNotNullParameter(partyMix, "partyMix");
            Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
            Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
            return new Item(contentType, displayName, itemType, numberOfDays, partyMix, productTypeId, sortingOrder, type, currentPricing, updatedPricing, paymentPlan);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.contentType, item.contentType) && Intrinsics.areEqual(this.displayName, item.displayName) && Intrinsics.areEqual(this.itemType, item.itemType) && this.numberOfDays == item.numberOfDays && Intrinsics.areEqual(this.partyMix, item.partyMix) && Intrinsics.areEqual(this.productTypeId, item.productTypeId) && this.sortingOrder == item.sortingOrder && Intrinsics.areEqual(this.type, item.type) && Intrinsics.areEqual(this.currentPricing, item.currentPricing) && Intrinsics.areEqual(this.updatedPricing, item.updatedPricing) && this.paymentPlan == item.paymentPlan;
        }

        @NotNull
        public final String getContentType() {
            return this.contentType;
        }

        @Nullable
        public final List<Pricing> getCurrentPricing() {
            return this.currentPricing;
        }

        @NotNull
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        public final String getItemType() {
            return this.itemType;
        }

        public final int getNumberOfDays() {
            return this.numberOfDays;
        }

        @NotNull
        public final List<PartyMix> getPartyMix() {
            return this.partyMix;
        }

        public final boolean getPaymentPlan() {
            return this.paymentPlan;
        }

        @NotNull
        public final String getProductTypeId() {
            return this.productTypeId;
        }

        public final int getSortingOrder() {
            return this.sortingOrder;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final List<Pricing> getUpdatedPricing() {
            return this.updatedPricing;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.contentType.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.itemType.hashCode()) * 31) + Integer.hashCode(this.numberOfDays)) * 31) + this.partyMix.hashCode()) * 31) + this.productTypeId.hashCode()) * 31) + Integer.hashCode(this.sortingOrder)) * 31) + this.type.hashCode()) * 31;
            List<Pricing> list = this.currentPricing;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Pricing> list2 = this.updatedPricing;
            return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + Boolean.hashCode(this.paymentPlan);
        }

        @NotNull
        public String toString() {
            return "Item(contentType=" + this.contentType + ", displayName=" + this.displayName + ", itemType=" + this.itemType + ", numberOfDays=" + this.numberOfDays + ", partyMix=" + this.partyMix + ", productTypeId=" + this.productTypeId + ", sortingOrder=" + this.sortingOrder + ", type=" + this.type + ", currentPricing=" + this.currentPricing + ", updatedPricing=" + this.updatedPricing + ", paymentPlan=" + this.paymentPlan + ")";
        }
    }

    public PricingModal(@NotNull String str, @NotNull List<Item> list) {
        Intrinsics.checkNotNullParameter(str, "contentType");
        Intrinsics.checkNotNullParameter(list, "items");
        this.contentType = str;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricingModal copy$default(PricingModal pricingModal, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pricingModal.contentType;
        }
        if ((i & 2) != 0) {
            list = pricingModal.items;
        }
        return pricingModal.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    public final List<Item> component2() {
        return this.items;
    }

    @NotNull
    public final PricingModal copy(@NotNull String contentType, @NotNull List<Item> items) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(items, "items");
        return new PricingModal(contentType, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricingModal)) {
            return false;
        }
        PricingModal pricingModal = (PricingModal) other;
        return Intrinsics.areEqual(this.contentType, pricingModal.contentType) && Intrinsics.areEqual(this.items, pricingModal.items);
    }

    @NotNull
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    public int hashCode() {
        return (this.contentType.hashCode() * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricingModal(contentType=" + this.contentType + ", items=" + this.items + ")";
    }
}
