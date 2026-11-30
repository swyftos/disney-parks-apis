package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionTopPicksUnavailableContextMap;", "", "parkName", "", "searchDate", "alertTitle", "alertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getParkName", "()Ljava/lang/String;", "getSearchDate", "getAlertTitle", "getAlertMessage", "build", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTopPicksUnavailableContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @NotNull
    private final String parkName;

    @NotNull
    private final String searchDate;

    public OrionTopPicksUnavailableContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "searchDate");
        Intrinsics.checkNotNullParameter(str3, "alertTitle");
        Intrinsics.checkNotNullParameter(str4, "alertMessage");
        this.parkName = str;
        this.searchDate = str2;
        this.alertTitle = str3;
        this.alertMessage = str4;
    }

    public static /* synthetic */ OrionTopPicksUnavailableContextMap copy$default(OrionTopPicksUnavailableContextMap orionTopPicksUnavailableContextMap, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionTopPicksUnavailableContextMap.parkName;
        }
        if ((i & 2) != 0) {
            str2 = orionTopPicksUnavailableContextMap.searchDate;
        }
        if ((i & 4) != 0) {
            str3 = orionTopPicksUnavailableContextMap.alertTitle;
        }
        if ((i & 8) != 0) {
            str4 = orionTopPicksUnavailableContextMap.alertMessage;
        }
        return orionTopPicksUnavailableContextMap.copy(str, str2, str3, str4);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("user.alert", OrionCommonAnalyticsConstants.VALUE_FAVORED_UNAVAIL), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("alert.title", this.alertTitle), TuplesKt.to("flow.name", "Genie_TipBoard")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final OrionTopPicksUnavailableContextMap copy(@NotNull String parkName, @NotNull String searchDate, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        return new OrionTopPicksUnavailableContextMap(parkName, searchDate, alertTitle, alertMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionTopPicksUnavailableContextMap)) {
            return false;
        }
        OrionTopPicksUnavailableContextMap orionTopPicksUnavailableContextMap = (OrionTopPicksUnavailableContextMap) other;
        return Intrinsics.areEqual(this.parkName, orionTopPicksUnavailableContextMap.parkName) && Intrinsics.areEqual(this.searchDate, orionTopPicksUnavailableContextMap.searchDate) && Intrinsics.areEqual(this.alertTitle, orionTopPicksUnavailableContextMap.alertTitle) && Intrinsics.areEqual(this.alertMessage, orionTopPicksUnavailableContextMap.alertMessage);
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    public int hashCode() {
        return (((((this.parkName.hashCode() * 31) + this.searchDate.hashCode()) * 31) + this.alertTitle.hashCode()) * 31) + this.alertMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionTopPicksUnavailableContextMap(parkName=" + this.parkName + ", searchDate=" + this.searchDate + ", alertTitle=" + this.alertTitle + ", alertMessage=" + this.alertMessage + ")";
    }
}
