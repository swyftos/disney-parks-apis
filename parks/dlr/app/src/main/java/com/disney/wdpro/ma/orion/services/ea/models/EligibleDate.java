package com.disney.wdpro.ma.orion.services.ea.models;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/EligibleDate;", "", "dateTime", "Ljava/time/LocalDateTime;", "available", "", "selected", "<init>", "(Ljava/time/LocalDateTime;ZZ)V", "getDateTime", "()Ljava/time/LocalDateTime;", "getAvailable", "()Z", "getSelected", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EligibleDate {
    private final boolean available;

    @NotNull
    private final LocalDateTime dateTime;
    private final boolean selected;

    public EligibleDate(@NotNull LocalDateTime localDateTime, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(localDateTime, "dateTime");
        this.dateTime = localDateTime;
        this.available = z;
        this.selected = z2;
    }

    public static /* synthetic */ EligibleDate copy$default(EligibleDate eligibleDate, LocalDateTime localDateTime, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = eligibleDate.dateTime;
        }
        if ((i & 2) != 0) {
            z = eligibleDate.available;
        }
        if ((i & 4) != 0) {
            z2 = eligibleDate.selected;
        }
        return eligibleDate.copy(localDateTime, z, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final EligibleDate copy(@NotNull LocalDateTime dateTime, boolean available, boolean selected) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return new EligibleDate(dateTime, available, selected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EligibleDate)) {
            return false;
        }
        EligibleDate eligibleDate = (EligibleDate) other;
        return Intrinsics.areEqual(this.dateTime, eligibleDate.dateTime) && this.available == eligibleDate.available && this.selected == eligibleDate.selected;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return (((this.dateTime.hashCode() * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.selected);
    }

    @NotNull
    public String toString() {
        return "EligibleDate(dateTime=" + this.dateTime + ", available=" + this.available + ", selected=" + this.selected + ")";
    }
}
