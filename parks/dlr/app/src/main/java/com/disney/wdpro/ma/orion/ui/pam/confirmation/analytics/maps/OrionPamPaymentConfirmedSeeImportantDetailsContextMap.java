package com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.maps.OrionPamPaymentConfirmedSeeImportantDetailsContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\"J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u0010HÆ\u0003Jo\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0006HÖ\u0001J\t\u00101\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 ¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/analytics/maps/OrionPamPaymentConfirmedSeeImportantDetailsContextMap;", "", "currentDate", "Ljava/time/LocalDate;", "searchDate", "partySize", "", "pricePerUnit", "", "productId", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "totalPrice", "confirmationNumber", "searchWindowDays", "isModify", "", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;ILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCurrentDate", "()Ljava/time/LocalDate;", "getSearchDate", "getPartySize", "()I", "getPricePerUnit", "()Ljava/lang/String;", "getProductId", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "getTotalPrice", "getConfirmationNumber", "getSearchWindowDays", "()Z", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamPaymentConfirmedSeeImportantDetailsContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final LocalDate currentDate;
    private final boolean isModify;
    private final int partySize;

    @NotNull
    private final String pricePerUnit;

    @Nullable
    private final String productId;

    @NotNull
    private final PlanningOrderProductDomainModel.ProductType productType;

    @NotNull
    private final LocalDate searchDate;

    @NotNull
    private final String searchWindowDays;

    @NotNull
    private final String totalPrice;

    public OrionPamPaymentConfirmedSeeImportantDetailsContextMap(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, int i, @NotNull String str, @Nullable String str2, @NotNull PlanningOrderProductDomainModel.ProductType productType, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z) {
        Intrinsics.checkNotNullParameter(localDate, "currentDate");
        Intrinsics.checkNotNullParameter(localDate2, "searchDate");
        Intrinsics.checkNotNullParameter(str, "pricePerUnit");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(str3, "totalPrice");
        Intrinsics.checkNotNullParameter(str4, "confirmationNumber");
        Intrinsics.checkNotNullParameter(str5, "searchWindowDays");
        this.currentDate = localDate;
        this.searchDate = localDate2;
        this.partySize = i;
        this.pricePerUnit = str;
        this.productId = str2;
        this.productType = productType;
        this.totalPrice = str3;
        this.confirmationNumber = str4;
        this.searchWindowDays = str5;
        this.isModify = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionPamPaymentConfirmedSeeImportantDetailsContextMap orionPamPaymentConfirmedSeeImportantDetailsContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionPamPaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit.length() > 0) {
            if (orionPamPaymentConfirmedSeeImportantDetailsContextMap.isModify) {
                builder.addEvent("event170", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(orionPamPaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit));
            } else {
                builder.addEvent("event276", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(orionPamPaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit));
            }
        }
        if (orionPamPaymentConfirmedSeeImportantDetailsContextMap.isModify) {
            builder.addEvent("event106", "1");
            builder.addEvent("event318", String.valueOf(orionPamPaymentConfirmedSeeImportantDetailsContextMap.partySize));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionPamPaymentConfirmedSeeImportantDetailsContextMap orionPamPaymentConfirmedSeeImportantDetailsContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar17=" + orionPamPaymentConfirmedSeeImportantDetailsContextMap.searchWindowDays);
        builder.addConversionVar("eVar18=" + orionPamPaymentConfirmedSeeImportantDetailsContextMap.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        builder.addConversionVar("eVar15=" + orionPamPaymentConfirmedSeeImportantDetailsContextMap.confirmationNumber);
        builder.addConversionVar("eVar104=" + orionPamPaymentConfirmedSeeImportantDetailsContextMap.partySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionPamPaymentConfirmedSeeImportantDetailsContextMap copy$default(OrionPamPaymentConfirmedSeeImportantDetailsContextMap orionPamPaymentConfirmedSeeImportantDetailsContextMap, LocalDate localDate, LocalDate localDate2, int i, String str, String str2, PlanningOrderProductDomainModel.ProductType productType, String str3, String str4, String str5, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localDate = orionPamPaymentConfirmedSeeImportantDetailsContextMap.currentDate;
        }
        if ((i2 & 2) != 0) {
            localDate2 = orionPamPaymentConfirmedSeeImportantDetailsContextMap.searchDate;
        }
        if ((i2 & 4) != 0) {
            i = orionPamPaymentConfirmedSeeImportantDetailsContextMap.partySize;
        }
        if ((i2 & 8) != 0) {
            str = orionPamPaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit;
        }
        if ((i2 & 16) != 0) {
            str2 = orionPamPaymentConfirmedSeeImportantDetailsContextMap.productId;
        }
        if ((i2 & 32) != 0) {
            productType = orionPamPaymentConfirmedSeeImportantDetailsContextMap.productType;
        }
        if ((i2 & 64) != 0) {
            str3 = orionPamPaymentConfirmedSeeImportantDetailsContextMap.totalPrice;
        }
        if ((i2 & 128) != 0) {
            str4 = orionPamPaymentConfirmedSeeImportantDetailsContextMap.confirmationNumber;
        }
        if ((i2 & 256) != 0) {
            str5 = orionPamPaymentConfirmedSeeImportantDetailsContextMap.searchWindowDays;
        }
        if ((i2 & 512) != 0) {
            z = orionPamPaymentConfirmedSeeImportantDetailsContextMap.isModify;
        }
        String str6 = str5;
        boolean z2 = z;
        String str7 = str3;
        String str8 = str4;
        String str9 = str2;
        PlanningOrderProductDomainModel.ProductType productType2 = productType;
        return orionPamPaymentConfirmedSeeImportantDetailsContextMap.copy(localDate, localDate2, i, str, str9, productType2, str7, str8, str6, z2);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: p10.d
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedSeeImportantDetailsContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String str = this.productId;
        if (str == null) {
            str = "";
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to("search.windowdays", String.valueOf(Period.between(this.currentDate, this.searchDate).getDays())), TuplesKt.to("search.date", this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern())), TuplesKt.to("&&products", companion.createProductString(OrionPamPaymentAnalyticsConstants.INSTANCE.mapToCategory(this.productType), str, this.partySize, this.totalPrice, new Function1() { // from class: p10.e
            public final Object invoke(Object obj) {
                return OrionPamPaymentConfirmedSeeImportantDetailsContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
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

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsModify() {
        return this.isModify;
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
    public final PlanningOrderProductDomainModel.ProductType getProductType() {
        return this.productType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final OrionPamPaymentConfirmedSeeImportantDetailsContextMap copy(@NotNull LocalDate currentDate, @NotNull LocalDate searchDate, int partySize, @NotNull String pricePerUnit, @Nullable String productId, @NotNull PlanningOrderProductDomainModel.ProductType productType, @NotNull String totalPrice, @NotNull String confirmationNumber, @NotNull String searchWindowDays, boolean isModify) {
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        return new OrionPamPaymentConfirmedSeeImportantDetailsContextMap(currentDate, searchDate, partySize, pricePerUnit, productId, productType, totalPrice, confirmationNumber, searchWindowDays, isModify);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamPaymentConfirmedSeeImportantDetailsContextMap)) {
            return false;
        }
        OrionPamPaymentConfirmedSeeImportantDetailsContextMap orionPamPaymentConfirmedSeeImportantDetailsContextMap = (OrionPamPaymentConfirmedSeeImportantDetailsContextMap) other;
        return Intrinsics.areEqual(this.currentDate, orionPamPaymentConfirmedSeeImportantDetailsContextMap.currentDate) && Intrinsics.areEqual(this.searchDate, orionPamPaymentConfirmedSeeImportantDetailsContextMap.searchDate) && this.partySize == orionPamPaymentConfirmedSeeImportantDetailsContextMap.partySize && Intrinsics.areEqual(this.pricePerUnit, orionPamPaymentConfirmedSeeImportantDetailsContextMap.pricePerUnit) && Intrinsics.areEqual(this.productId, orionPamPaymentConfirmedSeeImportantDetailsContextMap.productId) && this.productType == orionPamPaymentConfirmedSeeImportantDetailsContextMap.productType && Intrinsics.areEqual(this.totalPrice, orionPamPaymentConfirmedSeeImportantDetailsContextMap.totalPrice) && Intrinsics.areEqual(this.confirmationNumber, orionPamPaymentConfirmedSeeImportantDetailsContextMap.confirmationNumber) && Intrinsics.areEqual(this.searchWindowDays, orionPamPaymentConfirmedSeeImportantDetailsContextMap.searchWindowDays) && this.isModify == orionPamPaymentConfirmedSeeImportantDetailsContextMap.isModify;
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
    public final PlanningOrderProductDomainModel.ProductType getProductType() {
        return this.productType;
    }

    @NotNull
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((this.currentDate.hashCode() * 31) + this.searchDate.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.pricePerUnit.hashCode()) * 31;
        String str = this.productId;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.productType.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31) + this.searchWindowDays.hashCode()) * 31) + Boolean.hashCode(this.isModify);
    }

    public final boolean isModify() {
        return this.isModify;
    }

    @NotNull
    public String toString() {
        return "OrionPamPaymentConfirmedSeeImportantDetailsContextMap(currentDate=" + this.currentDate + ", searchDate=" + this.searchDate + ", partySize=" + this.partySize + ", pricePerUnit=" + this.pricePerUnit + ", productId=" + this.productId + ", productType=" + this.productType + ", totalPrice=" + this.totalPrice + ", confirmationNumber=" + this.confirmationNumber + ", searchWindowDays=" + this.searchWindowDays + ", isModify=" + this.isModify + ")";
    }
}
