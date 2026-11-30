package com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroLandingContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroLandingContextMap;", "", "numberOfUnits", "", "onBoardingStatus", "", "pricePerUnit", "searchDate", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNumberOfUnits", "()I", "getOnBoardingStatus", "()Ljava/lang/String;", "getPricePerUnit", "getSearchDate", "build", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieIntroLandingContextMap {
    public static final int $stable = 0;
    private final int numberOfUnits;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final String searchDate;

    public OrionGenieIntroLandingContextMap(int i, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str2, "pricePerUnit");
        Intrinsics.checkNotNullParameter(str3, "searchDate");
        this.numberOfUnits = i;
        this.onBoardingStatus = str;
        this.pricePerUnit = str2;
        this.searchDate = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionGenieIntroLandingContextMap orionGenieIntroLandingContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event276", orionGenieIntroLandingContextMap.pricePerUnit);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionGenieIntroLandingContextMap copy$default(OrionGenieIntroLandingContextMap orionGenieIntroLandingContextMap, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = orionGenieIntroLandingContextMap.numberOfUnits;
        }
        if ((i2 & 2) != 0) {
            str = orionGenieIntroLandingContextMap.onBoardingStatus;
        }
        if ((i2 & 4) != 0) {
            str2 = orionGenieIntroLandingContextMap.pricePerUnit;
        }
        if ((i2 & 8) != 0) {
            str3 = orionGenieIntroLandingContextMap.searchDate;
        }
        return orionGenieIntroLandingContextMap.copy(i, str, str2, str3);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: m10.c
            public final Object invoke(Object obj) {
                return OrionGenieIntroLandingContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, this.numberOfUnits, (String) null, new Function1() { // from class: m10.d
            public final Object invoke(Object obj) {
                return OrionGenieIntroLandingContextMap.build$lambda$1(mAAnalyticsEventStringCreate, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final OrionGenieIntroLandingContextMap copy(int numberOfUnits, @NotNull String onBoardingStatus, @NotNull String pricePerUnit, @NotNull String searchDate) {
        Intrinsics.checkNotNullParameter(onBoardingStatus, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        return new OrionGenieIntroLandingContextMap(numberOfUnits, onBoardingStatus, pricePerUnit, searchDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieIntroLandingContextMap)) {
            return false;
        }
        OrionGenieIntroLandingContextMap orionGenieIntroLandingContextMap = (OrionGenieIntroLandingContextMap) other;
        return this.numberOfUnits == orionGenieIntroLandingContextMap.numberOfUnits && Intrinsics.areEqual(this.onBoardingStatus, orionGenieIntroLandingContextMap.onBoardingStatus) && Intrinsics.areEqual(this.pricePerUnit, orionGenieIntroLandingContextMap.pricePerUnit) && Intrinsics.areEqual(this.searchDate, orionGenieIntroLandingContextMap.searchDate);
    }

    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    @NotNull
    public final String getOnBoardingStatus() {
        return this.onBoardingStatus;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.numberOfUnits) * 31) + this.onBoardingStatus.hashCode()) * 31) + this.pricePerUnit.hashCode()) * 31) + this.searchDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroLandingContextMap(numberOfUnits=" + this.numberOfUnits + ", onBoardingStatus=" + this.onBoardingStatus + ", pricePerUnit=" + this.pricePerUnit + ", searchDate=" + this.searchDate + ")";
    }
}
