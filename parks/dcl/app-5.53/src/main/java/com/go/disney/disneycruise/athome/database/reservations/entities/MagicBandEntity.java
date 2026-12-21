package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/MagicBandEntity;", "", "purchasedCard", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/PurchasedCardEntity;", "notPurchasedCard", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/NotPurchasedCardEntity;", "<init>", "(Lcom/go/disney/disneycruise/athome/database/reservations/entities/PurchasedCardEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/NotPurchasedCardEntity;)V", "getPurchasedCard", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/PurchasedCardEntity;", "getNotPurchasedCard", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/NotPurchasedCardEntity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBandEntity {
    public static final int $stable = 8;
    private final NotPurchasedCardEntity notPurchasedCard;
    private final PurchasedCardEntity purchasedCard;

    public static /* synthetic */ MagicBandEntity copy$default(MagicBandEntity magicBandEntity, PurchasedCardEntity purchasedCardEntity, NotPurchasedCardEntity notPurchasedCardEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            purchasedCardEntity = magicBandEntity.purchasedCard;
        }
        if ((i & 2) != 0) {
            notPurchasedCardEntity = magicBandEntity.notPurchasedCard;
        }
        return magicBandEntity.copy(purchasedCardEntity, notPurchasedCardEntity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PurchasedCardEntity getPurchasedCard() {
        return this.purchasedCard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NotPurchasedCardEntity getNotPurchasedCard() {
        return this.notPurchasedCard;
    }

    public final MagicBandEntity copy(PurchasedCardEntity purchasedCard, NotPurchasedCardEntity notPurchasedCard) {
        return new MagicBandEntity(purchasedCard, notPurchasedCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandEntity)) {
            return false;
        }
        MagicBandEntity magicBandEntity = (MagicBandEntity) other;
        return Intrinsics.areEqual(this.purchasedCard, magicBandEntity.purchasedCard) && Intrinsics.areEqual(this.notPurchasedCard, magicBandEntity.notPurchasedCard);
    }

    public int hashCode() {
        PurchasedCardEntity purchasedCardEntity = this.purchasedCard;
        int iHashCode = (purchasedCardEntity == null ? 0 : purchasedCardEntity.hashCode()) * 31;
        NotPurchasedCardEntity notPurchasedCardEntity = this.notPurchasedCard;
        return iHashCode + (notPurchasedCardEntity != null ? notPurchasedCardEntity.hashCode() : 0);
    }

    public String toString() {
        return "MagicBandEntity(purchasedCard=" + this.purchasedCard + ", notPurchasedCard=" + this.notPurchasedCard + ")";
    }

    public MagicBandEntity(PurchasedCardEntity purchasedCardEntity, NotPurchasedCardEntity notPurchasedCardEntity) {
        this.purchasedCard = purchasedCardEntity;
        this.notPurchasedCard = notPurchasedCardEntity;
    }

    public final PurchasedCardEntity getPurchasedCard() {
        return this.purchasedCard;
    }

    public final NotPurchasedCardEntity getNotPurchasedCard() {
        return this.notPurchasedCard;
    }
}
