package com.disney.wdpro.eservices_ui.olci.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInOptionals;", "", "checkInPets", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPets;", "checkInRoomRequest", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInRoomRequests;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPets;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInRoomRequests;)V", "getCheckInPets", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPets;", "getCheckInRoomRequest", "()Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInRoomRequests;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInOptionals {
    public static final int $stable = 8;

    @NotNull
    private final CheckInPets checkInPets;

    @NotNull
    private final CheckInRoomRequests checkInRoomRequest;

    public CheckInOptionals(@NotNull CheckInPets checkInPets, @NotNull CheckInRoomRequests checkInRoomRequests) {
        Intrinsics.checkNotNullParameter(checkInPets, "checkInPets");
        Intrinsics.checkNotNullParameter(checkInRoomRequests, "checkInRoomRequest");
        this.checkInPets = checkInPets;
        this.checkInRoomRequest = checkInRoomRequests;
    }

    public static /* synthetic */ CheckInOptionals copy$default(CheckInOptionals checkInOptionals, CheckInPets checkInPets, CheckInRoomRequests checkInRoomRequests, int i, Object obj) {
        if ((i & 1) != 0) {
            checkInPets = checkInOptionals.checkInPets;
        }
        if ((i & 2) != 0) {
            checkInRoomRequests = checkInOptionals.checkInRoomRequest;
        }
        return checkInOptionals.copy(checkInPets, checkInRoomRequests);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CheckInPets getCheckInPets() {
        return this.checkInPets;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CheckInRoomRequests getCheckInRoomRequest() {
        return this.checkInRoomRequest;
    }

    @NotNull
    public final CheckInOptionals copy(@NotNull CheckInPets checkInPets, @NotNull CheckInRoomRequests checkInRoomRequest) {
        Intrinsics.checkNotNullParameter(checkInPets, "checkInPets");
        Intrinsics.checkNotNullParameter(checkInRoomRequest, "checkInRoomRequest");
        return new CheckInOptionals(checkInPets, checkInRoomRequest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInOptionals)) {
            return false;
        }
        CheckInOptionals checkInOptionals = (CheckInOptionals) other;
        return Intrinsics.areEqual(this.checkInPets, checkInOptionals.checkInPets) && Intrinsics.areEqual(this.checkInRoomRequest, checkInOptionals.checkInRoomRequest);
    }

    @NotNull
    public final CheckInPets getCheckInPets() {
        return this.checkInPets;
    }

    @NotNull
    public final CheckInRoomRequests getCheckInRoomRequest() {
        return this.checkInRoomRequest;
    }

    public int hashCode() {
        return (this.checkInPets.hashCode() * 31) + this.checkInRoomRequest.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckInOptionals(checkInPets=" + this.checkInPets + ", checkInRoomRequest=" + this.checkInRoomRequest + ")";
    }
}
