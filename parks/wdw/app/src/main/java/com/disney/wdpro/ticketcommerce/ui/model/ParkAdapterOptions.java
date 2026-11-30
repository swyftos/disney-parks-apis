package com.disney.wdpro.ticketcommerce.ui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/model/ParkAdapterOptions;", "", "showFromPrice", "", "boldPrice", "showByTicketText", "<init>", "(ZZZ)V", "getShowFromPrice", "()Z", "getBoldPrice", "getShowByTicketText", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ParkAdapterOptions {
    private final boolean boldPrice;
    private final boolean showByTicketText;
    private final boolean showFromPrice;

    public ParkAdapterOptions() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ ParkAdapterOptions copy$default(ParkAdapterOptions parkAdapterOptions, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = parkAdapterOptions.showFromPrice;
        }
        if ((i & 2) != 0) {
            z2 = parkAdapterOptions.boldPrice;
        }
        if ((i & 4) != 0) {
            z3 = parkAdapterOptions.showByTicketText;
        }
        return parkAdapterOptions.copy(z, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowFromPrice() {
        return this.showFromPrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getBoldPrice() {
        return this.boldPrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowByTicketText() {
        return this.showByTicketText;
    }

    @NotNull
    public final ParkAdapterOptions copy(boolean showFromPrice, boolean boldPrice, boolean showByTicketText) {
        return new ParkAdapterOptions(showFromPrice, boldPrice, showByTicketText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkAdapterOptions)) {
            return false;
        }
        ParkAdapterOptions parkAdapterOptions = (ParkAdapterOptions) other;
        return this.showFromPrice == parkAdapterOptions.showFromPrice && this.boldPrice == parkAdapterOptions.boldPrice && this.showByTicketText == parkAdapterOptions.showByTicketText;
    }

    public final boolean getBoldPrice() {
        return this.boldPrice;
    }

    public final boolean getShowByTicketText() {
        return this.showByTicketText;
    }

    public final boolean getShowFromPrice() {
        return this.showFromPrice;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.showFromPrice) * 31) + Boolean.hashCode(this.boldPrice)) * 31) + Boolean.hashCode(this.showByTicketText);
    }

    @NotNull
    public String toString() {
        return "ParkAdapterOptions(showFromPrice=" + this.showFromPrice + ", boldPrice=" + this.boldPrice + ", showByTicketText=" + this.showByTicketText + ")";
    }

    public ParkAdapterOptions(boolean z, boolean z2, boolean z3) {
        this.showFromPrice = z;
        this.boldPrice = z2;
        this.showByTicketText = z3;
    }

    public /* synthetic */ ParkAdapterOptions(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
    }
}
