package com.disney.wdpro.ma.orion.services.models.response;

import com.disney.wdpro.support.dialog.p;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\"#B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/Plan;", "", "facilityId", "", "facilityType", "Lcom/disney/wdpro/ma/orion/services/models/response/Plan$FacilityType;", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/models/response/Plan$Type;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/response/Plan$FacilityType;Lcom/disney/wdpro/ma/orion/services/models/response/Plan$Type;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getFacilityId", "()Ljava/lang/String;", "getFacilityType", "()Lcom/disney/wdpro/ma/orion/services/models/response/Plan$FacilityType;", "getType", "()Lcom/disney/wdpro/ma/orion/services/models/response/Plan$Type;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "FacilityType", "Type", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Plan {

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final FacilityType facilityType;

    @Nullable
    private final LocalDateTime startDateTime;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/Plan$FacilityType;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "RESTAURANT", "OTHER", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FacilityType {
        ATTRACTION,
        ENTERTAINMENT,
        RESTAURANT,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FacilityType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/Plan$Type;", "", "<init>", "(Ljava/lang/String;I)V", "DINE", "ACTIVITY", "NON_BOOKABLE", "GUEST_NOTE", "EA", "VQ", "MOBILE_ORDER", "OTHER", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        DINE,
        ACTIVITY,
        NON_BOOKABLE,
        GUEST_NOTE,
        EA,
        VQ,
        MOBILE_ORDER,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public Plan(@Nullable String str, @Nullable FacilityType facilityType, @Nullable Type type, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2) {
        this.facilityId = str;
        this.facilityType = facilityType;
        this.type = type;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
    }

    public static /* synthetic */ Plan copy$default(Plan plan, String str, FacilityType facilityType, Type type, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = plan.facilityId;
        }
        if ((i & 2) != 0) {
            facilityType = plan.facilityType;
        }
        if ((i & 4) != 0) {
            type = plan.type;
        }
        if ((i & 8) != 0) {
            localDateTime = plan.startDateTime;
        }
        if ((i & 16) != 0) {
            localDateTime2 = plan.endDateTime;
        }
        LocalDateTime localDateTime3 = localDateTime2;
        Type type2 = type;
        return plan.copy(str, facilityType, type2, localDateTime, localDateTime3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FacilityType getFacilityType() {
        return this.facilityType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final Plan copy(@Nullable String facilityId, @Nullable FacilityType facilityType, @Nullable Type type, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime) {
        return new Plan(facilityId, facilityType, type, startDateTime, endDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Plan)) {
            return false;
        }
        Plan plan = (Plan) other;
        return Intrinsics.areEqual(this.facilityId, plan.facilityId) && this.facilityType == plan.facilityType && this.type == plan.type && Intrinsics.areEqual(this.startDateTime, plan.startDateTime) && Intrinsics.areEqual(this.endDateTime, plan.endDateTime);
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final FacilityType getFacilityType() {
        return this.facilityType;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FacilityType facilityType = this.facilityType;
        int iHashCode2 = (iHashCode + (facilityType == null ? 0 : facilityType.hashCode())) * 31;
        Type type = this.type;
        int iHashCode3 = (iHashCode2 + (type == null ? 0 : type.hashCode())) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        return iHashCode4 + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Plan(facilityId=" + this.facilityId + ", facilityType=" + this.facilityType + ", type=" + this.type + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
    }
}
