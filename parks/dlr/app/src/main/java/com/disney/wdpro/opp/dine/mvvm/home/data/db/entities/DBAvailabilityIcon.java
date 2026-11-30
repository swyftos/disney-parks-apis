package com.disney.wdpro.opp.dine.mvvm.home.data.db.entities;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBAvailabilityIcon;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "type", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", "color", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getValue", "getColor", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DBAvailabilityIcon {
    public static final int $stable = 0;

    @NotNull
    private final String color;

    @NotNull
    private final String type;

    @NotNull
    private final String value;

    public DBAvailabilityIcon() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DBAvailabilityIcon copy$default(DBAvailabilityIcon dBAvailabilityIcon, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dBAvailabilityIcon.type;
        }
        if ((i & 2) != 0) {
            str2 = dBAvailabilityIcon.value;
        }
        if ((i & 4) != 0) {
            str3 = dBAvailabilityIcon.color;
        }
        return dBAvailabilityIcon.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final DBAvailabilityIcon copy(@NotNull String type, @NotNull String value, @NotNull String color) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(color, "color");
        return new DBAvailabilityIcon(type, value, color);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DBAvailabilityIcon)) {
            return false;
        }
        DBAvailabilityIcon dBAvailabilityIcon = (DBAvailabilityIcon) other;
        return Intrinsics.areEqual(this.type, dBAvailabilityIcon.type) && Intrinsics.areEqual(this.value, dBAvailabilityIcon.value) && Intrinsics.areEqual(this.color, dBAvailabilityIcon.color);
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.value.hashCode()) * 31) + this.color.hashCode();
    }

    @NotNull
    public String toString() {
        return "DBAvailabilityIcon(type=" + this.type + ", value=" + this.value + ", color=" + this.color + ")";
    }

    public DBAvailabilityIcon(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, "value");
        Intrinsics.checkNotNullParameter(str3, "color");
        this.type = str;
        this.value = str2;
        this.color = str3;
    }

    public /* synthetic */ DBAvailabilityIcon(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str, (i & 2) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i & 4) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3);
    }
}
