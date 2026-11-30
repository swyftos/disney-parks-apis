package com.disney.wdpro.ma.orion.services.ea.models.response;

import com.disney.wdpro.support.dialog.p;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003Jo\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryItem;", "", "endTime", "", "startTime", "id", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryItem$Type;", "endDateTime", "Ljava/time/LocalDateTime;", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "facilityId", "startDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryItem$Type;Ljava/time/LocalDateTime;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getEndTime", "()Ljava/lang/String;", "getStartTime", "getId", "getType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryItem$Type;", "getEndDateTime", "()Ljava/time/LocalDateTime;", "getGuests", "()Ljava/util/List;", "getFacilityId", "getStartDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningItineraryItem {

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final String endTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final String id;

    @Nullable
    private final LocalDateTime startDateTime;

    @Nullable
    private final String startTime;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningItineraryItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "EXISTING_ITEM", "OFFER_ITEM", "EVENT_ITEM", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        EXISTING_ITEM,
        OFFER_ITEM,
        EVENT_ITEM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningItineraryItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Type type, @Nullable LocalDateTime localDateTime, @Nullable List<Guest> list, @Nullable String str4, @Nullable LocalDateTime localDateTime2) {
        this.endTime = str;
        this.startTime = str2;
        this.id = str3;
        this.type = type;
        this.endDateTime = localDateTime;
        this.guests = list;
        this.facilityId = str4;
        this.startDateTime = localDateTime2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningItineraryItem copy$default(PlanningItineraryItem planningItineraryItem, String str, String str2, String str3, Type type, LocalDateTime localDateTime, List list, String str4, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningItineraryItem.endTime;
        }
        if ((i & 2) != 0) {
            str2 = planningItineraryItem.startTime;
        }
        if ((i & 4) != 0) {
            str3 = planningItineraryItem.id;
        }
        if ((i & 8) != 0) {
            type = planningItineraryItem.type;
        }
        if ((i & 16) != 0) {
            localDateTime = planningItineraryItem.endDateTime;
        }
        if ((i & 32) != 0) {
            list = planningItineraryItem.guests;
        }
        if ((i & 64) != 0) {
            str4 = planningItineraryItem.facilityId;
        }
        if ((i & 128) != 0) {
            localDateTime2 = planningItineraryItem.startDateTime;
        }
        String str5 = str4;
        LocalDateTime localDateTime3 = localDateTime2;
        LocalDateTime localDateTime4 = localDateTime;
        List list2 = list;
        return planningItineraryItem.copy(str, str2, str3, type, localDateTime4, list2, str5, localDateTime3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final List<Guest> component6() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final PlanningItineraryItem copy(@Nullable String endTime, @Nullable String startTime, @Nullable String id, @Nullable Type type, @Nullable LocalDateTime endDateTime, @Nullable List<Guest> guests, @Nullable String facilityId, @Nullable LocalDateTime startDateTime) {
        return new PlanningItineraryItem(endTime, startTime, id, type, endDateTime, guests, facilityId, startDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningItineraryItem)) {
            return false;
        }
        PlanningItineraryItem planningItineraryItem = (PlanningItineraryItem) other;
        return Intrinsics.areEqual(this.endTime, planningItineraryItem.endTime) && Intrinsics.areEqual(this.startTime, planningItineraryItem.startTime) && Intrinsics.areEqual(this.id, planningItineraryItem.id) && this.type == planningItineraryItem.type && Intrinsics.areEqual(this.endDateTime, planningItineraryItem.endDateTime) && Intrinsics.areEqual(this.guests, planningItineraryItem.guests) && Intrinsics.areEqual(this.facilityId, planningItineraryItem.facilityId) && Intrinsics.areEqual(this.startDateTime, planningItineraryItem.startDateTime);
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.endTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Type type = this.type;
        int iHashCode4 = (iHashCode3 + (type == null ? 0 : type.hashCode())) * 31;
        LocalDateTime localDateTime = this.endDateTime;
        int iHashCode5 = (iHashCode4 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        List<Guest> list = this.guests;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.facilityId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.startDateTime;
        return iHashCode7 + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningItineraryItem(endTime=" + this.endTime + ", startTime=" + this.startTime + ", id=" + this.id + ", type=" + this.type + ", endDateTime=" + this.endDateTime + ", guests=" + this.guests + ", facilityId=" + this.facilityId + ", startDateTime=" + this.startDateTime + ")";
    }
}
