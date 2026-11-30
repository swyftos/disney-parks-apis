package com.disney.wdpro.ma.orion.domain.repositories.availability.model;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTime;", "", "time", "Ljava/time/LocalTime;", "displayTime", "", "isSelected", "", "<init>", "(Ljava/time/LocalTime;Ljava/lang/String;Z)V", "getTime", "()Ljava/time/LocalTime;", "getDisplayTime", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionAvailableTime {

    @NotNull
    private final String displayTime;
    private final boolean isSelected;

    @NotNull
    private final LocalTime time;

    public OrionAvailableTime(@NotNull LocalTime localTime, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(localTime, "time");
        Intrinsics.checkNotNullParameter(str, "displayTime");
        this.time = localTime;
        this.displayTime = str;
        this.isSelected = z;
    }

    public static /* synthetic */ OrionAvailableTime copy$default(OrionAvailableTime orionAvailableTime, LocalTime localTime, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = orionAvailableTime.time;
        }
        if ((i & 2) != 0) {
            str = orionAvailableTime.displayTime;
        }
        if ((i & 4) != 0) {
            z = orionAvailableTime.isSelected;
        }
        return orionAvailableTime.copy(localTime, str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getTime() {
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayTime() {
        return this.displayTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    public final OrionAvailableTime copy(@NotNull LocalTime time, @NotNull String displayTime, boolean isSelected) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(displayTime, "displayTime");
        return new OrionAvailableTime(time, displayTime, isSelected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionAvailableTime)) {
            return false;
        }
        OrionAvailableTime orionAvailableTime = (OrionAvailableTime) other;
        return Intrinsics.areEqual(this.time, orionAvailableTime.time) && Intrinsics.areEqual(this.displayTime, orionAvailableTime.displayTime) && this.isSelected == orionAvailableTime.isSelected;
    }

    @NotNull
    public final String getDisplayTime() {
        return this.displayTime;
    }

    @NotNull
    public final LocalTime getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((this.time.hashCode() * 31) + this.displayTime.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "OrionAvailableTime(time=" + this.time + ", displayTime=" + this.displayTime + ", isSelected=" + this.isSelected + ")";
    }

    public /* synthetic */ OrionAvailableTime(LocalTime localTime, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(localTime, str, (i & 4) != 0 ? false : z);
    }
}
