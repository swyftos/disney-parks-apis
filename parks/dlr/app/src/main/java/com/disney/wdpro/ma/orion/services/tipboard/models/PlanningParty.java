package com.disney.wdpro.ma.orion.services.tipboard.models;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty;", "", "id", "", "park", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty$Park;", "guestIds", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty$Park;Ljava/util/List;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getPark", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty$Park;", "getGuestIds", "()Ljava/util/List;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Park", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningParty {

    @NotNull
    private final LocalDateTime endDateTime;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String id;

    @NotNull
    private final Park park;

    @NotNull
    private final LocalDateTime startDateTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/PlanningParty$Park;", "", "<init>", "(Ljava/lang/String;I)V", "MAGIC_KINGDOM", "EPCOT", "HOLLYWOOD_STUDIOS", "ANIMAL_KINGDOM", "DISNEYLAND", "CALIFORNIA_ADVENTURE_PARK", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Park {
        MAGIC_KINGDOM,
        EPCOT,
        HOLLYWOOD_STUDIOS,
        ANIMAL_KINGDOM,
        DISNEYLAND,
        CALIFORNIA_ADVENTURE_PARK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Park> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningParty(@NotNull String str, @NotNull Park park, @NotNull List<String> list, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(list, "guestIds");
        Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
        this.id = str;
        this.park = park;
        this.guestIds = list;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningParty copy$default(PlanningParty planningParty, String str, Park park, List list, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningParty.id;
        }
        if ((i & 2) != 0) {
            park = planningParty.park;
        }
        if ((i & 4) != 0) {
            list = planningParty.guestIds;
        }
        if ((i & 8) != 0) {
            localDateTime = planningParty.startDateTime;
        }
        if ((i & 16) != 0) {
            localDateTime2 = planningParty.endDateTime;
        }
        LocalDateTime localDateTime3 = localDateTime2;
        List list2 = list;
        return planningParty.copy(str, park, list2, localDateTime, localDateTime3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Park getPark() {
        return this.park;
    }

    @NotNull
    public final List<String> component3() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final PlanningParty copy(@NotNull String id, @NotNull Park park, @NotNull List<String> guestIds, @NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        return new PlanningParty(id, park, guestIds, startDateTime, endDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningParty)) {
            return false;
        }
        PlanningParty planningParty = (PlanningParty) other;
        return Intrinsics.areEqual(this.id, planningParty.id) && this.park == planningParty.park && Intrinsics.areEqual(this.guestIds, planningParty.guestIds) && Intrinsics.areEqual(this.startDateTime, planningParty.startDateTime) && Intrinsics.areEqual(this.endDateTime, planningParty.endDateTime);
    }

    @NotNull
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Park getPark() {
        return this.park;
    }

    @NotNull
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.park.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningParty(id=" + this.id + ", park=" + this.park + ", guestIds=" + this.guestIds + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
    }
}
