package com.disney.wdpro.ma.orion.ui.select_time.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/maps/OrionSelectTimeIneligibleGuestsContextMap;", "", "productId", "", "numberOfUnits", "", "alertTile", "alertMessage", "conflictMessage", "oneSourceId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getNumberOfUnits", "()I", "getAlertTile", "getAlertMessage", "getConflictMessage", "getOneSourceId", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectTimeIneligibleGuestsContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTile;

    @NotNull
    private final String conflictMessage;
    private final int numberOfUnits;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String productId;

    public OrionSelectTimeIneligibleGuestsContextMap(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "alertTile");
        Intrinsics.checkNotNullParameter(str3, "alertMessage");
        Intrinsics.checkNotNullParameter(str4, "conflictMessage");
        Intrinsics.checkNotNullParameter(str5, "oneSourceId");
        this.productId = str;
        this.numberOfUnits = i;
        this.alertTile = str2;
        this.alertMessage = str3;
        this.conflictMessage = str4;
        this.oneSourceId = str5;
    }

    public static /* synthetic */ OrionSelectTimeIneligibleGuestsContextMap copy$default(OrionSelectTimeIneligibleGuestsContextMap orionSelectTimeIneligibleGuestsContextMap, String str, int i, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orionSelectTimeIneligibleGuestsContextMap.productId;
        }
        if ((i2 & 2) != 0) {
            i = orionSelectTimeIneligibleGuestsContextMap.numberOfUnits;
        }
        if ((i2 & 4) != 0) {
            str2 = orionSelectTimeIneligibleGuestsContextMap.alertTile;
        }
        if ((i2 & 8) != 0) {
            str3 = orionSelectTimeIneligibleGuestsContextMap.alertMessage;
        }
        if ((i2 & 16) != 0) {
            str4 = orionSelectTimeIneligibleGuestsContextMap.conflictMessage;
        }
        if ((i2 & 32) != 0) {
            str5 = orionSelectTimeIneligibleGuestsContextMap.oneSourceId;
        }
        String str6 = str4;
        String str7 = str5;
        return orionSelectTimeIneligibleGuestsContextMap.copy(str, i, str2, str3, str6, str7);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", OrionCommonAnalyticsConstants.VALUE_ORION_LINK_CATEGORY), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", this.productId, this.numberOfUnits, (String) null, (Function1) null, 24, (Object) null).toString()), TuplesKt.to("alert.title", this.alertTile), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("conflict.message", this.conflictMessage), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, this.oneSourceId), TuplesKt.to("flow.name", "Genie_Expedited_Access")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertTile() {
        return this.alertTile;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final OrionSelectTimeIneligibleGuestsContextMap copy(@NotNull String productId, int numberOfUnits, @NotNull String alertTile, @NotNull String alertMessage, @NotNull String conflictMessage, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(alertTile, "alertTile");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        return new OrionSelectTimeIneligibleGuestsContextMap(productId, numberOfUnits, alertTile, alertMessage, conflictMessage, oneSourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectTimeIneligibleGuestsContextMap)) {
            return false;
        }
        OrionSelectTimeIneligibleGuestsContextMap orionSelectTimeIneligibleGuestsContextMap = (OrionSelectTimeIneligibleGuestsContextMap) other;
        return Intrinsics.areEqual(this.productId, orionSelectTimeIneligibleGuestsContextMap.productId) && this.numberOfUnits == orionSelectTimeIneligibleGuestsContextMap.numberOfUnits && Intrinsics.areEqual(this.alertTile, orionSelectTimeIneligibleGuestsContextMap.alertTile) && Intrinsics.areEqual(this.alertMessage, orionSelectTimeIneligibleGuestsContextMap.alertMessage) && Intrinsics.areEqual(this.conflictMessage, orionSelectTimeIneligibleGuestsContextMap.conflictMessage) && Intrinsics.areEqual(this.oneSourceId, orionSelectTimeIneligibleGuestsContextMap.oneSourceId);
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final String getAlertTile() {
        return this.alertTile;
    }

    @NotNull
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    public final int getNumberOfUnits() {
        return this.numberOfUnits;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return (((((((((this.productId.hashCode() * 31) + Integer.hashCode(this.numberOfUnits)) * 31) + this.alertTile.hashCode()) * 31) + this.alertMessage.hashCode()) * 31) + this.conflictMessage.hashCode()) * 31) + this.oneSourceId.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectTimeIneligibleGuestsContextMap(productId=" + this.productId + ", numberOfUnits=" + this.numberOfUnits + ", alertTile=" + this.alertTile + ", alertMessage=" + this.alertMessage + ", conflictMessage=" + this.conflictMessage + ", oneSourceId=" + this.oneSourceId + ")";
    }
}
