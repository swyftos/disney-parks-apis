package com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroBookLightningLaneContextMap;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGenieIntroBookLightningLaneContextMap;", "", "numberOfUnits", "", "pricePerUnit", "", "oneSourceId", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getNumberOfUnits", "()I", "getPricePerUnit", "()Ljava/lang/String;", "getOneSourceId", "build", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieIntroBookLightningLaneContextMap {
    public static final int $stable = 0;
    private final int numberOfUnits;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String pricePerUnit;

    public OrionGenieIntroBookLightningLaneContextMap(int i, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "pricePerUnit");
        Intrinsics.checkNotNullParameter(str2, "oneSourceId");
        this.numberOfUnits = i;
        this.pricePerUnit = str;
        this.oneSourceId = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$0(OrionGenieIntroBookLightningLaneContextMap orionGenieIntroBookLightningLaneContextMap, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event276", orionGenieIntroBookLightningLaneContextMap.pricePerUnit);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ OrionGenieIntroBookLightningLaneContextMap copy$default(OrionGenieIntroBookLightningLaneContextMap orionGenieIntroBookLightningLaneContextMap, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = orionGenieIntroBookLightningLaneContextMap.numberOfUnits;
        }
        if ((i2 & 2) != 0) {
            str = orionGenieIntroBookLightningLaneContextMap.pricePerUnit;
        }
        if ((i2 & 4) != 0) {
            str2 = orionGenieIntroBookLightningLaneContextMap.oneSourceId;
        }
        return orionGenieIntroBookLightningLaneContextMap.copy(i, str, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: m10.a
            public final Object invoke(Object obj) {
                return OrionGenieIntroBookLightningLaneContextMap.build$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, OrionCommonAnalyticsConstants.VALUE_GENIE_PLUS), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE, this.numberOfUnits, (String) null, new Function1() { // from class: m10.b
            public final Object invoke(Object obj) {
                return OrionGenieIntroBookLightningLaneContextMap.build$lambda$1(mAAnalyticsEventStringCreate, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to("gplusaddprice", "0.00"), TuplesKt.to("flow.name", "Genie_Plus_Purchase"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId)});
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
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final OrionGenieIntroBookLightningLaneContextMap copy(int numberOfUnits, @NotNull String pricePerUnit, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        return new OrionGenieIntroBookLightningLaneContextMap(numberOfUnits, pricePerUnit, oneSourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieIntroBookLightningLaneContextMap)) {
            return false;
        }
        OrionGenieIntroBookLightningLaneContextMap orionGenieIntroBookLightningLaneContextMap = (OrionGenieIntroBookLightningLaneContextMap) other;
        return this.numberOfUnits == orionGenieIntroBookLightningLaneContextMap.numberOfUnits && Intrinsics.areEqual(this.pricePerUnit, orionGenieIntroBookLightningLaneContextMap.pricePerUnit) && Intrinsics.areEqual(this.oneSourceId, orionGenieIntroBookLightningLaneContextMap.oneSourceId);
    }

    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.numberOfUnits) * 31) + this.pricePerUnit.hashCode()) * 31) + this.oneSourceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroBookLightningLaneContextMap(numberOfUnits=" + this.numberOfUnits + ", pricePerUnit=" + this.pricePerUnit + ", oneSourceId=" + this.oneSourceId + ")";
    }
}
