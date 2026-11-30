package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopies;", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;", "detailView", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;)V", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsCopiesCard;", "getDetailView", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PinsCopies {
    public static final int $stable = 0;

    @Nullable
    private final PinsCopiesCard card;

    @NotNull
    private final PinsDetailViewCopies detailView;

    public PinsCopies(@Nullable PinsCopiesCard pinsCopiesCard, @NotNull PinsDetailViewCopies pinsDetailViewCopies) {
        Intrinsics.checkNotNullParameter(pinsDetailViewCopies, "detailView");
        this.card = pinsCopiesCard;
        this.detailView = pinsDetailViewCopies;
    }

    public static /* synthetic */ PinsCopies copy$default(PinsCopies pinsCopies, PinsCopiesCard pinsCopiesCard, PinsDetailViewCopies pinsDetailViewCopies, int i, Object obj) {
        if ((i & 1) != 0) {
            pinsCopiesCard = pinsCopies.card;
        }
        if ((i & 2) != 0) {
            pinsDetailViewCopies = pinsCopies.detailView;
        }
        return pinsCopies.copy(pinsCopiesCard, pinsDetailViewCopies);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PinsCopiesCard getCard() {
        return this.card;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PinsDetailViewCopies getDetailView() {
        return this.detailView;
    }

    @NotNull
    public final PinsCopies copy(@Nullable PinsCopiesCard card, @NotNull PinsDetailViewCopies detailView) {
        Intrinsics.checkNotNullParameter(detailView, "detailView");
        return new PinsCopies(card, detailView);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinsCopies)) {
            return false;
        }
        PinsCopies pinsCopies = (PinsCopies) other;
        return Intrinsics.areEqual(this.card, pinsCopies.card) && Intrinsics.areEqual(this.detailView, pinsCopies.detailView);
    }

    @Nullable
    public final PinsCopiesCard getCard() {
        return this.card;
    }

    @NotNull
    public final PinsDetailViewCopies getDetailView() {
        return this.detailView;
    }

    public int hashCode() {
        PinsCopiesCard pinsCopiesCard = this.card;
        return ((pinsCopiesCard == null ? 0 : pinsCopiesCard.hashCode()) * 31) + this.detailView.hashCode();
    }

    @NotNull
    public String toString() {
        return "PinsCopies(card=" + this.card + ", detailView=" + this.detailView + ")";
    }
}
