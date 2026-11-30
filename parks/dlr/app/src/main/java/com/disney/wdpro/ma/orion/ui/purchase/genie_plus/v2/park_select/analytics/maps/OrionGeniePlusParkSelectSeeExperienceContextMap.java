package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.AnalyticsContext;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.ProductsAndEvents;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/maps/OrionGeniePlusParkSelectSeeExperienceContextMap;", "", "productsAndEvents", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;)V", "getProductsAndEvents", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", "build", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/AnalyticsContext;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusParkSelectSeeExperienceContextMap {
    public static final int $stable = 0;

    @NotNull
    private final ProductsAndEvents productsAndEvents;

    public OrionGeniePlusParkSelectSeeExperienceContextMap(@NotNull ProductsAndEvents productsAndEvents) {
        Intrinsics.checkNotNullParameter(productsAndEvents, "productsAndEvents");
        this.productsAndEvents = productsAndEvents;
    }

    public static /* synthetic */ OrionGeniePlusParkSelectSeeExperienceContextMap copy$default(OrionGeniePlusParkSelectSeeExperienceContextMap orionGeniePlusParkSelectSeeExperienceContextMap, ProductsAndEvents productsAndEvents, int i, Object obj) {
        if ((i & 1) != 0) {
            productsAndEvents = orionGeniePlusParkSelectSeeExperienceContextMap.productsAndEvents;
        }
        return orionGeniePlusParkSelectSeeExperienceContextMap.copy(productsAndEvents);
    }

    @NotNull
    public final AnalyticsContext build() {
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, OrionExperienceAnalyticsConstants.VALUE_ONBOARDING_EXPERIENCES_STATUS_COMPLETE), TuplesKt.to("store", "Experience"), TuplesKt.to("&&products", this.productsAndEvents.getProducts()), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
        if (!StringsKt.isBlank(this.productsAndEvents.getEvents())) {
            mapMutableMapOf.put("&&events", this.productsAndEvents.getEvents());
        }
        return new AnalyticsContext(mapMutableMapOf);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductsAndEvents getProductsAndEvents() {
        return this.productsAndEvents;
    }

    @NotNull
    public final OrionGeniePlusParkSelectSeeExperienceContextMap copy(@NotNull ProductsAndEvents productsAndEvents) {
        Intrinsics.checkNotNullParameter(productsAndEvents, "productsAndEvents");
        return new OrionGeniePlusParkSelectSeeExperienceContextMap(productsAndEvents);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionGeniePlusParkSelectSeeExperienceContextMap) && Intrinsics.areEqual(this.productsAndEvents, ((OrionGeniePlusParkSelectSeeExperienceContextMap) other).productsAndEvents);
    }

    @NotNull
    public final ProductsAndEvents getProductsAndEvents() {
        return this.productsAndEvents;
    }

    public int hashCode() {
        return this.productsAndEvents.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusParkSelectSeeExperienceContextMap(productsAndEvents=" + this.productsAndEvents + ")";
    }
}
