package com.disney.wdpro.ma.orion.services.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceStandby;", "", "available", "", "waitTime", "", "nextShowTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/time/LocalTime;)V", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNextShowTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/time/LocalTime;)Lcom/disney/wdpro/ma/orion/services/models/response/ExperienceStandby;", "equals", "other", "hashCode", "toString", "", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceStandby {

    @Nullable
    private final Boolean available;

    @Nullable
    private final LocalTime nextShowTime;

    @Nullable
    private final Integer waitTime;

    public ExperienceStandby(@Nullable Boolean bool, @Nullable Integer num, @Nullable LocalTime localTime) {
        this.available = bool;
        this.waitTime = num;
        this.nextShowTime = localTime;
    }

    public static /* synthetic */ ExperienceStandby copy$default(ExperienceStandby experienceStandby, Boolean bool, Integer num, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = experienceStandby.available;
        }
        if ((i & 2) != 0) {
            num = experienceStandby.waitTime;
        }
        if ((i & 4) != 0) {
            localTime = experienceStandby.nextShowTime;
        }
        return experienceStandby.copy(bool, num, localTime);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalTime getNextShowTime() {
        return this.nextShowTime;
    }

    @NotNull
    public final ExperienceStandby copy(@Nullable Boolean available, @Nullable Integer waitTime, @Nullable LocalTime nextShowTime) {
        return new ExperienceStandby(available, waitTime, nextShowTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceStandby)) {
            return false;
        }
        ExperienceStandby experienceStandby = (ExperienceStandby) other;
        return Intrinsics.areEqual(this.available, experienceStandby.available) && Intrinsics.areEqual(this.waitTime, experienceStandby.waitTime) && Intrinsics.areEqual(this.nextShowTime, experienceStandby.nextShowTime);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final LocalTime getNextShowTime() {
        return this.nextShowTime;
    }

    @Nullable
    public final Integer getWaitTime() {
        return this.waitTime;
    }

    public int hashCode() {
        Boolean bool = this.available;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.waitTime;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        LocalTime localTime = this.nextShowTime;
        return iHashCode2 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceStandby(available=" + this.available + ", waitTime=" + this.waitTime + ", nextShowTime=" + this.nextShowTime + ")";
    }
}
