package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0005\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3GetLinkedGuestsRequest;", "", RecommenderServiceConstants.DATE, "", RecommenderServiceConstants.PARK_ID, RecommenderServiceConstants.IS_PARK_HOPPING, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDate", "()Ljava/lang/String;", "getParkId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/services/model/V3GetLinkedGuestsRequest;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3GetLinkedGuestsRequest {

    @NotNull
    private final String date;

    @Nullable
    private final Boolean isParkHopping;

    @NotNull
    private final String parkId;

    public V3GetLinkedGuestsRequest(@NotNull String str, @NotNull String str2, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.PARK_ID);
        this.date = str;
        this.parkId = str2;
        this.isParkHopping = bool;
    }

    public static /* synthetic */ V3GetLinkedGuestsRequest copy$default(V3GetLinkedGuestsRequest v3GetLinkedGuestsRequest, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3GetLinkedGuestsRequest.date;
        }
        if ((i & 2) != 0) {
            str2 = v3GetLinkedGuestsRequest.parkId;
        }
        if ((i & 4) != 0) {
            bool = v3GetLinkedGuestsRequest.isParkHopping;
        }
        return v3GetLinkedGuestsRequest.copy(str, str2, bool);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsParkHopping() {
        return this.isParkHopping;
    }

    @NotNull
    public final V3GetLinkedGuestsRequest copy(@NotNull String date, @NotNull String parkId, @Nullable Boolean isParkHopping) {
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        return new V3GetLinkedGuestsRequest(date, parkId, isParkHopping);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3GetLinkedGuestsRequest)) {
            return false;
        }
        V3GetLinkedGuestsRequest v3GetLinkedGuestsRequest = (V3GetLinkedGuestsRequest) other;
        return Intrinsics.areEqual(this.date, v3GetLinkedGuestsRequest.date) && Intrinsics.areEqual(this.parkId, v3GetLinkedGuestsRequest.parkId) && Intrinsics.areEqual(this.isParkHopping, v3GetLinkedGuestsRequest.isParkHopping);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        int iHashCode = ((this.date.hashCode() * 31) + this.parkId.hashCode()) * 31;
        Boolean bool = this.isParkHopping;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    @Nullable
    public final Boolean isParkHopping() {
        return this.isParkHopping;
    }

    @NotNull
    public String toString() {
        return "V3GetLinkedGuestsRequest(date=" + this.date + ", parkId=" + this.parkId + ", isParkHopping=" + this.isParkHopping + ")";
    }

    public /* synthetic */ V3GetLinkedGuestsRequest(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : bool);
    }
}
