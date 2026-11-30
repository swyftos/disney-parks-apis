package com.disney.wdpro.ma.orion.services.ea.models.response;

import com.disney.wdpro.support.dialog.p;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Plan;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Plan$Type;", "name", "facilityId", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/Plan$Type;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/Plan$Type;", "getName", "getFacilityId", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Plan {

    @Nullable
    private final LocalDateTime endDateTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final LocalDateTime startDateTime;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/Plan$Type;", "", "<init>", "(Ljava/lang/String;I)V", "DINE", "ACTIVITY", "NON_BOOKABLE", "GUEST_NOTE", "INDIVIDUAL", "FLEX", "VQ", "MOBILE_ORDER", "OTHER", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        DINE,
        ACTIVITY,
        NON_BOOKABLE,
        GUEST_NOTE,
        INDIVIDUAL,
        FLEX,
        VQ,
        MOBILE_ORDER,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public Plan(@Nullable String str, @Nullable Type type, @Nullable String str2, @Nullable String str3, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2) {
        this.id = str;
        this.type = type;
        this.name = str2;
        this.facilityId = str3;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
    }

    public static /* synthetic */ Plan copy$default(Plan plan, String str, Type type, String str2, String str3, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = plan.id;
        }
        if ((i & 2) != 0) {
            type = plan.type;
        }
        if ((i & 4) != 0) {
            str2 = plan.name;
        }
        if ((i & 8) != 0) {
            str3 = plan.facilityId;
        }
        if ((i & 16) != 0) {
            localDateTime = plan.startDateTime;
        }
        if ((i & 32) != 0) {
            localDateTime2 = plan.endDateTime;
        }
        LocalDateTime localDateTime3 = localDateTime;
        LocalDateTime localDateTime4 = localDateTime2;
        return plan.copy(str, type, str2, str3, localDateTime3, localDateTime4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final Plan copy(@Nullable String id, @Nullable Type type, @Nullable String name, @Nullable String facilityId, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime) {
        return new Plan(id, type, name, facilityId, startDateTime, endDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Plan)) {
            return false;
        }
        Plan plan = (Plan) other;
        return Intrinsics.areEqual(this.id, plan.id) && this.type == plan.type && Intrinsics.areEqual(this.name, plan.name) && Intrinsics.areEqual(this.facilityId, plan.facilityId) && Intrinsics.areEqual(this.startDateTime, plan.startDateTime) && Intrinsics.areEqual(this.endDateTime, plan.endDateTime);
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
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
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
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facilityId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode5 = (iHashCode4 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        return iHashCode5 + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Plan(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", facilityId=" + this.facilityId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
    }
}
