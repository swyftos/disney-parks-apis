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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailRemoveProductDialogContextMap;", "", "productString", "", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProductString", "()Ljava/lang/String;", "getEvents", "build", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusV2ReviewDetailRemoveProductDialogContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String events;

    @NotNull
    private final String productString;

    public GeniePlusV2ReviewDetailRemoveProductDialogContextMap(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "productString");
        Intrinsics.checkNotNullParameter(str2, "events");
        this.productString = str;
        this.events = str2;
    }

    public static /* synthetic */ GeniePlusV2ReviewDetailRemoveProductDialogContextMap copy$default(GeniePlusV2ReviewDetailRemoveProductDialogContextMap geniePlusV2ReviewDetailRemoveProductDialogContextMap, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = geniePlusV2ReviewDetailRemoveProductDialogContextMap.productString;
        }
        if ((i & 2) != 0) {
            str2 = geniePlusV2ReviewDetailRemoveProductDialogContextMap.events;
        }
        return geniePlusV2ReviewDetailRemoveProductDialogContextMap.copy(str, str2);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", this.events), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final GeniePlusV2ReviewDetailRemoveProductDialogContextMap copy(@NotNull String productString, @NotNull String events) {
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(events, "events");
        return new GeniePlusV2ReviewDetailRemoveProductDialogContextMap(productString, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusV2ReviewDetailRemoveProductDialogContextMap)) {
            return false;
        }
        GeniePlusV2ReviewDetailRemoveProductDialogContextMap geniePlusV2ReviewDetailRemoveProductDialogContextMap = (GeniePlusV2ReviewDetailRemoveProductDialogContextMap) other;
        return Intrinsics.areEqual(this.productString, geniePlusV2ReviewDetailRemoveProductDialogContextMap.productString) && Intrinsics.areEqual(this.events, geniePlusV2ReviewDetailRemoveProductDialogContextMap.events);
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getProductString() {
        return this.productString;
    }

    public int hashCode() {
        return (this.productString.hashCode() * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeniePlusV2ReviewDetailRemoveProductDialogContextMap(productString=" + this.productString + ", events=" + this.events + ")";
    }
}
