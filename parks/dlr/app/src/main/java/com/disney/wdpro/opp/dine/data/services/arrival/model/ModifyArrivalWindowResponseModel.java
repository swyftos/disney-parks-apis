package com.disney.wdpro.opp.dine.data.services.arrival.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "Ljava/io/Serializable;", "bookingId", "", "offer", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowOffer;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowOffer;)V", "getBookingId", "()Ljava/lang/String;", "getOffer", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowOffer;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModifyArrivalWindowResponseModel implements Serializable {
    public static final int $stable = 0;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String bookingId;

    @Nullable
    private final ModifyArrivalWindowOffer offer;

    public ModifyArrivalWindowResponseModel(@Nullable String str, @Nullable ModifyArrivalWindowOffer modifyArrivalWindowOffer) {
        this.bookingId = str;
        this.offer = modifyArrivalWindowOffer;
    }

    public static /* synthetic */ ModifyArrivalWindowResponseModel copy$default(ModifyArrivalWindowResponseModel modifyArrivalWindowResponseModel, String str, ModifyArrivalWindowOffer modifyArrivalWindowOffer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modifyArrivalWindowResponseModel.bookingId;
        }
        if ((i & 2) != 0) {
            modifyArrivalWindowOffer = modifyArrivalWindowResponseModel.offer;
        }
        return modifyArrivalWindowResponseModel.copy(str, modifyArrivalWindowOffer);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModifyArrivalWindowOffer getOffer() {
        return this.offer;
    }

    @NotNull
    public final ModifyArrivalWindowResponseModel copy(@Nullable String bookingId, @Nullable ModifyArrivalWindowOffer offer) {
        return new ModifyArrivalWindowResponseModel(bookingId, offer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModifyArrivalWindowResponseModel)) {
            return false;
        }
        ModifyArrivalWindowResponseModel modifyArrivalWindowResponseModel = (ModifyArrivalWindowResponseModel) other;
        return Intrinsics.areEqual(this.bookingId, modifyArrivalWindowResponseModel.bookingId) && Intrinsics.areEqual(this.offer, modifyArrivalWindowResponseModel.offer);
    }

    @Nullable
    public final String getBookingId() {
        return this.bookingId;
    }

    @Nullable
    public final ModifyArrivalWindowOffer getOffer() {
        return this.offer;
    }

    public int hashCode() {
        String str = this.bookingId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ModifyArrivalWindowOffer modifyArrivalWindowOffer = this.offer;
        return iHashCode + (modifyArrivalWindowOffer != null ? modifyArrivalWindowOffer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModifyArrivalWindowResponseModel(bookingId=" + this.bookingId + ", offer=" + this.offer + ")";
    }
}
