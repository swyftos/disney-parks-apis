package com.disney.wdpro.ma.orion.services.models;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001*BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003JS\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/Experience;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/models/Experience$Type;", "showTimes", "", "Ljava/time/LocalTime;", "standby", "Lcom/disney/wdpro/ma/orion/services/models/ExperienceStandby;", "virtualQueue", "Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue;", "expeditedAccess", "Lcom/disney/wdpro/ma/orion/services/models/ExperienceExpeditedAccess;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/Experience$Type;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/models/ExperienceStandby;Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue;Lcom/disney/wdpro/ma/orion/services/models/ExperienceExpeditedAccess;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/models/Experience$Type;", "getShowTimes", "()Ljava/util/List;", "getStandby", "()Lcom/disney/wdpro/ma/orion/services/models/ExperienceStandby;", "getVirtualQueue", "()Lcom/disney/wdpro/ma/orion/services/models/ExperienceVirtualQueue;", "getExpeditedAccess", "()Lcom/disney/wdpro/ma/orion/services/models/ExperienceExpeditedAccess;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Experience {

    @Nullable
    private final ExperienceExpeditedAccess expeditedAccess;

    @NotNull
    private final String id;

    @Nullable
    private final List<LocalTime> showTimes;

    @Nullable
    private final ExperienceStandby standby;

    @NotNull
    private final Type type;

    @Nullable
    private final ExperienceVirtualQueue virtualQueue;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/Experience$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "NOT_FOUND", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT,
        NOT_FOUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public Experience(@NotNull String str, @NotNull Type type, @Nullable List<LocalTime> list, @Nullable ExperienceStandby experienceStandby, @Nullable ExperienceVirtualQueue experienceVirtualQueue, @Nullable ExperienceExpeditedAccess experienceExpeditedAccess) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        this.id = str;
        this.type = type;
        this.showTimes = list;
        this.standby = experienceStandby;
        this.virtualQueue = experienceVirtualQueue;
        this.expeditedAccess = experienceExpeditedAccess;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Experience copy$default(Experience experience, String str, Type type, List list, ExperienceStandby experienceStandby, ExperienceVirtualQueue experienceVirtualQueue, ExperienceExpeditedAccess experienceExpeditedAccess, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experience.id;
        }
        if ((i & 2) != 0) {
            type = experience.type;
        }
        if ((i & 4) != 0) {
            list = experience.showTimes;
        }
        if ((i & 8) != 0) {
            experienceStandby = experience.standby;
        }
        if ((i & 16) != 0) {
            experienceVirtualQueue = experience.virtualQueue;
        }
        if ((i & 32) != 0) {
            experienceExpeditedAccess = experience.expeditedAccess;
        }
        ExperienceVirtualQueue experienceVirtualQueue2 = experienceVirtualQueue;
        ExperienceExpeditedAccess experienceExpeditedAccess2 = experienceExpeditedAccess;
        return experience.copy(str, type, list, experienceStandby, experienceVirtualQueue2, experienceExpeditedAccess2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final List<LocalTime> component3() {
        return this.showTimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExperienceStandby getStandby() {
        return this.standby;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ExperienceVirtualQueue getVirtualQueue() {
        return this.virtualQueue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ExperienceExpeditedAccess getExpeditedAccess() {
        return this.expeditedAccess;
    }

    @NotNull
    public final Experience copy(@NotNull String id, @NotNull Type type, @Nullable List<LocalTime> showTimes, @Nullable ExperienceStandby standby, @Nullable ExperienceVirtualQueue virtualQueue, @Nullable ExperienceExpeditedAccess expeditedAccess) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        return new Experience(id, type, showTimes, standby, virtualQueue, expeditedAccess);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.areEqual(this.id, experience.id) && this.type == experience.type && Intrinsics.areEqual(this.showTimes, experience.showTimes) && Intrinsics.areEqual(this.standby, experience.standby) && Intrinsics.areEqual(this.virtualQueue, experience.virtualQueue) && Intrinsics.areEqual(this.expeditedAccess, experience.expeditedAccess);
    }

    @Nullable
    public final ExperienceExpeditedAccess getExpeditedAccess() {
        return this.expeditedAccess;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<LocalTime> getShowTimes() {
        return this.showTimes;
    }

    @Nullable
    public final ExperienceStandby getStandby() {
        return this.standby;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final ExperienceVirtualQueue getVirtualQueue() {
        return this.virtualQueue;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
        List<LocalTime> list = this.showTimes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ExperienceStandby experienceStandby = this.standby;
        int iHashCode3 = (iHashCode2 + (experienceStandby == null ? 0 : experienceStandby.hashCode())) * 31;
        ExperienceVirtualQueue experienceVirtualQueue = this.virtualQueue;
        int iHashCode4 = (iHashCode3 + (experienceVirtualQueue == null ? 0 : experienceVirtualQueue.hashCode())) * 31;
        ExperienceExpeditedAccess experienceExpeditedAccess = this.expeditedAccess;
        return iHashCode4 + (experienceExpeditedAccess != null ? experienceExpeditedAccess.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Experience(id=" + this.id + ", type=" + this.type + ", showTimes=" + this.showTimes + ", standby=" + this.standby + ", virtualQueue=" + this.virtualQueue + ", expeditedAccess=" + this.expeditedAccess + ")";
    }
}
