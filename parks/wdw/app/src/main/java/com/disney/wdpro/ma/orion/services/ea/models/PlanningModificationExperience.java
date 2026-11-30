package com.disney.wdpro.ma.orion.services.ea.models;

import com.disney.wdpro.support.dialog.p;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u000267Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u008b\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001J\u0013\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001b¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Type;", "additionalShowTimes", "", "Ljava/time/LocalTime;", "displayAdditionalShowTimes", "standby", "Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceStandby;", "flex", "Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceFlexProduct;", "available", "", "isMustDo", "reason", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Reason;", "guestsBooked", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Type;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceStandby;Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceFlexProduct;ZZLcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Reason;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Type;", "getAdditionalShowTimes", "()Ljava/util/List;", "getDisplayAdditionalShowTimes", "getStandby", "()Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceStandby;", "getFlex", "()Lcom/disney/wdpro/ma/orion/services/ea/models/ExperienceFlexProduct;", "getAvailable", "()Z", "getReason", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Reason;", "getGuestsBooked", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "Type", "Reason", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModificationExperience {

    @Nullable
    private final List<LocalTime> additionalShowTimes;
    private final boolean available;

    @Nullable
    private final List<String> displayAdditionalShowTimes;

    @Nullable
    private final ExperienceFlexProduct flex;

    @Nullable
    private final List<String> guestsBooked;

    @NotNull
    private final String id;
    private final boolean isMustDo;

    @Nullable
    private final Reason reason;

    @Nullable
    private final ExperienceStandby standby;

    @NotNull
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSED", "REFURBISHMENT", "NO_OPERATING_STATUS", "SCHEDULE_UNAVAILABLE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Reason {
        CLOSED,
        REFURBISHMENT,
        NO_OPERATING_STATUS,
        SCHEDULE_UNAVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningModificationExperience$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "RESTAURANT", "PARK", "OTHER", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT,
        RESTAURANT,
        PARK,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModificationExperience(@NotNull String str, @NotNull Type type, @Nullable List<LocalTime> list, @Nullable List<String> list2, @Nullable ExperienceStandby experienceStandby, @Nullable ExperienceFlexProduct experienceFlexProduct, boolean z, boolean z2, @Nullable Reason reason, @Nullable List<String> list3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        this.id = str;
        this.type = type;
        this.additionalShowTimes = list;
        this.displayAdditionalShowTimes = list2;
        this.standby = experienceStandby;
        this.flex = experienceFlexProduct;
        this.available = z;
        this.isMustDo = z2;
        this.reason = reason;
        this.guestsBooked = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModificationExperience copy$default(PlanningModificationExperience planningModificationExperience, String str, Type type, List list, List list2, ExperienceStandby experienceStandby, ExperienceFlexProduct experienceFlexProduct, boolean z, boolean z2, Reason reason, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningModificationExperience.id;
        }
        if ((i & 2) != 0) {
            type = planningModificationExperience.type;
        }
        if ((i & 4) != 0) {
            list = planningModificationExperience.additionalShowTimes;
        }
        if ((i & 8) != 0) {
            list2 = planningModificationExperience.displayAdditionalShowTimes;
        }
        if ((i & 16) != 0) {
            experienceStandby = planningModificationExperience.standby;
        }
        if ((i & 32) != 0) {
            experienceFlexProduct = planningModificationExperience.flex;
        }
        if ((i & 64) != 0) {
            z = planningModificationExperience.available;
        }
        if ((i & 128) != 0) {
            z2 = planningModificationExperience.isMustDo;
        }
        if ((i & 256) != 0) {
            reason = planningModificationExperience.reason;
        }
        if ((i & 512) != 0) {
            list3 = planningModificationExperience.guestsBooked;
        }
        Reason reason2 = reason;
        List list4 = list3;
        boolean z3 = z;
        boolean z4 = z2;
        ExperienceStandby experienceStandby2 = experienceStandby;
        ExperienceFlexProduct experienceFlexProduct2 = experienceFlexProduct;
        return planningModificationExperience.copy(str, type, list, list2, experienceStandby2, experienceFlexProduct2, z3, z4, reason2, list4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<String> component10() {
        return this.guestsBooked;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final List<LocalTime> component3() {
        return this.additionalShowTimes;
    }

    @Nullable
    public final List<String> component4() {
        return this.displayAdditionalShowTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ExperienceStandby getStandby() {
        return this.standby;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ExperienceFlexProduct getFlex() {
        return this.flex;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsMustDo() {
        return this.isMustDo;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    @NotNull
    public final PlanningModificationExperience copy(@NotNull String id, @NotNull Type type, @Nullable List<LocalTime> additionalShowTimes, @Nullable List<String> displayAdditionalShowTimes, @Nullable ExperienceStandby standby, @Nullable ExperienceFlexProduct flex, boolean available, boolean isMustDo, @Nullable Reason reason, @Nullable List<String> guestsBooked) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        return new PlanningModificationExperience(id, type, additionalShowTimes, displayAdditionalShowTimes, standby, flex, available, isMustDo, reason, guestsBooked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModificationExperience)) {
            return false;
        }
        PlanningModificationExperience planningModificationExperience = (PlanningModificationExperience) other;
        return Intrinsics.areEqual(this.id, planningModificationExperience.id) && this.type == planningModificationExperience.type && Intrinsics.areEqual(this.additionalShowTimes, planningModificationExperience.additionalShowTimes) && Intrinsics.areEqual(this.displayAdditionalShowTimes, planningModificationExperience.displayAdditionalShowTimes) && Intrinsics.areEqual(this.standby, planningModificationExperience.standby) && Intrinsics.areEqual(this.flex, planningModificationExperience.flex) && this.available == planningModificationExperience.available && this.isMustDo == planningModificationExperience.isMustDo && this.reason == planningModificationExperience.reason && Intrinsics.areEqual(this.guestsBooked, planningModificationExperience.guestsBooked);
    }

    @Nullable
    public final List<LocalTime> getAdditionalShowTimes() {
        return this.additionalShowTimes;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final List<String> getDisplayAdditionalShowTimes() {
        return this.displayAdditionalShowTimes;
    }

    @Nullable
    public final ExperienceFlexProduct getFlex() {
        return this.flex;
    }

    @Nullable
    public final List<String> getGuestsBooked() {
        return this.guestsBooked;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Reason getReason() {
        return this.reason;
    }

    @Nullable
    public final ExperienceStandby getStandby() {
        return this.standby;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
        List<LocalTime> list = this.additionalShowTimes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.displayAdditionalShowTimes;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ExperienceStandby experienceStandby = this.standby;
        int iHashCode4 = (iHashCode3 + (experienceStandby == null ? 0 : experienceStandby.hashCode())) * 31;
        ExperienceFlexProduct experienceFlexProduct = this.flex;
        int iHashCode5 = (((((iHashCode4 + (experienceFlexProduct == null ? 0 : experienceFlexProduct.hashCode())) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.isMustDo)) * 31;
        Reason reason = this.reason;
        int iHashCode6 = (iHashCode5 + (reason == null ? 0 : reason.hashCode())) * 31;
        List<String> list3 = this.guestsBooked;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public final boolean isMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public String toString() {
        return "PlanningModificationExperience(id=" + this.id + ", type=" + this.type + ", additionalShowTimes=" + this.additionalShowTimes + ", displayAdditionalShowTimes=" + this.displayAdditionalShowTimes + ", standby=" + this.standby + ", flex=" + this.flex + ", available=" + this.available + ", isMustDo=" + this.isMustDo + ", reason=" + this.reason + ", guestsBooked=" + this.guestsBooked + ")";
    }
}
