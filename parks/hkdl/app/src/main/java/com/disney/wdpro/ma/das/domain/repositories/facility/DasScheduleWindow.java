package com.disney.wdpro.ma.das.domain.repositories.facility;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasScheduleWindow;", "", "start", "Ljava/time/LocalDateTime;", "end", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStart", "()Ljava/time/LocalDateTime;", "getEnd", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasScheduleWindow {
    private final LocalDateTime end;
    private final LocalDateTime start;

    public DasScheduleWindow(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        Intrinsics.checkNotNullParameter(localDateTime, "start");
        Intrinsics.checkNotNullParameter(localDateTime2, "end");
        this.start = localDateTime;
        this.end = localDateTime2;
    }

    public static /* synthetic */ DasScheduleWindow copy$default(DasScheduleWindow dasScheduleWindow, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = dasScheduleWindow.start;
        }
        if ((i & 2) != 0) {
            localDateTime2 = dasScheduleWindow.end;
        }
        return dasScheduleWindow.copy(localDateTime, localDateTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getEnd() {
        return this.end;
    }

    public final DasScheduleWindow copy(LocalDateTime start, LocalDateTime end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return new DasScheduleWindow(start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasScheduleWindow)) {
            return false;
        }
        DasScheduleWindow dasScheduleWindow = (DasScheduleWindow) other;
        return Intrinsics.areEqual(this.start, dasScheduleWindow.start) && Intrinsics.areEqual(this.end, dasScheduleWindow.end);
    }

    public final LocalDateTime getEnd() {
        return this.end;
    }

    public final LocalDateTime getStart() {
        return this.start;
    }

    public int hashCode() {
        return (this.start.hashCode() * 31) + this.end.hashCode();
    }

    public String toString() {
        return "DasScheduleWindow(start=" + this.start + ", end=" + this.end + ")";
    }
}
