package com.disney.wdpro.virtualqueue.service.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u00020\b8F¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u00020\b8F¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\n\u001a\u00020\u000b8F¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/GetTripLinkedGuestsResponse;", "Ljava/io/Serializable;", "responseStatus", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponseStatus;", "queues", "", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "tripGuests", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuestGroup;", "otherGuests", "selectionLimit", "", "conflicts", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponseStatus;Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/TripGuestGroup;Lcom/disney/wdpro/virtualqueue/service/model/TripGuestGroup;ILjava/util/List;)V", "getResponseStatus", "()Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponseStatus;", "getQueues", "()Ljava/util/List;", "getTripGuests", "()Lcom/disney/wdpro/virtualqueue/service/model/TripGuestGroup;", "getOtherGuests", "getSelectionLimit", "()I", "getConflicts", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetTripLinkedGuestsResponse implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<Conflict> conflicts;

    @NotNull
    private final TripGuestGroup otherGuests;

    @NotNull
    private final List<Queue> queues;

    @NotNull
    private final GetLinkedGuestsResponseStatus responseStatus;
    private final int selectionLimit;

    @NotNull
    private final TripGuestGroup tripGuests;

    public GetTripLinkedGuestsResponse() {
        this(null, null, null, null, 0, null, 63, null);
    }

    @NotNull
    public final List<Conflict> getConflicts() {
        List<Conflict> list = this.conflicts;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final TripGuestGroup getOtherGuests() {
        return this.otherGuests;
    }

    @NotNull
    public final List<Queue> getQueues() {
        return this.queues;
    }

    @NotNull
    public final GetLinkedGuestsResponseStatus getResponseStatus() {
        return this.responseStatus;
    }

    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    @NotNull
    public final TripGuestGroup getTripGuests() {
        return this.tripGuests;
    }

    public GetTripLinkedGuestsResponse(@NotNull GetLinkedGuestsResponseStatus getLinkedGuestsResponseStatus, @NotNull List<Queue> list, @NotNull TripGuestGroup tripGuestGroup, @NotNull TripGuestGroup tripGuestGroup2, int i, @NotNull List<Conflict> list2) {
        Intrinsics.checkNotNullParameter(getLinkedGuestsResponseStatus, "responseStatus");
        Intrinsics.checkNotNullParameter(list, "queues");
        Intrinsics.checkNotNullParameter(tripGuestGroup, "tripGuests");
        Intrinsics.checkNotNullParameter(tripGuestGroup2, "otherGuests");
        Intrinsics.checkNotNullParameter(list2, "conflicts");
        this.responseStatus = getLinkedGuestsResponseStatus;
        this.queues = list;
        this.tripGuests = tripGuestGroup;
        this.otherGuests = tripGuestGroup2;
        this.selectionLimit = i;
        this.conflicts = list2;
    }

    public /* synthetic */ GetTripLinkedGuestsResponse(GetLinkedGuestsResponseStatus getLinkedGuestsResponseStatus, List list, TripGuestGroup tripGuestGroup, TripGuestGroup tripGuestGroup2, int i, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? GetLinkedGuestsResponseStatus.OK : getLinkedGuestsResponseStatus, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? new TripGuestGroup(null, null, 3, null) : tripGuestGroup, (i2 & 8) != 0 ? new TripGuestGroup(null, null, 3, null) : tripGuestGroup2, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
