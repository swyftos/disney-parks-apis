package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCopies;", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;", "detailView", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;)V", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestCardCopies;", "getDetailView", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/RoomRequestDetailView;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RoomRequestCopies {
    public static final int $stable = 0;

    @Nullable
    private final RoomRequestCardCopies card;

    @Nullable
    private final RoomRequestDetailView detailView;

    public RoomRequestCopies(@Nullable RoomRequestCardCopies roomRequestCardCopies, @Nullable RoomRequestDetailView roomRequestDetailView) {
        this.card = roomRequestCardCopies;
        this.detailView = roomRequestDetailView;
    }

    public static /* synthetic */ RoomRequestCopies copy$default(RoomRequestCopies roomRequestCopies, RoomRequestCardCopies roomRequestCardCopies, RoomRequestDetailView roomRequestDetailView, int i, Object obj) {
        if ((i & 1) != 0) {
            roomRequestCardCopies = roomRequestCopies.card;
        }
        if ((i & 2) != 0) {
            roomRequestDetailView = roomRequestCopies.detailView;
        }
        return roomRequestCopies.copy(roomRequestCardCopies, roomRequestDetailView);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RoomRequestCardCopies getCard() {
        return this.card;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoomRequestDetailView getDetailView() {
        return this.detailView;
    }

    @NotNull
    public final RoomRequestCopies copy(@Nullable RoomRequestCardCopies card, @Nullable RoomRequestDetailView detailView) {
        return new RoomRequestCopies(card, detailView);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomRequestCopies)) {
            return false;
        }
        RoomRequestCopies roomRequestCopies = (RoomRequestCopies) other;
        return Intrinsics.areEqual(this.card, roomRequestCopies.card) && Intrinsics.areEqual(this.detailView, roomRequestCopies.detailView);
    }

    @Nullable
    public final RoomRequestCardCopies getCard() {
        return this.card;
    }

    @Nullable
    public final RoomRequestDetailView getDetailView() {
        return this.detailView;
    }

    public int hashCode() {
        RoomRequestCardCopies roomRequestCardCopies = this.card;
        int iHashCode = (roomRequestCardCopies == null ? 0 : roomRequestCardCopies.hashCode()) * 31;
        RoomRequestDetailView roomRequestDetailView = this.detailView;
        return iHashCode + (roomRequestDetailView != null ? roomRequestDetailView.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoomRequestCopies(card=" + this.card + ", detailView=" + this.detailView + ")";
    }
}
