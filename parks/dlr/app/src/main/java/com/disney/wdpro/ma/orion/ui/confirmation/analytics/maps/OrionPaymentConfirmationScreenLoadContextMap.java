package com.disney.wdpro.ma.orion.ui.confirmation.analytics.maps;

import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.confirmation.analytics.maps.OrionPaymentConfirmationScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030&J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\u0085\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001J\u0013\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0006HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010$¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/analytics/maps/OrionPaymentConfirmationScreenLoadContextMap;", "", "pricePerUnit", "", "totalPrice", "partySize", "", "confirmationNumber", "facilityType", "paymentMethod", "flowType", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "oneSourceId", "productId", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "hasCreditCard", "", "isPrimaryIncluded", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;ZZ)V", "getPricePerUnit", "()Ljava/lang/String;", "getTotalPrice", "getPartySize", "()I", "getConfirmationNumber", "getFacilityType", "getPaymentMethod", "getFlowType", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionPaymentAnalyticsConstants$FlowType;", "getOneSourceId", "getProductId", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getHasCreditCard", "()Z", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPaymentConfirmationScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationNumber;

    @Nullable
    private final String facilityType;

    @NotNull
    private final OrionPaymentAnalyticsConstants.FlowType flowType;
    private final boolean hasCreditCard;
    private final boolean isPrimaryIncluded;

    @NotNull
    private final String oneSourceId;
    private final int partySize;

    @NotNull
    private final String paymentMethod;

    @NotNull
    private final String pricePerUnit;

    @Nullable
    private final String productId;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final String totalPrice;

    public OrionPaymentConfirmationScreenLoadContextMap(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @Nullable String str4, @NotNull String str5, @NotNull OrionPaymentAnalyticsConstants.FlowType flowType, @NotNull String str6, @Nullable String str7, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "pricePerUnit");
        Intrinsics.checkNotNullParameter(str2, "totalPrice");
        Intrinsics.checkNotNullParameter(str3, "confirmationNumber");
        Intrinsics.checkNotNullParameter(str5, "paymentMethod");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(str6, "oneSourceId");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        this.pricePerUnit = str;
        this.totalPrice = str2;
        this.partySize = i;
        this.confirmationNumber = str3;
        this.facilityType = str4;
        this.paymentMethod = str5;
        this.flowType = flowType;
        this.oneSourceId = str6;
        this.productId = str7;
        this.searchData = mAAnalyticsSearchData;
        this.hasCreditCard = z;
        this.isPrimaryIncluded = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionPaymentConfirmationScreenLoadContextMap orionPaymentConfirmationScreenLoadContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionPaymentConfirmationScreenLoadContextMap.isPrimaryIncluded) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        if (orionPaymentConfirmationScreenLoadContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionPaymentConfirmationScreenLoadContextMap.pricePerUnit);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionPaymentConfirmationScreenLoadContextMap orionPaymentConfirmationScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar17=" + orionPaymentConfirmationScreenLoadContextMap.searchData.getSearchWindowDays());
        builder.addConversionVar("eVar18=" + orionPaymentConfirmationScreenLoadContextMap.searchData.getSearchDate());
        builder.addConversionVar("eVar15=" + orionPaymentConfirmationScreenLoadContextMap.confirmationNumber);
        String str = orionPaymentConfirmationScreenLoadContextMap.facilityType;
        if (str != null) {
            builder.addConversionVar("eVar36=:" + str);
        }
        builder.addConversionVar("eVar104=" + orionPaymentConfirmationScreenLoadContextMap.partySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionPaymentConfirmationScreenLoadContextMap copy$default(OrionPaymentConfirmationScreenLoadContextMap orionPaymentConfirmationScreenLoadContextMap, String str, String str2, int i, String str3, String str4, String str5, OrionPaymentAnalyticsConstants.FlowType flowType, String str6, String str7, MAAnalyticsSearchData mAAnalyticsSearchData, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionPaymentConfirmationScreenLoadContextMap.pricePerUnit;
        }
        if ((i2 & 2) != 0) {
            str2 = orionPaymentConfirmationScreenLoadContextMap.totalPrice;
        }
        if ((i2 & 4) != 0) {
            i = orionPaymentConfirmationScreenLoadContextMap.partySize;
        }
        if ((i2 & 8) != 0) {
            str3 = orionPaymentConfirmationScreenLoadContextMap.confirmationNumber;
        }
        if ((i2 & 16) != 0) {
            str4 = orionPaymentConfirmationScreenLoadContextMap.facilityType;
        }
        if ((i2 & 32) != 0) {
            str5 = orionPaymentConfirmationScreenLoadContextMap.paymentMethod;
        }
        if ((i2 & 64) != 0) {
            flowType = orionPaymentConfirmationScreenLoadContextMap.flowType;
        }
        if ((i2 & 128) != 0) {
            str6 = orionPaymentConfirmationScreenLoadContextMap.oneSourceId;
        }
        if ((i2 & 256) != 0) {
            str7 = orionPaymentConfirmationScreenLoadContextMap.productId;
        }
        if ((i2 & 512) != 0) {
            mAAnalyticsSearchData = orionPaymentConfirmationScreenLoadContextMap.searchData;
        }
        if ((i2 & 1024) != 0) {
            z = orionPaymentConfirmationScreenLoadContextMap.hasCreditCard;
        }
        if ((i2 & 2048) != 0) {
            z2 = orionPaymentConfirmationScreenLoadContextMap.isPrimaryIncluded;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str8 = str7;
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        OrionPaymentAnalyticsConstants.FlowType flowType2 = flowType;
        String str9 = str6;
        String str10 = str4;
        String str11 = str5;
        return orionPaymentConfirmationScreenLoadContextMap.copy(str, str2, i, str3, str10, str11, flowType2, str9, str8, mAAnalyticsSearchData2, z3, z4);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: x00.a
            public final Object invoke(Object obj) {
                return OrionPaymentConfirmationScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String str = this.flowType == OrionPaymentAnalyticsConstants.FlowType.GENIE ? "gplus" : "EA";
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String str2 = this.productId;
        if (str2 == null) {
            str2 = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("&&products", companion.createProductString(str, str2, this.partySize, this.totalPrice, new Function1() { // from class: x00.b
            public final Object invoke(Object obj) {
                return OrionPaymentConfirmationScreenLoadContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString()), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_SERVICE_NAME, GenieOrionV2PaymentConfirmedAnalyticsConstants.VALUE_SERVICE_NAME), TuplesKt.to("page.variant", (this.hasCreditCard ? OrionPaymentAnalyticsConstants.PageVariant.CARD_ON_FILE : OrionPaymentAnalyticsConstants.PageVariant.NO_CARD_ON_FILE).getValue()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_BOOKING_PARTY_SIZE, String.valueOf(this.partySize)), TuplesKt.to("search.windowdays", this.searchData.getSearchWindowDays()), TuplesKt.to("booking.date", this.searchData.getSearchDate()), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_M_PURCHASE, "1"), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_M_PURCHASE_ID, this.confirmationNumber), TuplesKt.to(GenieOrionV2PaymentConfirmedAnalyticsConstants.KEY_PAYMENT_METHOD, this.paymentMethod), TuplesKt.to("flow.name", this.flowType.getFlowName())});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHasCreditCard() {
        return this.hasCreditCard;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsPrimaryIncluded() {
        return this.isPrimaryIncluded;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityType() {
        return this.facilityType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionPaymentAnalyticsConstants.FlowType getFlowType() {
        return this.flowType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final OrionPaymentConfirmationScreenLoadContextMap copy(@NotNull String pricePerUnit, @NotNull String totalPrice, int partySize, @NotNull String confirmationNumber, @Nullable String facilityType, @NotNull String paymentMethod, @NotNull OrionPaymentAnalyticsConstants.FlowType flowType, @NotNull String oneSourceId, @Nullable String productId, @NotNull MAAnalyticsSearchData searchData, boolean hasCreditCard, boolean isPrimaryIncluded) {
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        return new OrionPaymentConfirmationScreenLoadContextMap(pricePerUnit, totalPrice, partySize, confirmationNumber, facilityType, paymentMethod, flowType, oneSourceId, productId, searchData, hasCreditCard, isPrimaryIncluded);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPaymentConfirmationScreenLoadContextMap)) {
            return false;
        }
        OrionPaymentConfirmationScreenLoadContextMap orionPaymentConfirmationScreenLoadContextMap = (OrionPaymentConfirmationScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.pricePerUnit, orionPaymentConfirmationScreenLoadContextMap.pricePerUnit) && Intrinsics.areEqual(this.totalPrice, orionPaymentConfirmationScreenLoadContextMap.totalPrice) && this.partySize == orionPaymentConfirmationScreenLoadContextMap.partySize && Intrinsics.areEqual(this.confirmationNumber, orionPaymentConfirmationScreenLoadContextMap.confirmationNumber) && Intrinsics.areEqual(this.facilityType, orionPaymentConfirmationScreenLoadContextMap.facilityType) && Intrinsics.areEqual(this.paymentMethod, orionPaymentConfirmationScreenLoadContextMap.paymentMethod) && this.flowType == orionPaymentConfirmationScreenLoadContextMap.flowType && Intrinsics.areEqual(this.oneSourceId, orionPaymentConfirmationScreenLoadContextMap.oneSourceId) && Intrinsics.areEqual(this.productId, orionPaymentConfirmationScreenLoadContextMap.productId) && Intrinsics.areEqual(this.searchData, orionPaymentConfirmationScreenLoadContextMap.searchData) && this.hasCreditCard == orionPaymentConfirmationScreenLoadContextMap.hasCreditCard && this.isPrimaryIncluded == orionPaymentConfirmationScreenLoadContextMap.isPrimaryIncluded;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getFacilityType() {
        return this.facilityType;
    }

    @NotNull
    public final OrionPaymentAnalyticsConstants.FlowType getFlowType() {
        return this.flowType;
    }

    public final boolean getHasCreditCard() {
        return this.hasCreditCard;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((this.pricePerUnit.hashCode() * 31) + this.totalPrice.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.confirmationNumber.hashCode()) * 31;
        String str = this.facilityType;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.paymentMethod.hashCode()) * 31) + this.flowType.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31;
        String str2 = this.productId;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.searchData.hashCode()) * 31) + Boolean.hashCode(this.hasCreditCard)) * 31) + Boolean.hashCode(this.isPrimaryIncluded);
    }

    public final boolean isPrimaryIncluded() {
        return this.isPrimaryIncluded;
    }

    @NotNull
    public String toString() {
        return "OrionPaymentConfirmationScreenLoadContextMap(pricePerUnit=" + this.pricePerUnit + ", totalPrice=" + this.totalPrice + ", partySize=" + this.partySize + ", confirmationNumber=" + this.confirmationNumber + ", facilityType=" + this.facilityType + ", paymentMethod=" + this.paymentMethod + ", flowType=" + this.flowType + ", oneSourceId=" + this.oneSourceId + ", productId=" + this.productId + ", searchData=" + this.searchData + ", hasCreditCard=" + this.hasCreditCard + ", isPrimaryIncluded=" + this.isPrimaryIncluded + ")";
    }
}
