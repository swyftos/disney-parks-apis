package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps.OrionGeniePlusPurchaseReviewChangePartyContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/maps/OrionGeniePlusPurchaseReviewChangePartyContextMap;", "", "currentDate", "Ljava/time/LocalDate;", "searchDate", "isPrimary", "", "partySize", "", "pricePerUnit", "", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;ZILjava/lang/String;)V", "getCurrentDate", "()Ljava/time/LocalDate;", "getSearchDate", "()Z", "getPartySize", "()I", "getPricePerUnit", "()Ljava/lang/String;", "build", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusPurchaseReviewChangePartyContextMap {
    public static final int $stable = 8;

    @NotNull
    private final LocalDate currentDate;
    private final boolean isPrimary;
    private final int partySize;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final LocalDate searchDate;

    public OrionGeniePlusPurchaseReviewChangePartyContextMap(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, boolean z, int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(localDate, "currentDate");
        Intrinsics.checkNotNullParameter(localDate2, "searchDate");
        Intrinsics.checkNotNullParameter(str, "pricePerUnit");
        this.currentDate = localDate;
        this.searchDate = localDate2;
        this.isPrimary = z;
        this.partySize = i;
        this.pricePerUnit = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionGeniePlusPurchaseReviewChangePartyContextMap orionGeniePlusPurchaseReviewChangePartyContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionGeniePlusPurchaseReviewChangePartyContextMap.isPrimary) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        if (orionGeniePlusPurchaseReviewChangePartyContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", StringsKt.removePrefix(orionGeniePlusPurchaseReviewChangePartyContextMap.pricePerUnit, "$"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionGeniePlusPurchaseReviewChangePartyContextMap orionGeniePlusPurchaseReviewChangePartyContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar104=" + orionGeniePlusPurchaseReviewChangePartyContextMap.partySize);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionGeniePlusPurchaseReviewChangePartyContextMap copy$default(OrionGeniePlusPurchaseReviewChangePartyContextMap orionGeniePlusPurchaseReviewChangePartyContextMap, LocalDate localDate, LocalDate localDate2, boolean z, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localDate = orionGeniePlusPurchaseReviewChangePartyContextMap.currentDate;
        }
        if ((i2 & 2) != 0) {
            localDate2 = orionGeniePlusPurchaseReviewChangePartyContextMap.searchDate;
        }
        if ((i2 & 4) != 0) {
            z = orionGeniePlusPurchaseReviewChangePartyContextMap.isPrimary;
        }
        if ((i2 & 8) != 0) {
            i = orionGeniePlusPurchaseReviewChangePartyContextMap.partySize;
        }
        if ((i2 & 16) != 0) {
            str = orionGeniePlusPurchaseReviewChangePartyContextMap.pricePerUnit;
        }
        String str2 = str;
        boolean z2 = z;
        return orionGeniePlusPurchaseReviewChangePartyContextMap.copy(localDate, localDate2, z2, i, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: b20.a
            public final Object invoke(Object obj) {
                return OrionGeniePlusPurchaseReviewChangePartyContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("search.partysize", String.valueOf(this.partySize)), TuplesKt.to("search.windowdays", String.valueOf(Period.between(this.currentDate, this.searchDate).getDays())), TuplesKt.to("search.date", this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern())), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, this.partySize, (String) null, new Function1() { // from class: b20.b
            public final Object invoke(Object obj) {
                return OrionGeniePlusPurchaseReviewChangePartyContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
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
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPartySize() {
        return this.partySize;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final OrionGeniePlusPurchaseReviewChangePartyContextMap copy(@NotNull LocalDate currentDate, @NotNull LocalDate searchDate, boolean isPrimary, int partySize, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        return new OrionGeniePlusPurchaseReviewChangePartyContextMap(currentDate, searchDate, isPrimary, partySize, pricePerUnit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusPurchaseReviewChangePartyContextMap)) {
            return false;
        }
        OrionGeniePlusPurchaseReviewChangePartyContextMap orionGeniePlusPurchaseReviewChangePartyContextMap = (OrionGeniePlusPurchaseReviewChangePartyContextMap) other;
        return Intrinsics.areEqual(this.currentDate, orionGeniePlusPurchaseReviewChangePartyContextMap.currentDate) && Intrinsics.areEqual(this.searchDate, orionGeniePlusPurchaseReviewChangePartyContextMap.searchDate) && this.isPrimary == orionGeniePlusPurchaseReviewChangePartyContextMap.isPrimary && this.partySize == orionGeniePlusPurchaseReviewChangePartyContextMap.partySize && Intrinsics.areEqual(this.pricePerUnit, orionGeniePlusPurchaseReviewChangePartyContextMap.pricePerUnit);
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

    @NotNull
    public final LocalDate getSearchDate() {
        return this.searchDate;
    }

    public int hashCode() {
        return (((((((this.currentDate.hashCode() * 31) + this.searchDate.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + Integer.hashCode(this.partySize)) * 31) + this.pricePerUnit.hashCode();
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusPurchaseReviewChangePartyContextMap(currentDate=" + this.currentDate + ", searchDate=" + this.searchDate + ", isPrimary=" + this.isPrimary + ", partySize=" + this.partySize + ", pricePerUnit=" + this.pricePerUnit + ")";
    }
}
