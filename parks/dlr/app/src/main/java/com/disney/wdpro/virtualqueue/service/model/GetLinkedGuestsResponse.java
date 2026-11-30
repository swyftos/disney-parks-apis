package com.disney.wdpro.virtualqueue.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00058FX\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponse;", "Ljava/io/Serializable;", "responseStatus", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponseStatus;", "guests", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "queues", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "conflicts", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "planningPartyGuestIds", "", "tripGuestIds", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponseStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getResponseStatus", "()Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponseStatus;", "getGuests", "()Ljava/util/List;", "getQueues", "getConflicts", "getPlanningPartyGuestIds", "getTripGuestIds", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetLinkedGuestsResponse implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<Conflict> conflicts;

    @NotNull
    private final List<LinkedGuest> guests;

    @NotNull
    private final List<String> planningPartyGuestIds;

    @NotNull
    private final List<Queue> queues;

    @NotNull
    private final GetLinkedGuestsResponseStatus responseStatus;

    @SerializedName("tripPartyGuestIds")
    @NotNull
    private final List<String> tripGuestIds;

    public GetLinkedGuestsResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    public final List<Conflict> getConflicts() {
        List<Conflict> list = this.conflicts;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<LinkedGuest> getGuests() {
        List<LinkedGuest> list = this.guests;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<String> getPlanningPartyGuestIds() {
        List<String> list = this.planningPartyGuestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<Queue> getQueues() {
        List<Queue> list = this.queues;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final GetLinkedGuestsResponseStatus getResponseStatus() {
        GetLinkedGuestsResponseStatus getLinkedGuestsResponseStatus = this.responseStatus;
        return getLinkedGuestsResponseStatus == null ? GetLinkedGuestsResponseStatus.INVALID_GUEST : getLinkedGuestsResponseStatus;
    }

    @NotNull
    public final List<String> getTripGuestIds() {
        List<String> list = this.tripGuestIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public GetLinkedGuestsResponse(@NotNull GetLinkedGuestsResponseStatus getLinkedGuestsResponseStatus, @NotNull List<LinkedGuest> list, @NotNull List<Queue> list2, @NotNull List<Conflict> list3, @NotNull List<String> list4, @NotNull List<String> list5) {
        Intrinsics.checkNotNullParameter(getLinkedGuestsResponseStatus, "responseStatus");
        Intrinsics.checkNotNullParameter(list, "guests");
        Intrinsics.checkNotNullParameter(list2, "queues");
        Intrinsics.checkNotNullParameter(list3, "conflicts");
        Intrinsics.checkNotNullParameter(list4, "planningPartyGuestIds");
        Intrinsics.checkNotNullParameter(list5, "tripGuestIds");
        this.responseStatus = getLinkedGuestsResponseStatus;
        this.guests = list;
        this.queues = list2;
        this.conflicts = list3;
        this.planningPartyGuestIds = list4;
        this.tripGuestIds = list5;
    }

    public /* synthetic */ GetLinkedGuestsResponse(GetLinkedGuestsResponseStatus getLinkedGuestsResponseStatus, List list, List list2, List list3, List list4, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? GetLinkedGuestsResponseStatus.OK : getLinkedGuestsResponseStatus, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? CollectionsKt.emptyList() : list3, (i & 16) != 0 ? CollectionsKt.emptyList() : list4, (i & 32) != 0 ? CollectionsKt.emptyList() : list5);
    }
}
