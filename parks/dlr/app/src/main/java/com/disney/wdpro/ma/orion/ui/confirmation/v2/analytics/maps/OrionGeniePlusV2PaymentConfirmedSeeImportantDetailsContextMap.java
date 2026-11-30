package com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.maps;

import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.maps.OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.Period;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001dJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J[\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0006HÖ\u0001J\t\u0010+\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/analytics/maps/OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap;", "", "currentDate", "Ljava/time/LocalDate;", "searchDate", "partySize", "", "pricePerUnit", "", "productId", "totalPrice", "searchData", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "confirmationNumber", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;)V", "getCurrentDate", "()Ljava/time/LocalDate;", "getSearchDate", "getPartySize", "()I", "getPricePerUnit", "()Ljava/lang/String;", "getProductId", "getTotalPrice", "getSearchData", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "getConfirmationNumber", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final LocalDate currentDate;
    private final int partySize;

    @NotNull
    private final String pricePerUnit;

    @Nullable
    private final String productId;

    @NotNull
    private final MAAnalyticsSearchData searchData;

    @NotNull
    private final LocalDate searchDate;

    @NotNull
    private final String totalPrice;

    public OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, int i, @NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull MAAnalyticsSearchData mAAnalyticsSearchData, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(localDate, "currentDate");
        Intrinsics.checkNotNullParameter(localDate2, "searchDate");
        Intrinsics.checkNotNullParameter(str, "pricePerUnit");
        Intrinsics.checkNotNullParameter(str3, "totalPrice");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchData, "searchData");
        Intrinsics.checkNotNullParameter(str4, "confirmationNumber");
        this.currentDate = localDate;
        this.searchDate = localDate2;
        this.partySize = i;
        this.pricePerUnit = str;
        this.productId = str2;
        this.totalPrice = str3;
        this.searchData = mAAnalyticsSearchData;
        this.confirmationNumber = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", StringsKt.removePrefix(orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit, "$"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar17=" + orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.searchData.getSearchWindowDays());
        builder.addConversionVar("eVar18=" + orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.searchData.getSearchDate());
        builder.addConversionVar("eVar15=" + orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.confirmationNumber);
        builder.addConversionVar("eVar104=" + orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.partySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap copy$default(OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap, LocalDate localDate, LocalDate localDate2, int i, String str, String str2, String str3, MAAnalyticsSearchData mAAnalyticsSearchData, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localDate = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.currentDate;
        }
        if ((i2 & 2) != 0) {
            localDate2 = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.searchDate;
        }
        if ((i2 & 4) != 0) {
            i = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.partySize;
        }
        if ((i2 & 8) != 0) {
            str = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit;
        }
        if ((i2 & 16) != 0) {
            str2 = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.productId;
        }
        if ((i2 & 32) != 0) {
            str3 = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.totalPrice;
        }
        if ((i2 & 64) != 0) {
            mAAnalyticsSearchData = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.searchData;
        }
        if ((i2 & 128) != 0) {
            str4 = orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.confirmationNumber;
        }
        MAAnalyticsSearchData mAAnalyticsSearchData2 = mAAnalyticsSearchData;
        String str5 = str4;
        String str6 = str2;
        String str7 = str3;
        return orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.copy(localDate, localDate2, i, str, str6, str7, mAAnalyticsSearchData2, str5);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: y00.d
            public final Object invoke(Object obj) {
                return OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String str = this.productId;
        if (str == null) {
            str = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to("search.windowdays", String.valueOf(Period.between(this.currentDate, this.searchDate).getDays())), TuplesKt.to("search.date", this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern())), TuplesKt.to("&&products", companion.createProductString("gplus", str, this.partySize, this.totalPrice, new Function1() { // from class: y00.e
            public final Object invoke(Object obj) {
                return OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MAAnalyticsSearchData getSearchData() {
        return this.searchData;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap copy(@NotNull LocalDate currentDate, @NotNull LocalDate searchDate, int partySize, @NotNull String pricePerUnit, @Nullable String productId, @NotNull String totalPrice, @NotNull MAAnalyticsSearchData searchData, @NotNull String confirmationNumber) {
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        return new OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap(currentDate, searchDate, partySize, pricePerUnit, productId, totalPrice, searchData, confirmationNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap)) {
            return false;
        }
        OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap = (OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap) other;
        return Intrinsics.areEqual(this.currentDate, orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.currentDate) && Intrinsics.areEqual(this.searchDate, orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.searchDate) && this.partySize == orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.partySize && Intrinsics.areEqual(this.pricePerUnit, orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit) && Intrinsics.areEqual(this.productId, orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.productId) && Intrinsics.areEqual(this.totalPrice, orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.totalPrice) && Intrinsics.areEqual(this.searchData, orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.searchData) && Intrinsics.areEqual(this.confirmationNumber, orionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap.confirmationNumber);
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    public final int getPartySize() {
        return this.partySize;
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
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((this.currentDate.hashCode() * 31) + this.searchDate.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.pricePerUnit.hashCode()) * 31;
        String str = this.productId;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.totalPrice.hashCode()) * 31) + this.searchData.hashCode()) * 31) + this.confirmationNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusV2PaymentConfirmedSeeImportantDetailsContextMap(currentDate=" + this.currentDate + ", searchDate=" + this.searchDate + ", partySize=" + this.partySize + ", pricePerUnit=" + this.pricePerUnit + ", productId=" + this.productId + ", totalPrice=" + this.totalPrice + ", searchData=" + this.searchData + ", confirmationNumber=" + this.confirmationNumber + ")";
    }
}
