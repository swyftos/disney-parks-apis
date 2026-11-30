package com.disney.wdpro.bookingservices.dto;

import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto;", "", "contentType", "", "items", "", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getContentType", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ItemsDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PricingModalDto {

    @NotNull
    private final String contentType;

    @NotNull
    private final List<ItemsDto> items;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001:\u000245Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\tHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0\tHÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003J\u0089\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00100\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0007HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto;", "", "contentType", "", "displayName", "itemType", "numberOfDays", "", "partyMix", "", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto;", "productTypeId", "sortingOrder", DineCrashHelper.DINE_RESERVATION_TYPE, "currentPricing", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PricingDto;", "updatedPricing", "paymentPlan", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", "getContentType", "()Ljava/lang/String;", "getDisplayName", "getItemType", "getNumberOfDays", "()I", "getPartyMix", "()Ljava/util/List;", "getProductTypeId", "getSortingOrder", "getType", "getCurrentPricing", "getUpdatedPricing", "getPaymentPlan", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "PartyMixDto", "PricingDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ItemsDto {

        @NotNull
        private final String contentType;

        @NotNull
        private final List<PricingDto> currentPricing;

        @NotNull
        private final String displayName;

        @NotNull
        private final String itemType;
        private final int numberOfDays;

        @NotNull
        private final List<PartyMixDto> partyMix;
        private final boolean paymentPlan;

        @NotNull
        private final String productTypeId;
        private final int sortingOrder;

        @NotNull
        private final String type;

        @NotNull
        private final List<PricingDto> updatedPricing;

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001:\u0003123B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010+\u001a\u00020\u0011HÆ\u0003Jo\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010-\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u000bHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto;", "", "ageGroup", "", "itemId", "alternateIdentifiers", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$AlternateIdentifiersDto;", "productName", "productId", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$ProductIdDto;", "quantity", "", "currentPricing", "", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$PricingDto;", "updatedPricing", "paymentPlan", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$AlternateIdentifiersDto;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$ProductIdDto;ILjava/util/List;Ljava/util/List;Z)V", "getAgeGroup", "()Ljava/lang/String;", "getItemId", "getAlternateIdentifiers", "()Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$AlternateIdentifiersDto;", "getProductName", "getProductId", "()Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$ProductIdDto;", "getQuantity", "()I", "getCurrentPricing", "()Ljava/util/List;", "getUpdatedPricing", "getPaymentPlan", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "PricingDto", "AlternateIdentifiersDto", "ProductIdDto", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartyMixDto {

            @NotNull
            private final String ageGroup;

            @NotNull
            private final AlternateIdentifiersDto alternateIdentifiers;

            @NotNull
            private final List<PricingDto> currentPricing;

            @NotNull
            private final String itemId;
            private final boolean paymentPlan;

            @NotNull
            private final ProductIdDto productId;

            @NotNull
            private final String productName;
            private final int quantity;

            @NotNull
            private final List<PricingDto> updatedPricing;

            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$AlternateIdentifiersDto;", "", "analytics", "", "Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$AlternateIdentifiersDto$Analytics;", "<init>", "(Ljava/util/List;)V", "getAnalytics", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Analytics", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class AlternateIdentifiersDto {

                @NotNull
                private final List<Analytics> analytics;

                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$AlternateIdentifiersDto$Analytics;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
                public static final /* data */ class Analytics {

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

                public AlternateIdentifiersDto(@NotNull List<Analytics> list) {
                    Intrinsics.checkNotNullParameter(list, "analytics");
                    this.analytics = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ AlternateIdentifiersDto copy$default(AlternateIdentifiersDto alternateIdentifiersDto, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = alternateIdentifiersDto.analytics;
                    }
                    return alternateIdentifiersDto.copy(list);
                }

                @NotNull
                public final List<Analytics> component1() {
                    return this.analytics;
                }

                @NotNull
                public final AlternateIdentifiersDto copy(@NotNull List<Analytics> analytics) {
                    Intrinsics.checkNotNullParameter(analytics, "analytics");
                    return new AlternateIdentifiersDto(analytics);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof AlternateIdentifiersDto) && Intrinsics.areEqual(this.analytics, ((AlternateIdentifiersDto) other).analytics);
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
                    return "AlternateIdentifiersDto(analytics=" + this.analytics + ")";
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$PricingDto;", "", "unit", "", "tax", "total", "currency", "localCurrency", "", "downPayment", "monthlyPayment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getUnit", "()Ljava/lang/String;", "getTax", "getTotal", "getCurrency", "getLocalCurrency", "()Z", "getDownPayment", "getMonthlyPayment", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class PricingDto {

                @NotNull
                private final String currency;

                @NotNull
                private final String downPayment;
                private final boolean localCurrency;

                @NotNull
                private final String monthlyPayment;

                @NotNull
                private final String tax;

                @NotNull
                private final String total;

                @NotNull
                private final String unit;

                public PricingDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull String str5, @NotNull String str6) {
                    Intrinsics.checkNotNullParameter(str, "unit");
                    Intrinsics.checkNotNullParameter(str2, "tax");
                    Intrinsics.checkNotNullParameter(str3, "total");
                    Intrinsics.checkNotNullParameter(str4, "currency");
                    Intrinsics.checkNotNullParameter(str5, "downPayment");
                    Intrinsics.checkNotNullParameter(str6, "monthlyPayment");
                    this.unit = str;
                    this.tax = str2;
                    this.total = str3;
                    this.currency = str4;
                    this.localCurrency = z;
                    this.downPayment = str5;
                    this.monthlyPayment = str6;
                }

                public static /* synthetic */ PricingDto copy$default(PricingDto pricingDto, String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = pricingDto.unit;
                    }
                    if ((i & 2) != 0) {
                        str2 = pricingDto.tax;
                    }
                    if ((i & 4) != 0) {
                        str3 = pricingDto.total;
                    }
                    if ((i & 8) != 0) {
                        str4 = pricingDto.currency;
                    }
                    if ((i & 16) != 0) {
                        z = pricingDto.localCurrency;
                    }
                    if ((i & 32) != 0) {
                        str5 = pricingDto.downPayment;
                    }
                    if ((i & 64) != 0) {
                        str6 = pricingDto.monthlyPayment;
                    }
                    String str7 = str5;
                    String str8 = str6;
                    boolean z2 = z;
                    String str9 = str3;
                    return pricingDto.copy(str, str2, str9, str4, z2, str7, str8);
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

                @NotNull
                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getDownPayment() {
                    return this.downPayment;
                }

                @NotNull
                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getMonthlyPayment() {
                    return this.monthlyPayment;
                }

                @NotNull
                public final PricingDto copy(@NotNull String unit, @NotNull String tax, @NotNull String total, @NotNull String currency, boolean localCurrency, @NotNull String downPayment, @NotNull String monthlyPayment) {
                    Intrinsics.checkNotNullParameter(unit, "unit");
                    Intrinsics.checkNotNullParameter(tax, "tax");
                    Intrinsics.checkNotNullParameter(total, "total");
                    Intrinsics.checkNotNullParameter(currency, "currency");
                    Intrinsics.checkNotNullParameter(downPayment, "downPayment");
                    Intrinsics.checkNotNullParameter(monthlyPayment, "monthlyPayment");
                    return new PricingDto(unit, tax, total, currency, localCurrency, downPayment, monthlyPayment);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof PricingDto)) {
                        return false;
                    }
                    PricingDto pricingDto = (PricingDto) other;
                    return Intrinsics.areEqual(this.unit, pricingDto.unit) && Intrinsics.areEqual(this.tax, pricingDto.tax) && Intrinsics.areEqual(this.total, pricingDto.total) && Intrinsics.areEqual(this.currency, pricingDto.currency) && this.localCurrency == pricingDto.localCurrency && Intrinsics.areEqual(this.downPayment, pricingDto.downPayment) && Intrinsics.areEqual(this.monthlyPayment, pricingDto.monthlyPayment);
                }

                @NotNull
                public final String getCurrency() {
                    return this.currency;
                }

                @NotNull
                public final String getDownPayment() {
                    return this.downPayment;
                }

                public final boolean getLocalCurrency() {
                    return this.localCurrency;
                }

                @NotNull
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
                    return (((((((((((this.unit.hashCode() * 31) + this.tax.hashCode()) * 31) + this.total.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.localCurrency)) * 31) + this.downPayment.hashCode()) * 31) + this.monthlyPayment.hashCode();
                }

                @NotNull
                public String toString() {
                    return "PricingDto(unit=" + this.unit + ", tax=" + this.tax + ", total=" + this.total + ", currency=" + this.currency + ", localCurrency=" + this.localCurrency + ", downPayment=" + this.downPayment + ", monthlyPayment=" + this.monthlyPayment + ")";
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PartyMixDto$ProductIdDto;", "", DineCrashHelper.DINE_RESERVATION_TYPE, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ProductIdDto {

                @NotNull
                private final String type;

                @NotNull
                private final String value;

                public ProductIdDto(@NotNull String str, @NotNull String str2) {
                    Intrinsics.checkNotNullParameter(str, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(str2, "value");
                    this.type = str;
                    this.value = str2;
                }

                public static /* synthetic */ ProductIdDto copy$default(ProductIdDto productIdDto, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = productIdDto.type;
                    }
                    if ((i & 2) != 0) {
                        str2 = productIdDto.value;
                    }
                    return productIdDto.copy(str, str2);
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
                public final ProductIdDto copy(@NotNull String type, @NotNull String value) {
                    Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
                    Intrinsics.checkNotNullParameter(value, "value");
                    return new ProductIdDto(type, value);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ProductIdDto)) {
                        return false;
                    }
                    ProductIdDto productIdDto = (ProductIdDto) other;
                    return Intrinsics.areEqual(this.type, productIdDto.type) && Intrinsics.areEqual(this.value, productIdDto.value);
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
                    return "ProductIdDto(type=" + this.type + ", value=" + this.value + ")";
                }
            }

            public PartyMixDto(@NotNull String str, @NotNull String str2, @NotNull AlternateIdentifiersDto alternateIdentifiersDto, @NotNull String str3, @NotNull ProductIdDto productIdDto, int i, @NotNull List<PricingDto> list, @NotNull List<PricingDto> list2, boolean z) {
                Intrinsics.checkNotNullParameter(str, "ageGroup");
                Intrinsics.checkNotNullParameter(str2, "itemId");
                Intrinsics.checkNotNullParameter(alternateIdentifiersDto, "alternateIdentifiers");
                Intrinsics.checkNotNullParameter(str3, "productName");
                Intrinsics.checkNotNullParameter(productIdDto, "productId");
                Intrinsics.checkNotNullParameter(list, "currentPricing");
                Intrinsics.checkNotNullParameter(list2, "updatedPricing");
                this.ageGroup = str;
                this.itemId = str2;
                this.alternateIdentifiers = alternateIdentifiersDto;
                this.productName = str3;
                this.productId = productIdDto;
                this.quantity = i;
                this.currentPricing = list;
                this.updatedPricing = list2;
                this.paymentPlan = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PartyMixDto copy$default(PartyMixDto partyMixDto, String str, String str2, AlternateIdentifiersDto alternateIdentifiersDto, String str3, ProductIdDto productIdDto, int i, List list, List list2, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = partyMixDto.ageGroup;
                }
                if ((i2 & 2) != 0) {
                    str2 = partyMixDto.itemId;
                }
                if ((i2 & 4) != 0) {
                    alternateIdentifiersDto = partyMixDto.alternateIdentifiers;
                }
                if ((i2 & 8) != 0) {
                    str3 = partyMixDto.productName;
                }
                if ((i2 & 16) != 0) {
                    productIdDto = partyMixDto.productId;
                }
                if ((i2 & 32) != 0) {
                    i = partyMixDto.quantity;
                }
                if ((i2 & 64) != 0) {
                    list = partyMixDto.currentPricing;
                }
                if ((i2 & 128) != 0) {
                    list2 = partyMixDto.updatedPricing;
                }
                if ((i2 & 256) != 0) {
                    z = partyMixDto.paymentPlan;
                }
                List list3 = list2;
                boolean z2 = z;
                int i3 = i;
                List list4 = list;
                ProductIdDto productIdDto2 = productIdDto;
                AlternateIdentifiersDto alternateIdentifiersDto2 = alternateIdentifiersDto;
                return partyMixDto.copy(str, str2, alternateIdentifiersDto2, str3, productIdDto2, i3, list4, list3, z2);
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
            public final AlternateIdentifiersDto getAlternateIdentifiers() {
                return this.alternateIdentifiers;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getProductName() {
                return this.productName;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final ProductIdDto getProductId() {
                return this.productId;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final int getQuantity() {
                return this.quantity;
            }

            @NotNull
            public final List<PricingDto> component7() {
                return this.currentPricing;
            }

            @NotNull
            public final List<PricingDto> component8() {
                return this.updatedPricing;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final boolean getPaymentPlan() {
                return this.paymentPlan;
            }

            @NotNull
            public final PartyMixDto copy(@NotNull String ageGroup, @NotNull String itemId, @NotNull AlternateIdentifiersDto alternateIdentifiers, @NotNull String productName, @NotNull ProductIdDto productId, int quantity, @NotNull List<PricingDto> currentPricing, @NotNull List<PricingDto> updatedPricing, boolean paymentPlan) {
                Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
                Intrinsics.checkNotNullParameter(itemId, "itemId");
                Intrinsics.checkNotNullParameter(alternateIdentifiers, "alternateIdentifiers");
                Intrinsics.checkNotNullParameter(productName, "productName");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(currentPricing, "currentPricing");
                Intrinsics.checkNotNullParameter(updatedPricing, "updatedPricing");
                return new PartyMixDto(ageGroup, itemId, alternateIdentifiers, productName, productId, quantity, currentPricing, updatedPricing, paymentPlan);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PartyMixDto)) {
                    return false;
                }
                PartyMixDto partyMixDto = (PartyMixDto) other;
                return Intrinsics.areEqual(this.ageGroup, partyMixDto.ageGroup) && Intrinsics.areEqual(this.itemId, partyMixDto.itemId) && Intrinsics.areEqual(this.alternateIdentifiers, partyMixDto.alternateIdentifiers) && Intrinsics.areEqual(this.productName, partyMixDto.productName) && Intrinsics.areEqual(this.productId, partyMixDto.productId) && this.quantity == partyMixDto.quantity && Intrinsics.areEqual(this.currentPricing, partyMixDto.currentPricing) && Intrinsics.areEqual(this.updatedPricing, partyMixDto.updatedPricing) && this.paymentPlan == partyMixDto.paymentPlan;
            }

            @NotNull
            public final String getAgeGroup() {
                return this.ageGroup;
            }

            @NotNull
            public final AlternateIdentifiersDto getAlternateIdentifiers() {
                return this.alternateIdentifiers;
            }

            @NotNull
            public final List<PricingDto> getCurrentPricing() {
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
            public final ProductIdDto getProductId() {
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
            public final List<PricingDto> getUpdatedPricing() {
                return this.updatedPricing;
            }

            public int hashCode() {
                return (((((((((((((((this.ageGroup.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.alternateIdentifiers.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.productId.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.currentPricing.hashCode()) * 31) + this.updatedPricing.hashCode()) * 31) + Boolean.hashCode(this.paymentPlan);
            }

            @NotNull
            public String toString() {
                return "PartyMixDto(ageGroup=" + this.ageGroup + ", itemId=" + this.itemId + ", alternateIdentifiers=" + this.alternateIdentifiers + ", productName=" + this.productName + ", productId=" + this.productId + ", quantity=" + this.quantity + ", currentPricing=" + this.currentPricing + ", updatedPricing=" + this.updatedPricing + ", paymentPlan=" + this.paymentPlan + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/bookingservices/dto/PricingModalDto$ItemsDto$PricingDto;", "", "unit", "", "tax", "total", "downPayment", "monthlyPayment", "currency", "localCurrency", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getUnit", "()Ljava/lang/String;", "getTax", "getTotal", "getDownPayment", "getMonthlyPayment", "getCurrency", "getLocalCurrency", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PricingDto {

            @NotNull
            private final String currency;

            @NotNull
            private final String downPayment;
            private final boolean localCurrency;

            @NotNull
            private final String monthlyPayment;

            @NotNull
            private final String tax;

            @NotNull
            private final String total;

            @NotNull
            private final String unit;

            public PricingDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, boolean z) {
                Intrinsics.checkNotNullParameter(str, "unit");
                Intrinsics.checkNotNullParameter(str2, "tax");
                Intrinsics.checkNotNullParameter(str3, "total");
                Intrinsics.checkNotNullParameter(str4, "downPayment");
                Intrinsics.checkNotNullParameter(str5, "monthlyPayment");
                Intrinsics.checkNotNullParameter(str6, "currency");
                this.unit = str;
                this.tax = str2;
                this.total = str3;
                this.downPayment = str4;
                this.monthlyPayment = str5;
                this.currency = str6;
                this.localCurrency = z;
            }

            public static /* synthetic */ PricingDto copy$default(PricingDto pricingDto, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pricingDto.unit;
                }
                if ((i & 2) != 0) {
                    str2 = pricingDto.tax;
                }
                if ((i & 4) != 0) {
                    str3 = pricingDto.total;
                }
                if ((i & 8) != 0) {
                    str4 = pricingDto.downPayment;
                }
                if ((i & 16) != 0) {
                    str5 = pricingDto.monthlyPayment;
                }
                if ((i & 32) != 0) {
                    str6 = pricingDto.currency;
                }
                if ((i & 64) != 0) {
                    z = pricingDto.localCurrency;
                }
                String str7 = str6;
                boolean z2 = z;
                String str8 = str5;
                String str9 = str3;
                return pricingDto.copy(str, str2, str9, str4, str8, str7, z2);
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
            public final String getDownPayment() {
                return this.downPayment;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getMonthlyPayment() {
                return this.monthlyPayment;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getCurrency() {
                return this.currency;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getLocalCurrency() {
                return this.localCurrency;
            }

            @NotNull
            public final PricingDto copy(@NotNull String unit, @NotNull String tax, @NotNull String total, @NotNull String downPayment, @NotNull String monthlyPayment, @NotNull String currency, boolean localCurrency) {
                Intrinsics.checkNotNullParameter(unit, "unit");
                Intrinsics.checkNotNullParameter(tax, "tax");
                Intrinsics.checkNotNullParameter(total, "total");
                Intrinsics.checkNotNullParameter(downPayment, "downPayment");
                Intrinsics.checkNotNullParameter(monthlyPayment, "monthlyPayment");
                Intrinsics.checkNotNullParameter(currency, "currency");
                return new PricingDto(unit, tax, total, downPayment, monthlyPayment, currency, localCurrency);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PricingDto)) {
                    return false;
                }
                PricingDto pricingDto = (PricingDto) other;
                return Intrinsics.areEqual(this.unit, pricingDto.unit) && Intrinsics.areEqual(this.tax, pricingDto.tax) && Intrinsics.areEqual(this.total, pricingDto.total) && Intrinsics.areEqual(this.downPayment, pricingDto.downPayment) && Intrinsics.areEqual(this.monthlyPayment, pricingDto.monthlyPayment) && Intrinsics.areEqual(this.currency, pricingDto.currency) && this.localCurrency == pricingDto.localCurrency;
            }

            @NotNull
            public final String getCurrency() {
                return this.currency;
            }

            @NotNull
            public final String getDownPayment() {
                return this.downPayment;
            }

            public final boolean getLocalCurrency() {
                return this.localCurrency;
            }

            @NotNull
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
                return (((((((((((this.unit.hashCode() * 31) + this.tax.hashCode()) * 31) + this.total.hashCode()) * 31) + this.downPayment.hashCode()) * 31) + this.monthlyPayment.hashCode()) * 31) + this.currency.hashCode()) * 31) + Boolean.hashCode(this.localCurrency);
            }

            @NotNull
            public String toString() {
                return "PricingDto(unit=" + this.unit + ", tax=" + this.tax + ", total=" + this.total + ", downPayment=" + this.downPayment + ", monthlyPayment=" + this.monthlyPayment + ", currency=" + this.currency + ", localCurrency=" + this.localCurrency + ")";
            }
        }

        public ItemsDto(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, @NotNull List<PartyMixDto> list, @NotNull String str4, int i2, @NotNull String str5, @NotNull List<PricingDto> list2, @NotNull List<PricingDto> list3, boolean z) {
            Intrinsics.checkNotNullParameter(str, "contentType");
            Intrinsics.checkNotNullParameter(str2, "displayName");
            Intrinsics.checkNotNullParameter(str3, "itemType");
            Intrinsics.checkNotNullParameter(list, "partyMix");
            Intrinsics.checkNotNullParameter(str4, "productTypeId");
            Intrinsics.checkNotNullParameter(str5, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(list2, "currentPricing");
            Intrinsics.checkNotNullParameter(list3, "updatedPricing");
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
        public static /* synthetic */ ItemsDto copy$default(ItemsDto itemsDto, String str, String str2, String str3, int i, List list, String str4, int i2, String str5, List list2, List list3, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = itemsDto.contentType;
            }
            if ((i3 & 2) != 0) {
                str2 = itemsDto.displayName;
            }
            if ((i3 & 4) != 0) {
                str3 = itemsDto.itemType;
            }
            if ((i3 & 8) != 0) {
                i = itemsDto.numberOfDays;
            }
            if ((i3 & 16) != 0) {
                list = itemsDto.partyMix;
            }
            if ((i3 & 32) != 0) {
                str4 = itemsDto.productTypeId;
            }
            if ((i3 & 64) != 0) {
                i2 = itemsDto.sortingOrder;
            }
            if ((i3 & 128) != 0) {
                str5 = itemsDto.type;
            }
            if ((i3 & 256) != 0) {
                list2 = itemsDto.currentPricing;
            }
            if ((i3 & 512) != 0) {
                list3 = itemsDto.updatedPricing;
            }
            if ((i3 & 1024) != 0) {
                z = itemsDto.paymentPlan;
            }
            List list4 = list3;
            boolean z2 = z;
            String str6 = str5;
            List list5 = list2;
            String str7 = str4;
            int i4 = i2;
            List list6 = list;
            String str8 = str3;
            return itemsDto.copy(str, str2, str8, i, list6, str7, i4, str6, list5, list4, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        @NotNull
        public final List<PricingDto> component10() {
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
        public final List<PartyMixDto> component5() {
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

        @NotNull
        public final List<PricingDto> component9() {
            return this.currentPricing;
        }

        @NotNull
        public final ItemsDto copy(@NotNull String contentType, @NotNull String displayName, @NotNull String itemType, int numberOfDays, @NotNull List<PartyMixDto> partyMix, @NotNull String productTypeId, int sortingOrder, @NotNull String type, @NotNull List<PricingDto> currentPricing, @NotNull List<PricingDto> updatedPricing, boolean paymentPlan) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            Intrinsics.checkNotNullParameter(partyMix, "partyMix");
            Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
            Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
            Intrinsics.checkNotNullParameter(currentPricing, "currentPricing");
            Intrinsics.checkNotNullParameter(updatedPricing, "updatedPricing");
            return new ItemsDto(contentType, displayName, itemType, numberOfDays, partyMix, productTypeId, sortingOrder, type, currentPricing, updatedPricing, paymentPlan);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemsDto)) {
                return false;
            }
            ItemsDto itemsDto = (ItemsDto) other;
            return Intrinsics.areEqual(this.contentType, itemsDto.contentType) && Intrinsics.areEqual(this.displayName, itemsDto.displayName) && Intrinsics.areEqual(this.itemType, itemsDto.itemType) && this.numberOfDays == itemsDto.numberOfDays && Intrinsics.areEqual(this.partyMix, itemsDto.partyMix) && Intrinsics.areEqual(this.productTypeId, itemsDto.productTypeId) && this.sortingOrder == itemsDto.sortingOrder && Intrinsics.areEqual(this.type, itemsDto.type) && Intrinsics.areEqual(this.currentPricing, itemsDto.currentPricing) && Intrinsics.areEqual(this.updatedPricing, itemsDto.updatedPricing) && this.paymentPlan == itemsDto.paymentPlan;
        }

        @NotNull
        public final String getContentType() {
            return this.contentType;
        }

        @NotNull
        public final List<PricingDto> getCurrentPricing() {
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
        public final List<PartyMixDto> getPartyMix() {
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

        @NotNull
        public final List<PricingDto> getUpdatedPricing() {
            return this.updatedPricing;
        }

        public int hashCode() {
            return (((((((((((((((((((this.contentType.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.itemType.hashCode()) * 31) + Integer.hashCode(this.numberOfDays)) * 31) + this.partyMix.hashCode()) * 31) + this.productTypeId.hashCode()) * 31) + Integer.hashCode(this.sortingOrder)) * 31) + this.type.hashCode()) * 31) + this.currentPricing.hashCode()) * 31) + this.updatedPricing.hashCode()) * 31) + Boolean.hashCode(this.paymentPlan);
        }

        @NotNull
        public String toString() {
            return "ItemsDto(contentType=" + this.contentType + ", displayName=" + this.displayName + ", itemType=" + this.itemType + ", numberOfDays=" + this.numberOfDays + ", partyMix=" + this.partyMix + ", productTypeId=" + this.productTypeId + ", sortingOrder=" + this.sortingOrder + ", type=" + this.type + ", currentPricing=" + this.currentPricing + ", updatedPricing=" + this.updatedPricing + ", paymentPlan=" + this.paymentPlan + ")";
        }
    }

    public PricingModalDto(@NotNull String str, @NotNull List<ItemsDto> list) {
        Intrinsics.checkNotNullParameter(str, "contentType");
        Intrinsics.checkNotNullParameter(list, "items");
        this.contentType = str;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricingModalDto copy$default(PricingModalDto pricingModalDto, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pricingModalDto.contentType;
        }
        if ((i & 2) != 0) {
            list = pricingModalDto.items;
        }
        return pricingModalDto.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    public final List<ItemsDto> component2() {
        return this.items;
    }

    @NotNull
    public final PricingModalDto copy(@NotNull String contentType, @NotNull List<ItemsDto> items) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(items, "items");
        return new PricingModalDto(contentType, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricingModalDto)) {
            return false;
        }
        PricingModalDto pricingModalDto = (PricingModalDto) other;
        return Intrinsics.areEqual(this.contentType, pricingModalDto.contentType) && Intrinsics.areEqual(this.items, pricingModalDto.items);
    }

    @NotNull
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    public final List<ItemsDto> getItems() {
        return this.items;
    }

    public int hashCode() {
        return (this.contentType.hashCode() * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricingModalDto(contentType=" + this.contentType + ", items=" + this.items + ")";
    }
}
