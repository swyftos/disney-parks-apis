package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.analytics.maps.OrionGeniePlusPurchaseReviewContinueContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0010J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/maps/OrionGeniePlusPurchaseReviewContinueContextMap;", "", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "searchDate", "", "pricePerUnit", "<init>", "(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V", "getGuests", "()Ljava/util/Set;", "getSearchDate", "()Ljava/lang/String;", "getPricePerUnit", "build", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusPurchaseReviewContinueContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusPurchaseReviewContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/maps/OrionGeniePlusPurchaseReviewContinueContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1761#2,3:60\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusPurchaseReviewContinueContextMap.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/analytics/maps/OrionGeniePlusPurchaseReviewContinueContextMap\n*L\n27#1:60,3\n*E\n"})
public final /* data */ class OrionGeniePlusPurchaseReviewContinueContextMap {
    public static final int $stable = 8;

    @NotNull
    private final Set<OrionGuestModel> guests;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final String searchDate;

    public OrionGeniePlusPurchaseReviewContinueContextMap(@NotNull Set<OrionGuestModel> set, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(set, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(str, "searchDate");
        Intrinsics.checkNotNullParameter(str2, "pricePerUnit");
        this.guests = set;
        this.searchDate = str;
        this.pricePerUnit = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionGeniePlusPurchaseReviewContinueContextMap orionGeniePlusPurchaseReviewContinueContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set<OrionGuestModel> set = orionGeniePlusPurchaseReviewContinueContextMap.guests;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
                    break;
                }
            }
        }
        if (orionGeniePlusPurchaseReviewContinueContextMap.pricePerUnit.length() > 0) {
            builder.addEvent("event276", StringsKt.removePrefix(orionGeniePlusPurchaseReviewContinueContextMap.pricePerUnit, "$"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionGeniePlusPurchaseReviewContinueContextMap orionGeniePlusPurchaseReviewContinueContextMap, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar("eVar104=" + orionGeniePlusPurchaseReviewContinueContextMap.guests.size());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusPurchaseReviewContinueContextMap copy$default(OrionGeniePlusPurchaseReviewContinueContextMap orionGeniePlusPurchaseReviewContinueContextMap, Set set, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            set = orionGeniePlusPurchaseReviewContinueContextMap.guests;
        }
        if ((i & 2) != 0) {
            str = orionGeniePlusPurchaseReviewContinueContextMap.searchDate;
        }
        if ((i & 4) != 0) {
            str2 = orionGeniePlusPurchaseReviewContinueContextMap.pricePerUnit;
        }
        return orionGeniePlusPurchaseReviewContinueContextMap.copy(set, str, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: b20.c
            public final Object invoke(Object obj) {
                return OrionGeniePlusPurchaseReviewContinueContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, String.valueOf(this.guests.size())), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, this.guests.size(), (String) null, new Function1() { // from class: b20.d
            public final Object invoke(Object obj) {
                return OrionGeniePlusPurchaseReviewContinueContextMap.build$lambda$1(mAAnalyticsEventStringCreate, this, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (mAAnalyticsEventStringCreate.toString().length() > 0) {
            mapMutableMapOf.put("&&events", mAAnalyticsEventStringCreate.toString());
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final Set<OrionGuestModel> component1() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final OrionGeniePlusPurchaseReviewContinueContextMap copy(@NotNull Set<OrionGuestModel> guests, @NotNull String searchDate, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        return new OrionGeniePlusPurchaseReviewContinueContextMap(guests, searchDate, pricePerUnit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusPurchaseReviewContinueContextMap)) {
            return false;
        }
        OrionGeniePlusPurchaseReviewContinueContextMap orionGeniePlusPurchaseReviewContinueContextMap = (OrionGeniePlusPurchaseReviewContinueContextMap) other;
        return Intrinsics.areEqual(this.guests, orionGeniePlusPurchaseReviewContinueContextMap.guests) && Intrinsics.areEqual(this.searchDate, orionGeniePlusPurchaseReviewContinueContextMap.searchDate) && Intrinsics.areEqual(this.pricePerUnit, orionGeniePlusPurchaseReviewContinueContextMap.pricePerUnit);
    }

    @NotNull
    public final Set<OrionGuestModel> getGuests() {
        return this.guests;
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
        return (((this.guests.hashCode() * 31) + this.searchDate.hashCode()) * 31) + this.pricePerUnit.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusPurchaseReviewContinueContextMap(guests=" + this.guests + ", searchDate=" + this.searchDate + ", pricePerUnit=" + this.pricePerUnit + ")";
    }
}
