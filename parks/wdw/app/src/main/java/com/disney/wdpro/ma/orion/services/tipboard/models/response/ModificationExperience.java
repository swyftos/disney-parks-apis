package com.disney.wdpro.ma.orion.services.tipboard.models.response;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u000234Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010+\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jz\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Type;", "additionalShowTimes", "", "Ljava/time/LocalTime;", "displayAdditionalShowTimes", "standby", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;", "flex", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceFlexProduct;", "available", "", "reason", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Reason;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Type;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceFlexProduct;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Reason;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Type;", "getAdditionalShowTimes", "()Ljava/util/List;", "getDisplayAdditionalShowTimes", "getStandby", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;", "getFlex", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceFlexProduct;", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReason", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Reason;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Type;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceStandby;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceFlexProduct;Ljava/lang/Boolean;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Reason;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience;", "equals", "other", "hashCode", "", "toString", "Type", "Reason", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModificationExperience {

    @Nullable
    private final List<LocalTime> additionalShowTimes;

    @Nullable
    private final Boolean available;

    @Nullable
    private final List<String> displayAdditionalShowTimes;

    @Nullable
    private final ExperienceFlexProduct flex;

    @Nullable
    private final String id;

    @Nullable
    private final Reason reason;

    @Nullable
    private final ExperienceStandby standby;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSED", "REFURBISHMENT", "NO_OPERATING_STATUS", "SCHEDULE_UNAVAILABLE", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperience$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "RESTAURANT", "PARK", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public ModificationExperience(@Nullable String str, @Nullable Type type, @Nullable List<LocalTime> list, @Nullable List<String> list2, @Nullable ExperienceStandby experienceStandby, @Nullable ExperienceFlexProduct experienceFlexProduct, @Nullable Boolean bool, @Nullable Reason reason) {
        this.id = str;
        this.type = type;
        this.additionalShowTimes = list;
        this.displayAdditionalShowTimes = list2;
        this.standby = experienceStandby;
        this.flex = experienceFlexProduct;
        this.available = bool;
        this.reason = reason;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModificationExperience copy$default(ModificationExperience modificationExperience, String str, Type type, List list, List list2, ExperienceStandby experienceStandby, ExperienceFlexProduct experienceFlexProduct, Boolean bool, Reason reason, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modificationExperience.id;
        }
        if ((i & 2) != 0) {
            type = modificationExperience.type;
        }
        if ((i & 4) != 0) {
            list = modificationExperience.additionalShowTimes;
        }
        if ((i & 8) != 0) {
            list2 = modificationExperience.displayAdditionalShowTimes;
        }
        if ((i & 16) != 0) {
            experienceStandby = modificationExperience.standby;
        }
        if ((i & 32) != 0) {
            experienceFlexProduct = modificationExperience.flex;
        }
        if ((i & 64) != 0) {
            bool = modificationExperience.available;
        }
        if ((i & 128) != 0) {
            reason = modificationExperience.reason;
        }
        Boolean bool2 = bool;
        Reason reason2 = reason;
        ExperienceStandby experienceStandby2 = experienceStandby;
        ExperienceFlexProduct experienceFlexProduct2 = experienceFlexProduct;
        return modificationExperience.copy(str, type, list, list2, experienceStandby2, experienceFlexProduct2, bool2, reason2);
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

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    @NotNull
    public final ModificationExperience copy(@Nullable String id, @Nullable Type type, @Nullable List<LocalTime> additionalShowTimes, @Nullable List<String> displayAdditionalShowTimes, @Nullable ExperienceStandby standby, @Nullable ExperienceFlexProduct flex, @Nullable Boolean available, @Nullable Reason reason) {
        return new ModificationExperience(id, type, additionalShowTimes, displayAdditionalShowTimes, standby, flex, available, reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModificationExperience)) {
            return false;
        }
        ModificationExperience modificationExperience = (ModificationExperience) other;
        return Intrinsics.areEqual(this.id, modificationExperience.id) && this.type == modificationExperience.type && Intrinsics.areEqual(this.additionalShowTimes, modificationExperience.additionalShowTimes) && Intrinsics.areEqual(this.displayAdditionalShowTimes, modificationExperience.displayAdditionalShowTimes) && Intrinsics.areEqual(this.standby, modificationExperience.standby) && Intrinsics.areEqual(this.flex, modificationExperience.flex) && Intrinsics.areEqual(this.available, modificationExperience.available) && this.reason == modificationExperience.reason;
    }

    @Nullable
    public final List<LocalTime> getAdditionalShowTimes() {
        return this.additionalShowTimes;
    }

    @Nullable
    public final Boolean getAvailable() {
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

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        List<LocalTime> list = this.additionalShowTimes;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.displayAdditionalShowTimes;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ExperienceStandby experienceStandby = this.standby;
        int iHashCode5 = (iHashCode4 + (experienceStandby == null ? 0 : experienceStandby.hashCode())) * 31;
        ExperienceFlexProduct experienceFlexProduct = this.flex;
        int iHashCode6 = (iHashCode5 + (experienceFlexProduct == null ? 0 : experienceFlexProduct.hashCode())) * 31;
        Boolean bool = this.available;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Reason reason = this.reason;
        return iHashCode7 + (reason != null ? reason.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModificationExperience(id=" + this.id + ", type=" + this.type + ", additionalShowTimes=" + this.additionalShowTimes + ", displayAdditionalShowTimes=" + this.displayAdditionalShowTimes + ", standby=" + this.standby + ", flex=" + this.flex + ", available=" + this.available + ", reason=" + this.reason + ")";
    }
}
