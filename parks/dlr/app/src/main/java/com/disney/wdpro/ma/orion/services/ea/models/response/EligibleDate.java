package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDate;", "", "dateTime", "Ljava/time/LocalDateTime;", "available", "", "selected", "<init>", "(Ljava/time/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDateTime", "()Ljava/time/LocalDateTime;", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSelected", "component1", "component2", "component3", "copy", "(Ljava/time/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDate;", "equals", "other", "hashCode", "", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EligibleDate {

    @Nullable
    private final Boolean available;

    @Nullable
    private final LocalDateTime dateTime;

    @Nullable
    private final Boolean selected;

    public EligibleDate(@Nullable LocalDateTime localDateTime, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.dateTime = localDateTime;
        this.available = bool;
        this.selected = bool2;
    }

    public static /* synthetic */ EligibleDate copy$default(EligibleDate eligibleDate, LocalDateTime localDateTime, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = eligibleDate.dateTime;
        }
        if ((i & 2) != 0) {
            bool = eligibleDate.available;
        }
        if ((i & 4) != 0) {
            bool2 = eligibleDate.selected;
        }
        return eligibleDate.copy(localDateTime, bool, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final EligibleDate copy(@Nullable LocalDateTime dateTime, @Nullable Boolean available, @Nullable Boolean selected) {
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
        return Intrinsics.areEqual(this.dateTime, eligibleDate.dateTime) && Intrinsics.areEqual(this.available, eligibleDate.available) && Intrinsics.areEqual(this.selected, eligibleDate.selected);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    public final Boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        LocalDateTime localDateTime = this.dateTime;
        int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
        Boolean bool = this.available;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.selected;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EligibleDate(dateTime=" + this.dateTime + ", available=" + this.available + ", selected=" + this.selected + ")";
    }
}
