package com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroPurchaseContextMap;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroPurchaseContextMap;", "", "numberOfUnits", "", "pricePerUnit", "", "<init>", "(ILjava/lang/String;)V", "getNumberOfUnits", "()I", "getPricePerUnit", "()Ljava/lang/String;", "build", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieIntroPurchaseContextMap {
    public static final int $stable = 0;
    private final int numberOfUnits;

    @NotNull
    private final String pricePerUnit;

    public OrionGenieIntroPurchaseContextMap(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "pricePerUnit");
        this.numberOfUnits = i;
        this.pricePerUnit = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionGenieIntroPurchaseContextMap orionGenieIntroPurchaseContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event276", orionGenieIntroPurchaseContextMap.pricePerUnit);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionGenieIntroPurchaseContextMap copy$default(OrionGenieIntroPurchaseContextMap orionGenieIntroPurchaseContextMap, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = orionGenieIntroPurchaseContextMap.numberOfUnits;
        }
        if ((i2 & 2) != 0) {
            str = orionGenieIntroPurchaseContextMap.pricePerUnit;
        }
        return orionGenieIntroPurchaseContextMap.copy(i, str);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: m10.e
            public final Object invoke(Object obj) {
                return OrionGenieIntroPurchaseContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, OrionCommonAnalyticsConstants.VALUE_GENIE_PLUS), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, this.numberOfUnits, (String) null, new Function1() { // from class: m10.f
            public final Object invoke(Object obj) {
                return OrionGenieIntroPurchaseContextMap.build$lambda$1(mAAnalyticsEventStringCreate, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final OrionGenieIntroPurchaseContextMap copy(int numberOfUnits, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        return new OrionGenieIntroPurchaseContextMap(numberOfUnits, pricePerUnit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieIntroPurchaseContextMap)) {
            return false;
        }
        OrionGenieIntroPurchaseContextMap orionGenieIntroPurchaseContextMap = (OrionGenieIntroPurchaseContextMap) other;
        return this.numberOfUnits == orionGenieIntroPurchaseContextMap.numberOfUnits && Intrinsics.areEqual(this.pricePerUnit, orionGenieIntroPurchaseContextMap.pricePerUnit);
    }

    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    public int hashCode() {
        return (Integer.hashCode(this.numberOfUnits) * 31) + this.pricePerUnit.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroPurchaseContextMap(numberOfUnits=" + this.numberOfUnits + ", pricePerUnit=" + this.pricePerUnit + ")";
    }
}
