package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/PamPartyOrderInfo;", "", RecommenderConstants.ORDER_ID, "", RecommenderConstants.ORDER_ITEM_ID, "partyGuests", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getOrderId", "()Ljava/lang/String;", "getOrderItemId", "getPartyGuests", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamPartyOrderInfo {
    public static final int $stable = 8;

    @Nullable
    private final String orderId;

    @Nullable
    private final String orderItemId;

    @NotNull
    private final List<Guest> partyGuests;

    public PamPartyOrderInfo(@Nullable String str, @Nullable String str2, @NotNull List<? extends Guest> list) {
        Intrinsics.checkNotNullParameter(list, "partyGuests");
        this.orderId = str;
        this.orderItemId = str2;
        this.partyGuests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PamPartyOrderInfo copy$default(PamPartyOrderInfo pamPartyOrderInfo, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pamPartyOrderInfo.orderId;
        }
        if ((i & 2) != 0) {
            str2 = pamPartyOrderInfo.orderItemId;
        }
        if ((i & 4) != 0) {
            list = pamPartyOrderInfo.partyGuests;
        }
        return pamPartyOrderInfo.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final List<Guest> component3() {
        return this.partyGuests;
    }

    @NotNull
    public final PamPartyOrderInfo copy(@Nullable String orderId, @Nullable String orderItemId, @NotNull List<? extends Guest> partyGuests) {
        Intrinsics.checkNotNullParameter(partyGuests, "partyGuests");
        return new PamPartyOrderInfo(orderId, orderItemId, partyGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamPartyOrderInfo)) {
            return false;
        }
        PamPartyOrderInfo pamPartyOrderInfo = (PamPartyOrderInfo) other;
        return Intrinsics.areEqual(this.orderId, pamPartyOrderInfo.orderId) && Intrinsics.areEqual(this.orderItemId, pamPartyOrderInfo.orderItemId) && Intrinsics.areEqual(this.partyGuests, pamPartyOrderInfo.partyGuests);
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final String getOrderItemId() {
        return this.orderItemId;
    }

    @NotNull
    public final List<Guest> getPartyGuests() {
        return this.partyGuests;
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderItemId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.partyGuests.hashCode();
    }

    @NotNull
    public String toString() {
        return "PamPartyOrderInfo(orderId=" + this.orderId + ", orderItemId=" + this.orderItemId + ", partyGuests=" + this.partyGuests + ")";
    }
}
