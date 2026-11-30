package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningNextAvailableTime;", "", "startTime", "", "displayStartTime", "endTime", "displayEndTime", "origStartTime", "Ljava/time/LocalTime;", "origEndTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getStartTime", "()Ljava/lang/String;", "getDisplayStartTime", "getEndTime", "getDisplayEndTime", "getOrigStartTime", "()Ljava/time/LocalTime;", "getOrigEndTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionDiningNextAvailableTime {

    @NotNull
    private final String displayEndTime;

    @NotNull
    private final String displayStartTime;

    @NotNull
    private final String endTime;

    @NotNull
    private final LocalTime origEndTime;

    @NotNull
    private final LocalTime origStartTime;

    @NotNull
    private final String startTime;

    public OrionDiningNextAvailableTime(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull LocalTime localTime, @NotNull LocalTime localTime2) {
        Intrinsics.checkNotNullParameter(str, "startTime");
        Intrinsics.checkNotNullParameter(str2, "displayStartTime");
        Intrinsics.checkNotNullParameter(str3, "endTime");
        Intrinsics.checkNotNullParameter(str4, "displayEndTime");
        Intrinsics.checkNotNullParameter(localTime, "origStartTime");
        Intrinsics.checkNotNullParameter(localTime2, "origEndTime");
        this.startTime = str;
        this.displayStartTime = str2;
        this.endTime = str3;
        this.displayEndTime = str4;
        this.origStartTime = localTime;
        this.origEndTime = localTime2;
    }

    public static /* synthetic */ OrionDiningNextAvailableTime copy$default(OrionDiningNextAvailableTime orionDiningNextAvailableTime, String str, String str2, String str3, String str4, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionDiningNextAvailableTime.startTime;
        }
        if ((i & 2) != 0) {
            str2 = orionDiningNextAvailableTime.displayStartTime;
        }
        if ((i & 4) != 0) {
            str3 = orionDiningNextAvailableTime.endTime;
        }
        if ((i & 8) != 0) {
            str4 = orionDiningNextAvailableTime.displayEndTime;
        }
        if ((i & 16) != 0) {
            localTime = orionDiningNextAvailableTime.origStartTime;
        }
        if ((i & 32) != 0) {
            localTime2 = orionDiningNextAvailableTime.origEndTime;
        }
        LocalTime localTime3 = localTime;
        LocalTime localTime4 = localTime2;
        return orionDiningNextAvailableTime.copy(str, str2, str3, str4, localTime3, localTime4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getOrigStartTime() {
        return this.origStartTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getOrigEndTime() {
        return this.origEndTime;
    }

    @NotNull
    public final OrionDiningNextAvailableTime copy(@NotNull String startTime, @NotNull String displayStartTime, @NotNull String endTime, @NotNull String displayEndTime, @NotNull LocalTime origStartTime, @NotNull LocalTime origEndTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(displayStartTime, "displayStartTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(displayEndTime, "displayEndTime");
        Intrinsics.checkNotNullParameter(origStartTime, "origStartTime");
        Intrinsics.checkNotNullParameter(origEndTime, "origEndTime");
        return new OrionDiningNextAvailableTime(startTime, displayStartTime, endTime, displayEndTime, origStartTime, origEndTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionDiningNextAvailableTime)) {
            return false;
        }
        OrionDiningNextAvailableTime orionDiningNextAvailableTime = (OrionDiningNextAvailableTime) other;
        return Intrinsics.areEqual(this.startTime, orionDiningNextAvailableTime.startTime) && Intrinsics.areEqual(this.displayStartTime, orionDiningNextAvailableTime.displayStartTime) && Intrinsics.areEqual(this.endTime, orionDiningNextAvailableTime.endTime) && Intrinsics.areEqual(this.displayEndTime, orionDiningNextAvailableTime.displayEndTime) && Intrinsics.areEqual(this.origStartTime, orionDiningNextAvailableTime.origStartTime) && Intrinsics.areEqual(this.origEndTime, orionDiningNextAvailableTime.origEndTime);
    }

    @NotNull
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @NotNull
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @NotNull
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final LocalTime getOrigEndTime() {
        return this.origEndTime;
    }

    @NotNull
    public final LocalTime getOrigStartTime() {
        return this.origStartTime;
    }

    @NotNull
    public final String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((((((this.startTime.hashCode() * 31) + this.displayStartTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.displayEndTime.hashCode()) * 31) + this.origStartTime.hashCode()) * 31) + this.origEndTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionDiningNextAvailableTime(startTime=" + this.startTime + ", displayStartTime=" + this.displayStartTime + ", endTime=" + this.endTime + ", displayEndTime=" + this.displayEndTime + ", origStartTime=" + this.origStartTime + ", origEndTime=" + this.origEndTime + ")";
    }
}
