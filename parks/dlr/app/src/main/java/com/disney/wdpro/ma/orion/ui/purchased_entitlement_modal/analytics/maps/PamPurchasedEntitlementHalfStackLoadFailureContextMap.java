package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.maps;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/maps/PamPurchasedEntitlementHalfStackLoadFailureContextMap;", "", "parkName", "", "searchDate", "searchWindowDays", "userAlert", "alertMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getParkName", "()Ljava/lang/String;", "getSearchDate", "getSearchWindowDays", "getUserAlert", "getAlertMessage", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementHalfStackLoadFailureContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String parkName;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchWindowDays;

    @NotNull
    private final String userAlert;

    public PamPurchasedEntitlementHalfStackLoadFailureContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "searchDate");
        Intrinsics.checkNotNullParameter(str3, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str4, "userAlert");
        Intrinsics.checkNotNullParameter(str5, "alertMessage");
        this.parkName = str;
        this.searchDate = str2;
        this.searchWindowDays = str3;
        this.userAlert = str4;
        this.alertMessage = str5;
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to("user.alert", this.userAlert), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("flow.name", "Genie_TipBoard")});
    }

    @NotNull
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    @NotNull
    public final String getUserAlert() {
        return this.userAlert;
    }
}
