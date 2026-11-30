package com.disney.wdpro.opp.dine.data.services.arrival.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowFacilityBase;", "offer", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "previousOffer", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;)V", "getOffer", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "getPreviousOffer", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FreezeArrivalWindowResponseModel extends ArrivalWindowFacilityBase {
    private static final long serialVersionUID = 1;

    @Nullable
    private final ArrivalWindowOffer offer;

    @Nullable
    private final ArrivalWindowOffer previousOffer;
    public static final int $stable = 8;

    public FreezeArrivalWindowResponseModel(@Nullable ArrivalWindowOffer arrivalWindowOffer, @Nullable ArrivalWindowOffer arrivalWindowOffer2) {
        this.offer = arrivalWindowOffer;
        this.previousOffer = arrivalWindowOffer2;
    }

    public static /* synthetic */ FreezeArrivalWindowResponseModel copy$default(FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel, ArrivalWindowOffer arrivalWindowOffer, ArrivalWindowOffer arrivalWindowOffer2, int i, Object obj) {
        if ((i & 1) != 0) {
            arrivalWindowOffer = freezeArrivalWindowResponseModel.offer;
        }
        if ((i & 2) != 0) {
            arrivalWindowOffer2 = freezeArrivalWindowResponseModel.previousOffer;
        }
        return freezeArrivalWindowResponseModel.copy(arrivalWindowOffer, arrivalWindowOffer2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ArrivalWindowOffer getOffer() {
        return this.offer;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ArrivalWindowOffer getPreviousOffer() {
        return this.previousOffer;
    }

    @NotNull
    public final FreezeArrivalWindowResponseModel copy(@Nullable ArrivalWindowOffer offer, @Nullable ArrivalWindowOffer previousOffer) {
        return new FreezeArrivalWindowResponseModel(offer, previousOffer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreezeArrivalWindowResponseModel)) {
            return false;
        }
        FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel = (FreezeArrivalWindowResponseModel) other;
        return Intrinsics.areEqual(this.offer, freezeArrivalWindowResponseModel.offer) && Intrinsics.areEqual(this.previousOffer, freezeArrivalWindowResponseModel.previousOffer);
    }

    @Nullable
    public final ArrivalWindowOffer getOffer() {
        return this.offer;
    }

    @Nullable
    public final ArrivalWindowOffer getPreviousOffer() {
        return this.previousOffer;
    }

    public int hashCode() {
        ArrivalWindowOffer arrivalWindowOffer = this.offer;
        int iHashCode = (arrivalWindowOffer == null ? 0 : arrivalWindowOffer.hashCode()) * 31;
        ArrivalWindowOffer arrivalWindowOffer2 = this.previousOffer;
        return iHashCode + (arrivalWindowOffer2 != null ? arrivalWindowOffer2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FreezeArrivalWindowResponseModel(offer=" + this.offer + ", previousOffer=" + this.previousOffer + ")";
    }

    public /* synthetic */ FreezeArrivalWindowResponseModel(ArrivalWindowOffer arrivalWindowOffer, ArrivalWindowOffer arrivalWindowOffer2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(arrivalWindowOffer, (i & 2) != 0 ? null : arrivalWindowOffer2);
    }
}
