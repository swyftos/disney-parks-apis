package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCopies;", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;", "detailView", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeDetailCopies;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeDetailCopies;)V", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;", "getDetailView", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeDetailCopies;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalTimeCopies {
    public static final int $stable = 8;

    @Nullable
    private final ArrivalTimeCard card;

    @Nullable
    private final ArrivalTimeDetailCopies detailView;

    public ArrivalTimeCopies(@Nullable ArrivalTimeCard arrivalTimeCard, @Nullable ArrivalTimeDetailCopies arrivalTimeDetailCopies) {
        this.card = arrivalTimeCard;
        this.detailView = arrivalTimeDetailCopies;
    }

    public static /* synthetic */ ArrivalTimeCopies copy$default(ArrivalTimeCopies arrivalTimeCopies, ArrivalTimeCard arrivalTimeCard, ArrivalTimeDetailCopies arrivalTimeDetailCopies, int i, Object obj) {
        if ((i & 1) != 0) {
            arrivalTimeCard = arrivalTimeCopies.card;
        }
        if ((i & 2) != 0) {
            arrivalTimeDetailCopies = arrivalTimeCopies.detailView;
        }
        return arrivalTimeCopies.copy(arrivalTimeCard, arrivalTimeDetailCopies);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ArrivalTimeCard getCard() {
        return this.card;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArrivalTimeDetailCopies getDetailView() {
        return this.detailView;
    }

    @NotNull
    public final ArrivalTimeCopies copy(@Nullable ArrivalTimeCard card, @Nullable ArrivalTimeDetailCopies detailView) {
        return new ArrivalTimeCopies(card, detailView);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalTimeCopies)) {
            return false;
        }
        ArrivalTimeCopies arrivalTimeCopies = (ArrivalTimeCopies) other;
        return Intrinsics.areEqual(this.card, arrivalTimeCopies.card) && Intrinsics.areEqual(this.detailView, arrivalTimeCopies.detailView);
    }

    @Nullable
    public final ArrivalTimeCard getCard() {
        return this.card;
    }

    @Nullable
    public final ArrivalTimeDetailCopies getDetailView() {
        return this.detailView;
    }

    public int hashCode() {
        ArrivalTimeCard arrivalTimeCard = this.card;
        int iHashCode = (arrivalTimeCard == null ? 0 : arrivalTimeCard.hashCode()) * 31;
        ArrivalTimeDetailCopies arrivalTimeDetailCopies = this.detailView;
        return iHashCode + (arrivalTimeDetailCopies != null ? arrivalTimeDetailCopies.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ArrivalTimeCopies(card=" + this.card + ", detailView=" + this.detailView + ")";
    }
}
