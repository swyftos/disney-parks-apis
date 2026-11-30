package com.disney.wdpro.opp.dine.mvvm.home.data.db.entities;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBArrivalWindow;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startDateTime", "endDateTime", "earlyGracePeriod", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "lateGracePeriod", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getEarlyGracePeriod", "()I", "getLateGracePeriod", "component1", "component2", "component3", "component4", "component5", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DBArrivalWindow {
    public static final int $stable = 0;
    private final int earlyGracePeriod;

    @NotNull
    private final String endDateTime;

    @NotNull
    private final String id;
    private final int lateGracePeriod;

    @NotNull
    private final String startDateTime;

    public DBArrivalWindow(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "startDateTime");
        Intrinsics.checkNotNullParameter(str3, "endDateTime");
        this.id = str;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.earlyGracePeriod = i;
        this.lateGracePeriod = i2;
    }

    public static /* synthetic */ DBArrivalWindow copy$default(DBArrivalWindow dBArrivalWindow, String str, String str2, String str3, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = dBArrivalWindow.id;
        }
        if ((i3 & 2) != 0) {
            str2 = dBArrivalWindow.startDateTime;
        }
        if ((i3 & 4) != 0) {
            str3 = dBArrivalWindow.endDateTime;
        }
        if ((i3 & 8) != 0) {
            i = dBArrivalWindow.earlyGracePeriod;
        }
        if ((i3 & 16) != 0) {
            i2 = dBArrivalWindow.lateGracePeriod;
        }
        int i4 = i2;
        String str4 = str3;
        return dBArrivalWindow.copy(str, str2, str4, i, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @NotNull
    public final DBArrivalWindow copy(@NotNull String id, @NotNull String startDateTime, @NotNull String endDateTime, int earlyGracePeriod, int lateGracePeriod) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        return new DBArrivalWindow(id, startDateTime, endDateTime, earlyGracePeriod, lateGracePeriod);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBArrivalWindow)) {
            return false;
        }
        DBArrivalWindow dBArrivalWindow = (DBArrivalWindow) other;
        return Intrinsics.areEqual(this.id, dBArrivalWindow.id) && Intrinsics.areEqual(this.startDateTime, dBArrivalWindow.startDateTime) && Intrinsics.areEqual(this.endDateTime, dBArrivalWindow.endDateTime) && this.earlyGracePeriod == dBArrivalWindow.earlyGracePeriod && this.lateGracePeriod == dBArrivalWindow.lateGracePeriod;
    }

    public final int getEarlyGracePeriod() {
        return this.earlyGracePeriod;
    }

    @NotNull
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getLateGracePeriod() {
        return this.lateGracePeriod;
    }

    @NotNull
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode()) * 31) + Integer.hashCode(this.earlyGracePeriod)) * 31) + Integer.hashCode(this.lateGracePeriod);
    }

    @NotNull
    public String toString() {
        return "DBArrivalWindow(id=" + this.id + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", earlyGracePeriod=" + this.earlyGracePeriod + ", lateGracePeriod=" + this.lateGracePeriod + ")";
    }
}
