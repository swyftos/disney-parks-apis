package com.disney.wdpro.opp.dine.mvvm.home.data.db.entities;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003JM\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindows;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "locationId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBArrivalWindow;", "type", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindowsType;", "updatedAt", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "media", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;", "<init>", "(ILjava/lang/String;Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindowsType;JLcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;)V", "getId", "()I", "getLocationId", "()Ljava/lang/String;", "getArrivalWindows", "()Ljava/util/List;", "getType", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindowsType;", "getUpdatedAt", "()J", "getMedia", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityMedia;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DBToggleArrivalWindows {
    public static final int $stable = 8;

    @NotNull
    private final List<DBArrivalWindow> arrivalWindows;
    private final int id;

    @NotNull
    private final String locationId;

    @Nullable
    private final DBAvailabilityMedia media;

    @NotNull
    private final DBToggleArrivalWindowsType type;
    private final long updatedAt;

    public DBToggleArrivalWindows(int i, @NotNull String str, @NotNull List<DBArrivalWindow> list, @NotNull DBToggleArrivalWindowsType dBToggleArrivalWindowsType, long j, @Nullable DBAvailabilityMedia dBAvailabilityMedia) {
        Intrinsics.checkNotNullParameter(str, "locationId");
        Intrinsics.checkNotNullParameter(list, "arrivalWindows");
        Intrinsics.checkNotNullParameter(dBToggleArrivalWindowsType, "type");
        this.id = i;
        this.locationId = str;
        this.arrivalWindows = list;
        this.type = dBToggleArrivalWindowsType;
        this.updatedAt = j;
        this.media = dBAvailabilityMedia;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DBToggleArrivalWindows copy$default(DBToggleArrivalWindows dBToggleArrivalWindows, int i, String str, List list, DBToggleArrivalWindowsType dBToggleArrivalWindowsType, long j, DBAvailabilityMedia dBAvailabilityMedia, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dBToggleArrivalWindows.id;
        }
        if ((i2 & 2) != 0) {
            str = dBToggleArrivalWindows.locationId;
        }
        if ((i2 & 4) != 0) {
            list = dBToggleArrivalWindows.arrivalWindows;
        }
        if ((i2 & 8) != 0) {
            dBToggleArrivalWindowsType = dBToggleArrivalWindows.type;
        }
        if ((i2 & 16) != 0) {
            j = dBToggleArrivalWindows.updatedAt;
        }
        if ((i2 & 32) != 0) {
            dBAvailabilityMedia = dBToggleArrivalWindows.media;
        }
        DBAvailabilityMedia dBAvailabilityMedia2 = dBAvailabilityMedia;
        long j2 = j;
        return dBToggleArrivalWindows.copy(i, str, list, dBToggleArrivalWindowsType, j2, dBAvailabilityMedia2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    public final List<DBArrivalWindow> component3() {
        return this.arrivalWindows;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DBToggleArrivalWindowsType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DBAvailabilityMedia getMedia() {
        return this.media;
    }

    @NotNull
    public final DBToggleArrivalWindows copy(int id, @NotNull String locationId, @NotNull List<DBArrivalWindow> arrivalWindows, @NotNull DBToggleArrivalWindowsType type, long updatedAt, @Nullable DBAvailabilityMedia media) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(arrivalWindows, "arrivalWindows");
        Intrinsics.checkNotNullParameter(type, "type");
        return new DBToggleArrivalWindows(id, locationId, arrivalWindows, type, updatedAt, media);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBToggleArrivalWindows)) {
            return false;
        }
        DBToggleArrivalWindows dBToggleArrivalWindows = (DBToggleArrivalWindows) other;
        return this.id == dBToggleArrivalWindows.id && Intrinsics.areEqual(this.locationId, dBToggleArrivalWindows.locationId) && Intrinsics.areEqual(this.arrivalWindows, dBToggleArrivalWindows.arrivalWindows) && this.type == dBToggleArrivalWindows.type && this.updatedAt == dBToggleArrivalWindows.updatedAt && Intrinsics.areEqual(this.media, dBToggleArrivalWindows.media);
    }

    @NotNull
    public final List<DBArrivalWindow> getArrivalWindows() {
        return this.arrivalWindows;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getLocationId() {
        return this.locationId;
    }

    @Nullable
    public final DBAvailabilityMedia getMedia() {
        return this.media;
    }

    @NotNull
    public final DBToggleArrivalWindowsType getType() {
        return this.type;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.id) * 31) + this.locationId.hashCode()) * 31) + this.arrivalWindows.hashCode()) * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.updatedAt)) * 31;
        DBAvailabilityMedia dBAvailabilityMedia = this.media;
        return iHashCode + (dBAvailabilityMedia == null ? 0 : dBAvailabilityMedia.hashCode());
    }

    @NotNull
    public String toString() {
        return "DBToggleArrivalWindows(id=" + this.id + ", locationId=" + this.locationId + ", arrivalWindows=" + this.arrivalWindows + ", type=" + this.type + ", updatedAt=" + this.updatedAt + ", media=" + this.media + ")";
    }

    public /* synthetic */ DBToggleArrivalWindows(int i, String str, List list, DBToggleArrivalWindowsType dBToggleArrivalWindowsType, long j, DBAvailabilityMedia dBAvailabilityMedia, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str, list, dBToggleArrivalWindowsType, (i2 & 16) != 0 ? System.currentTimeMillis() : j, dBAvailabilityMedia);
    }
}
