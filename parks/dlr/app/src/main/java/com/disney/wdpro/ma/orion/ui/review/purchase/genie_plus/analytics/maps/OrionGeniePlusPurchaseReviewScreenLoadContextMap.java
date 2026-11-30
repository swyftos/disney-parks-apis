package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps;

import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps.OrionGeniePlusPurchaseReviewScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0001-BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jc\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000bHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/maps/OrionGeniePlusPurchaseReviewScreenLoadContextMap;", "", "onBoardingStatus", "", "currentDate", "Ljava/time/LocalDate;", "searchDate", "pricePerUnit", "isPrimary", "", "partySize", "", "eligiblePartySize", "ineligiblePartySize", "ineligibleReason", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/String;ZIIILjava/lang/String;)V", "getOnBoardingStatus", "()Ljava/lang/String;", "getCurrentDate", "()Ljava/time/LocalDate;", "getSearchDate", "getPricePerUnit", "()Z", "getPartySize", "()I", "getEligiblePartySize", "getIneligiblePartySize", "getIneligibleReason", "build", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/maps/OrionGeniePlusPurchaseReviewScreenLoadContextMap$AnalyticsContext;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "AnalyticsContext", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusPurchaseReviewScreenLoadContextMap {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate currentDate;
    private final int eligiblePartySize;
    private final int ineligiblePartySize;

    @NotNull
    private final String ineligibleReason;
    private final boolean isPrimary;

    @NotNull
    private final String onBoardingStatus;
    private final int partySize;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final LocalDate searchDate;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/maps/OrionGeniePlusPurchaseReviewScreenLoadContextMap$AnalyticsContext;", "", "analyticsPassThrough", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "contextMap", "", "", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;Ljava/util/Map;)V", "getAnalyticsPassThrough", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "getContextMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnalyticsContext {
        public static final int $stable = 8;

        @NotNull
        private final OrionOneClickAnalyticsPassThrough analyticsPassThrough;

        @NotNull
        private final Map<String, String> contextMap;

        public AnalyticsContext(@NotNull OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, @NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(orionOneClickAnalyticsPassThrough, "analyticsPassThrough");
            Intrinsics.checkNotNullParameter(map, "contextMap");
            this.analyticsPassThrough = orionOneClickAnalyticsPassThrough;
            this.contextMap = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AnalyticsContext copy$default(AnalyticsContext analyticsContext, OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                orionOneClickAnalyticsPassThrough = analyticsContext.analyticsPassThrough;
            }
            if ((i & 2) != 0) {
                map = analyticsContext.contextMap;
            }
            return analyticsContext.copy(orionOneClickAnalyticsPassThrough, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionOneClickAnalyticsPassThrough getAnalyticsPassThrough() {
            return this.analyticsPassThrough;
        }

        @NotNull
        public final Map<String, String> component2() {
            return this.contextMap;
        }

        @NotNull
        public final AnalyticsContext copy(@NotNull OrionOneClickAnalyticsPassThrough analyticsPassThrough, @NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
            return new AnalyticsContext(analyticsPassThrough, contextMap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnalyticsContext)) {
                return false;
            }
            AnalyticsContext analyticsContext = (AnalyticsContext) other;
            return Intrinsics.areEqual(this.analyticsPassThrough, analyticsContext.analyticsPassThrough) && Intrinsics.areEqual(this.contextMap, analyticsContext.contextMap);
        }

        @NotNull
        public final OrionOneClickAnalyticsPassThrough getAnalyticsPassThrough() {
            return this.analyticsPassThrough;
        }

        @NotNull
        public final Map<String, String> getContextMap() {
            return this.contextMap;
        }

        public int hashCode() {
            return (this.analyticsPassThrough.hashCode() * 31) + this.contextMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsContext(analyticsPassThrough=" + this.analyticsPassThrough + ", contextMap=" + this.contextMap + ")";
        }
    }

    public OrionGeniePlusPurchaseReviewScreenLoadContextMap(@NotNull String str, @NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull String str2, boolean z, int i, int i2, int i3, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(localDate, "currentDate");
        Intrinsics.checkNotNullParameter(localDate2, "searchDate");
        Intrinsics.checkNotNullParameter(str2, "pricePerUnit");
        Intrinsics.checkNotNullParameter(str3, "ineligibleReason");
        this.onBoardingStatus = str;
        this.currentDate = localDate;
        this.searchDate = localDate2;
        this.pricePerUnit = str2;
        this.isPrimary = z;
        this.partySize = i;
        this.eligiblePartySize = i2;
        this.ineligiblePartySize = i3;
        this.ineligibleReason = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionGeniePlusPurchaseReviewScreenLoadContextMap orionGeniePlusPurchaseReviewScreenLoadContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionGeniePlusPurchaseReviewScreenLoadContextMap.isPrimary) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        if (orionGeniePlusPurchaseReviewScreenLoadContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", StringsKt.removePrefix(orionGeniePlusPurchaseReviewScreenLoadContextMap.pricePerUnit, "$"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionGeniePlusPurchaseReviewScreenLoadContextMap orionGeniePlusPurchaseReviewScreenLoadContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar104=" + orionGeniePlusPurchaseReviewScreenLoadContextMap.partySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionGeniePlusPurchaseReviewScreenLoadContextMap copy$default(OrionGeniePlusPurchaseReviewScreenLoadContextMap orionGeniePlusPurchaseReviewScreenLoadContextMap, String str, LocalDate localDate, LocalDate localDate2, String str2, boolean z, int i, int i2, int i3, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = orionGeniePlusPurchaseReviewScreenLoadContextMap.onBoardingStatus;
        }
        if ((i4 & 2) != 0) {
            localDate = orionGeniePlusPurchaseReviewScreenLoadContextMap.currentDate;
        }
        if ((i4 & 4) != 0) {
            localDate2 = orionGeniePlusPurchaseReviewScreenLoadContextMap.searchDate;
        }
        if ((i4 & 8) != 0) {
            str2 = orionGeniePlusPurchaseReviewScreenLoadContextMap.pricePerUnit;
        }
        if ((i4 & 16) != 0) {
            z = orionGeniePlusPurchaseReviewScreenLoadContextMap.isPrimary;
        }
        if ((i4 & 32) != 0) {
            i = orionGeniePlusPurchaseReviewScreenLoadContextMap.partySize;
        }
        if ((i4 & 64) != 0) {
            i2 = orionGeniePlusPurchaseReviewScreenLoadContextMap.eligiblePartySize;
        }
        if ((i4 & 128) != 0) {
            i3 = orionGeniePlusPurchaseReviewScreenLoadContextMap.ineligiblePartySize;
        }
        if ((i4 & 256) != 0) {
            str3 = orionGeniePlusPurchaseReviewScreenLoadContextMap.ineligibleReason;
        }
        int i5 = i3;
        String str4 = str3;
        int i6 = i;
        int i7 = i2;
        boolean z2 = z;
        LocalDate localDate3 = localDate2;
        return orionGeniePlusPurchaseReviewScreenLoadContextMap.copy(str, localDate, localDate3, str2, z2, i6, i7, i5, str4);
    }

    @NotNull
    public final AnalyticsContext build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: b20.e
            public final Object invoke(Object obj) {
                return OrionGeniePlusPurchaseReviewScreenLoadContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String string = MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, this.partySize, (String) null, new Function1() { // from class: b20.f
            public final Object invoke(Object obj) {
                return OrionGeniePlusPurchaseReviewScreenLoadContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
        String str = "Eligible:" + this.eligiblePartySize + ",Ineligible:" + this.ineligiblePartySize;
        if (this.ineligibleReason.length() > 0) {
            str = str + "," + this.ineligibleReason;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, "Genie Plus"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, str), TuplesKt.to("store", "Experience"), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to("search.windowdays", String.valueOf(Period.between(this.currentDate, this.searchDate).getDays())), TuplesKt.to("search.date", this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern())), TuplesKt.to("gplusaddprice", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(this.pricePerUnit)), TuplesKt.to("&&products", string), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return new AnalyticsContext(new OrionOneClickAnalyticsPassThrough(this.isPrimary, OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, "gplus", this.partySize, OrionCommonAnalyticsKt.toAnalyticsPriceFormat(this.pricePerUnit), (String) null, (LocalTime) null, new OrionPaymentFacilityInfo(OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, "", (OrionPaymentFacilityInfo.PreferenceStatus) null, 4, (DefaultConstructorMarker) null), (LocalDate) null, 352, (DefaultConstructorMarker) null), mapMutableMapOf);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getEligiblePartySize() {
        return this.eligiblePartySize;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIneligiblePartySize() {
        return this.ineligiblePartySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIneligibleReason() {
        return this.ineligibleReason;
    }

    @NotNull
    public final OrionGeniePlusPurchaseReviewScreenLoadContextMap copy(@NotNull String onBoardingStatus, @NotNull LocalDate currentDate, @NotNull LocalDate searchDate, @NotNull String pricePerUnit, boolean isPrimary, int partySize, int eligiblePartySize, int ineligiblePartySize, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        return new OrionGeniePlusPurchaseReviewScreenLoadContextMap(onBoardingStatus, currentDate, searchDate, pricePerUnit, isPrimary, partySize, eligiblePartySize, ineligiblePartySize, ineligibleReason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusPurchaseReviewScreenLoadContextMap)) {
            return false;
        }
        OrionGeniePlusPurchaseReviewScreenLoadContextMap orionGeniePlusPurchaseReviewScreenLoadContextMap = (OrionGeniePlusPurchaseReviewScreenLoadContextMap) other;
        return Intrinsics.areEqual(this.onBoardingStatus, orionGeniePlusPurchaseReviewScreenLoadContextMap.onBoardingStatus) && Intrinsics.areEqual(this.currentDate, orionGeniePlusPurchaseReviewScreenLoadContextMap.currentDate) && Intrinsics.areEqual(this.searchDate, orionGeniePlusPurchaseReviewScreenLoadContextMap.searchDate) && Intrinsics.areEqual(this.pricePerUnit, orionGeniePlusPurchaseReviewScreenLoadContextMap.pricePerUnit) && this.isPrimary == orionGeniePlusPurchaseReviewScreenLoadContextMap.isPrimary && this.partySize == orionGeniePlusPurchaseReviewScreenLoadContextMap.partySize && this.eligiblePartySize == orionGeniePlusPurchaseReviewScreenLoadContextMap.eligiblePartySize && this.ineligiblePartySize == orionGeniePlusPurchaseReviewScreenLoadContextMap.ineligiblePartySize && Intrinsics.areEqual(this.ineligibleReason, orionGeniePlusPurchaseReviewScreenLoadContextMap.ineligibleReason);
    }

    @NotNull
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    public final int getEligiblePartySize() {
        return this.eligiblePartySize;
    }

    public final int getIneligiblePartySize() {
        return this.ineligiblePartySize;
    }

    @NotNull
    public final String getIneligibleReason() {
        return this.ineligibleReason;
    }

    @NotNull
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    public int hashCode() {
        return (((((((((((((((this.onBoardingStatus.hashCode() * 31) + this.currentDate.hashCode()) * 31) + this.searchDate.hashCode()) * 31) + this.pricePerUnit.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + Integer.hashCode(this.partySize)) * 31) + Integer.hashCode(this.eligiblePartySize)) * 31) + Integer.hashCode(this.ineligiblePartySize)) * 31) + this.ineligibleReason.hashCode();
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusPurchaseReviewScreenLoadContextMap(onBoardingStatus=" + this.onBoardingStatus + ", currentDate=" + this.currentDate + ", searchDate=" + this.searchDate + ", pricePerUnit=" + this.pricePerUnit + ", isPrimary=" + this.isPrimary + ", partySize=" + this.partySize + ", eligiblePartySize=" + this.eligiblePartySize + ", ineligiblePartySize=" + this.ineligiblePartySize + ", ineligibleReason=" + this.ineligibleReason + ")";
    }
}
