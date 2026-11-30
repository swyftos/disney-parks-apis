package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PendingOrderModification;", "", "id", "", "items", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningOrderItem;", "subtotal", "", "tax", "total", "requiresPayment", "", "<init>", "(Ljava/lang/String;Ljava/util/List;FFFZ)V", "getId", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getSubtotal", "()F", "getTax", "getTotal", "getRequiresPayment", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PendingOrderModification {

    @NotNull
    private final String id;

    @NotNull
    private final List<PlanningOrderItem> items;
    private final boolean requiresPayment;
    private final float subtotal;
    private final float tax;
    private final float total;

    public PendingOrderModification(@NotNull String str, @NotNull List<PlanningOrderItem> list, float f, float f2, float f3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "items");
        this.id = str;
        this.items = list;
        this.subtotal = f;
        this.tax = f2;
        this.total = f3;
        this.requiresPayment = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingOrderModification copy$default(PendingOrderModification pendingOrderModification, String str, List list, float f, float f2, float f3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendingOrderModification.id;
        }
        if ((i & 2) != 0) {
            list = pendingOrderModification.items;
        }
        if ((i & 4) != 0) {
            f = pendingOrderModification.subtotal;
        }
        if ((i & 8) != 0) {
            f2 = pendingOrderModification.tax;
        }
        if ((i & 16) != 0) {
            f3 = pendingOrderModification.total;
        }
        if ((i & 32) != 0) {
            z = pendingOrderModification.requiresPayment;
        }
        float f4 = f3;
        boolean z2 = z;
        return pendingOrderModification.copy(str, list, f, f2, f4, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<PlanningOrderItem> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    @NotNull
    public final PendingOrderModification copy(@NotNull String id, @NotNull List<PlanningOrderItem> items, float subtotal, float tax, float total, boolean requiresPayment) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        return new PendingOrderModification(id, items, subtotal, tax, total, requiresPayment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingOrderModification)) {
            return false;
        }
        PendingOrderModification pendingOrderModification = (PendingOrderModification) other;
        return Intrinsics.areEqual(this.id, pendingOrderModification.id) && Intrinsics.areEqual(this.items, pendingOrderModification.items) && Float.compare(this.subtotal, pendingOrderModification.subtotal) == 0 && Float.compare(this.tax, pendingOrderModification.tax) == 0 && Float.compare(this.total, pendingOrderModification.total) == 0 && this.requiresPayment == pendingOrderModification.requiresPayment;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<PlanningOrderItem> getItems() {
        return this.items;
    }

    public final boolean getRequiresPayment() {
        return this.requiresPayment;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public final float getTax() {
        return this.tax;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.items.hashCode()) * 31) + Float.hashCode(this.subtotal)) * 31) + Float.hashCode(this.tax)) * 31) + Float.hashCode(this.total)) * 31) + Boolean.hashCode(this.requiresPayment);
    }

    @NotNull
    public String toString() {
        return "PendingOrderModification(id=" + this.id + ", items=" + this.items + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ", requiresPayment=" + this.requiresPayment + ")";
    }
}
