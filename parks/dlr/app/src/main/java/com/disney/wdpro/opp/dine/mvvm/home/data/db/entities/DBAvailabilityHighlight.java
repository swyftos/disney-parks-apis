package com.disney.wdpro.opp.dine.mvvm.home.data.db.entities;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityHighlight;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "icon", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;)V", "getIcon", "()Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;", "component1", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DBAvailabilityHighlight {
    public static final int $stable = 0;

    @NotNull
    private final DBAvailabilityIcon icon;

    /* JADX WARN: Illegal instructions before constructor call */
    public DBAvailabilityHighlight() {
        DBAvailabilityIcon dBAvailabilityIcon = null;
        this(dBAvailabilityIcon, 1, dBAvailabilityIcon);
    }

    public static /* synthetic */ DBAvailabilityHighlight copy$default(DBAvailabilityHighlight dBAvailabilityHighlight, DBAvailabilityIcon dBAvailabilityIcon, int i, Object obj) {
        if ((i & 1) != 0) {
            dBAvailabilityIcon = dBAvailabilityHighlight.icon;
        }
        return dBAvailabilityHighlight.copy(dBAvailabilityIcon);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DBAvailabilityIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final DBAvailabilityHighlight copy(@NotNull DBAvailabilityIcon icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new DBAvailabilityHighlight(icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DBAvailabilityHighlight) && Intrinsics.areEqual(this.icon, ((DBAvailabilityHighlight) other).icon);
    }

    @NotNull
    public final DBAvailabilityIcon getIcon() {
        return this.icon;
    }

    public int hashCode() {
        return this.icon.hashCode();
    }

    @NotNull
    public String toString() {
        return "DBAvailabilityHighlight(icon=" + this.icon + ")";
    }

    public DBAvailabilityHighlight(@NotNull DBAvailabilityIcon dBAvailabilityIcon) {
        Intrinsics.checkNotNullParameter(dBAvailabilityIcon, "icon");
        this.icon = dBAvailabilityIcon;
    }

    public /* synthetic */ DBAvailabilityHighlight(DBAvailabilityIcon dBAvailabilityIcon, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DBAvailabilityIcon(null, null, null, 7, null) : dBAvailabilityIcon);
    }
}
