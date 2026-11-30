package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailsOfferExpiredContextMap;", "", "products", "", "events", "userAlert", "alertMessage", "alertTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProducts", "()Ljava/lang/String;", "getEvents", "getUserAlert", "getAlertMessage", "getAlertTitle", "build", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusV2ReviewDetailsOfferExpiredContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String alertMessage;

    @NotNull
    private final String alertTitle;

    @NotNull
    private final String events;

    @NotNull
    private final String products;

    @NotNull
    private final String userAlert;

    public GeniePlusV2ReviewDetailsOfferExpiredContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "products");
        Intrinsics.checkNotNullParameter(str2, "events");
        Intrinsics.checkNotNullParameter(str3, "userAlert");
        Intrinsics.checkNotNullParameter(str4, "alertMessage");
        Intrinsics.checkNotNullParameter(str5, "alertTitle");
        this.products = str;
        this.events = str2;
        this.userAlert = str3;
        this.alertMessage = str4;
        this.alertTitle = str5;
    }

    public static /* synthetic */ GeniePlusV2ReviewDetailsOfferExpiredContextMap copy$default(GeniePlusV2ReviewDetailsOfferExpiredContextMap geniePlusV2ReviewDetailsOfferExpiredContextMap, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = geniePlusV2ReviewDetailsOfferExpiredContextMap.products;
        }
        if ((i & 2) != 0) {
            str2 = geniePlusV2ReviewDetailsOfferExpiredContextMap.events;
        }
        if ((i & 4) != 0) {
            str3 = geniePlusV2ReviewDetailsOfferExpiredContextMap.userAlert;
        }
        if ((i & 8) != 0) {
            str4 = geniePlusV2ReviewDetailsOfferExpiredContextMap.alertMessage;
        }
        if ((i & 16) != 0) {
            str5 = geniePlusV2ReviewDetailsOfferExpiredContextMap.alertTitle;
        }
        String str6 = str5;
        String str7 = str3;
        return geniePlusV2ReviewDetailsOfferExpiredContextMap.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("flow.name", "Genie_Plus_Purchase"), TuplesKt.to("&&products", this.products), TuplesKt.to("&&events", this.events), TuplesKt.to("alert.message", this.alertMessage), TuplesKt.to("alert.title", this.alertTitle), TuplesKt.to("user.alert", this.userAlert)});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProducts() {
        return this.products;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserAlert() {
        return this.userAlert;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAlertTitle() {
        return this.alertTitle;
    }

    @NotNull
    public final GeniePlusV2ReviewDetailsOfferExpiredContextMap copy(@NotNull String products, @NotNull String events, @NotNull String userAlert, @NotNull String alertMessage, @NotNull String alertTitle) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(userAlert, "userAlert");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        return new GeniePlusV2ReviewDetailsOfferExpiredContextMap(products, events, userAlert, alertMessage, alertTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusV2ReviewDetailsOfferExpiredContextMap)) {
            return false;
        }
        GeniePlusV2ReviewDetailsOfferExpiredContextMap geniePlusV2ReviewDetailsOfferExpiredContextMap = (GeniePlusV2ReviewDetailsOfferExpiredContextMap) other;
        return Intrinsics.areEqual(this.products, geniePlusV2ReviewDetailsOfferExpiredContextMap.products) && Intrinsics.areEqual(this.events, geniePlusV2ReviewDetailsOfferExpiredContextMap.events) && Intrinsics.areEqual(this.userAlert, geniePlusV2ReviewDetailsOfferExpiredContextMap.userAlert) && Intrinsics.areEqual(this.alertMessage, geniePlusV2ReviewDetailsOfferExpiredContextMap.alertMessage) && Intrinsics.areEqual(this.alertTitle, geniePlusV2ReviewDetailsOfferExpiredContextMap.alertTitle);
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
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getProducts() {
        return this.products;
    }

    @NotNull
    public final String getUserAlert() {
        return this.userAlert;
    }

    public int hashCode() {
        return (((((((this.products.hashCode() * 31) + this.events.hashCode()) * 31) + this.userAlert.hashCode()) * 31) + this.alertMessage.hashCode()) * 31) + this.alertTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeniePlusV2ReviewDetailsOfferExpiredContextMap(products=" + this.products + ", events=" + this.events + ", userAlert=" + this.userAlert + ", alertMessage=" + this.alertMessage + ", alertTitle=" + this.alertTitle + ")";
    }
}
