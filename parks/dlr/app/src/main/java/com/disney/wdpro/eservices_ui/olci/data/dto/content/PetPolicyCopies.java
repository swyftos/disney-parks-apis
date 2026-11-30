package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCopies;", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;", "detailView", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;)V", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyCardCopies;", "getDetailView", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetPolicyCopies {
    public static final int $stable = 0;

    @Nullable
    private final PetPolicyCardCopies card;

    @Nullable
    private final PetPolicyDetailView detailView;

    public PetPolicyCopies(@Nullable PetPolicyCardCopies petPolicyCardCopies, @Nullable PetPolicyDetailView petPolicyDetailView) {
        this.card = petPolicyCardCopies;
        this.detailView = petPolicyDetailView;
    }

    public static /* synthetic */ PetPolicyCopies copy$default(PetPolicyCopies petPolicyCopies, PetPolicyCardCopies petPolicyCardCopies, PetPolicyDetailView petPolicyDetailView, int i, Object obj) {
        if ((i & 1) != 0) {
            petPolicyCardCopies = petPolicyCopies.card;
        }
        if ((i & 2) != 0) {
            petPolicyDetailView = petPolicyCopies.detailView;
        }
        return petPolicyCopies.copy(petPolicyCardCopies, petPolicyDetailView);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PetPolicyCardCopies getCard() {
        return this.card;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PetPolicyDetailView getDetailView() {
        return this.detailView;
    }

    @NotNull
    public final PetPolicyCopies copy(@Nullable PetPolicyCardCopies card, @Nullable PetPolicyDetailView detailView) {
        return new PetPolicyCopies(card, detailView);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetPolicyCopies)) {
            return false;
        }
        PetPolicyCopies petPolicyCopies = (PetPolicyCopies) other;
        return Intrinsics.areEqual(this.card, petPolicyCopies.card) && Intrinsics.areEqual(this.detailView, petPolicyCopies.detailView);
    }

    @Nullable
    public final PetPolicyCardCopies getCard() {
        return this.card;
    }

    @Nullable
    public final PetPolicyDetailView getDetailView() {
        return this.detailView;
    }

    public int hashCode() {
        PetPolicyCardCopies petPolicyCardCopies = this.card;
        int iHashCode = (petPolicyCardCopies == null ? 0 : petPolicyCardCopies.hashCode()) * 31;
        PetPolicyDetailView petPolicyDetailView = this.detailView;
        return iHashCode + (petPolicyDetailView != null ? petPolicyDetailView.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PetPolicyCopies(card=" + this.card + ", detailView=" + this.detailView + ")";
    }
}
