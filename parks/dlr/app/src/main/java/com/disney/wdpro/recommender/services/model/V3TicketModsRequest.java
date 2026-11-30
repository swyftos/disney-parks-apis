package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3TicketModsRequest;", "", RecommenderServiceConstants.GUEST_IDS, "", "", RecommenderServiceConstants.DATE, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGuestIds", "()Ljava/util/List;", "getDate", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3TicketModsRequest {

    @NotNull
    private final String date;

    @NotNull
    private final List<String> guestIds;

    public V3TicketModsRequest(@NotNull List<String> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.DATE);
        this.guestIds = list;
        this.date = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V3TicketModsRequest copy$default(V3TicketModsRequest v3TicketModsRequest, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = v3TicketModsRequest.guestIds;
        }
        if ((i & 2) != 0) {
            str = v3TicketModsRequest.date;
        }
        return v3TicketModsRequest.copy(list, str);
    }

    @NotNull
    public final List<String> component1() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final V3TicketModsRequest copy(@NotNull List<String> guestIds, @NotNull String date) {
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        return new V3TicketModsRequest(guestIds, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3TicketModsRequest)) {
            return false;
        }
        V3TicketModsRequest v3TicketModsRequest = (V3TicketModsRequest) other;
        return Intrinsics.areEqual(this.guestIds, v3TicketModsRequest.guestIds) && Intrinsics.areEqual(this.date, v3TicketModsRequest.date);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    public int hashCode() {
        return (this.guestIds.hashCode() * 31) + this.date.hashCode();
    }

    @NotNull
    public String toString() {
        return "V3TicketModsRequest(guestIds=" + this.guestIds + ", date=" + this.date + ")";
    }

    public /* synthetic */ V3TicketModsRequest(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, str);
    }
}
