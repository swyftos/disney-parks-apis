package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBand.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/MagicBand;", "Ljava/io/Serializable;", "purchasedCard", "Lcom/go/disney/disneycruise/athome/model/reservation/PurchasedCard;", "notPurchasedCard", "Lcom/go/disney/disneycruise/athome/model/reservation/NotPurchasedCard;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/PurchasedCard;Lcom/go/disney/disneycruise/athome/model/reservation/NotPurchasedCard;)V", "getPurchasedCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/PurchasedCard;", "getNotPurchasedCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/NotPurchasedCard;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBand implements Serializable {
    public static final int $stable = 8;
    private final NotPurchasedCard notPurchasedCard;
    private final PurchasedCard purchasedCard;

    /* JADX WARN: Multi-variable type inference failed */
    public MagicBand() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MagicBand copy$default(MagicBand magicBand, PurchasedCard purchasedCard, NotPurchasedCard notPurchasedCard, int i, Object obj) {
        if ((i & 1) != 0) {
            purchasedCard = magicBand.purchasedCard;
        }
        if ((i & 2) != 0) {
            notPurchasedCard = magicBand.notPurchasedCard;
        }
        return magicBand.copy(purchasedCard, notPurchasedCard);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PurchasedCard getPurchasedCard() {
        return this.purchasedCard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NotPurchasedCard getNotPurchasedCard() {
        return this.notPurchasedCard;
    }

    public final MagicBand copy(PurchasedCard purchasedCard, NotPurchasedCard notPurchasedCard) {
        return new MagicBand(purchasedCard, notPurchasedCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBand)) {
            return false;
        }
        MagicBand magicBand = (MagicBand) other;
        return Intrinsics.areEqual(this.purchasedCard, magicBand.purchasedCard) && Intrinsics.areEqual(this.notPurchasedCard, magicBand.notPurchasedCard);
    }

    public int hashCode() {
        PurchasedCard purchasedCard = this.purchasedCard;
        int iHashCode = (purchasedCard == null ? 0 : purchasedCard.hashCode()) * 31;
        NotPurchasedCard notPurchasedCard = this.notPurchasedCard;
        return iHashCode + (notPurchasedCard != null ? notPurchasedCard.hashCode() : 0);
    }

    public String toString() {
        return "MagicBand(purchasedCard=" + this.purchasedCard + ", notPurchasedCard=" + this.notPurchasedCard + ")";
    }

    public MagicBand(PurchasedCard purchasedCard, NotPurchasedCard notPurchasedCard) {
        this.purchasedCard = purchasedCard;
        this.notPurchasedCard = notPurchasedCard;
    }

    public /* synthetic */ MagicBand(PurchasedCard purchasedCard, NotPurchasedCard notPurchasedCard, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : purchasedCard, (i & 2) != 0 ? null : notPurchasedCard);
    }

    public final PurchasedCard getPurchasedCard() {
        return this.purchasedCard;
    }

    public final NotPurchasedCard getNotPurchasedCard() {
        return this.notPurchasedCard;
    }
}
