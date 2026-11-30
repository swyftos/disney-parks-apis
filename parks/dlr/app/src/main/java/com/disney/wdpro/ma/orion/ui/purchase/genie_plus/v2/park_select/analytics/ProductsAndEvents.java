package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", "", "products", "", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProducts", "()Ljava/lang/String;", "getEvents", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductsAndEvents {
    public static final int $stable = 0;

    @NotNull
    private final String events;

    @NotNull
    private final String products;

    public ProductsAndEvents(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "products");
        Intrinsics.checkNotNullParameter(str2, "events");
        this.products = str;
        this.events = str2;
    }

    public static /* synthetic */ ProductsAndEvents copy$default(ProductsAndEvents productsAndEvents, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productsAndEvents.products;
        }
        if ((i & 2) != 0) {
            str2 = productsAndEvents.events;
        }
        return productsAndEvents.copy(str, str2);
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
    public final ProductsAndEvents copy(@NotNull String products, @NotNull String events) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(events, "events");
        return new ProductsAndEvents(products, events);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductsAndEvents)) {
            return false;
        }
        ProductsAndEvents productsAndEvents = (ProductsAndEvents) other;
        return Intrinsics.areEqual(this.products, productsAndEvents.products) && Intrinsics.areEqual(this.events, productsAndEvents.events);
    }

    @NotNull
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getProducts() {
        return this.products;
    }

    public int hashCode() {
        return (this.products.hashCode() * 31) + this.events.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductsAndEvents(products=" + this.products + ", events=" + this.events + ")";
    }
}
