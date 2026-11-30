package com.disney.wdpro.virtualqueue.service.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripGuestGroup;", "Ljava/io/Serializable;", "guests", "", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuest;", "ineligibleGuests", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getGuests", "()Ljava/util/List;", "getIneligibleGuests", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripGuestGroup implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<TripGuest> guests;

    @NotNull
    private final List<TripGuest> ineligibleGuests;

    /* JADX WARN: Illegal instructions before constructor call */
    public TripGuestGroup() {
        List list = null;
        this(list, list, 3, list);
    }

    @NotNull
    public final List<TripGuest> getGuests() {
        List<TripGuest> list = this.guests;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<TripGuest> getIneligibleGuests() {
        List<TripGuest> list = this.ineligibleGuests;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public TripGuestGroup(@NotNull List<TripGuest> list, @NotNull List<TripGuest> list2) {
        Intrinsics.checkNotNullParameter(list, "guests");
        Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
        this.guests = list;
        this.ineligibleGuests = list2;
    }

    public /* synthetic */ TripGuestGroup(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
