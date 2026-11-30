package com.disney.wdpro.ma.orion.ui.terms_and_condition.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData;", "Landroid/os/Parcelable;", "location", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;", "detailType", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;Ljava/lang/String;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;", "getDetailType", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Location", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTermsAndConditionsNavData implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<OrionTermsAndConditionsNavData> CREATOR = new Creator();

    @NotNull
    private final String detailType;

    @NotNull
    private final Location location;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionTermsAndConditionsNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionTermsAndConditionsNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionTermsAndConditionsNavData(Location.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionTermsAndConditionsNavData[] newArray(int i) {
            return new OrionTermsAndConditionsNavData[i];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/config/OrionTermsAndConditionsNavData$Location;", "", "<init>", "(Ljava/lang/String;I)V", "ONTARIO", "OTHER", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Location {
        ONTARIO,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Location> getEntries() {
            return $ENTRIES;
        }
    }

    public OrionTermsAndConditionsNavData(@NotNull Location location, @NotNull String str) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(str, "detailType");
        this.location = location;
        this.detailType = str;
    }

    public static /* synthetic */ OrionTermsAndConditionsNavData copy$default(OrionTermsAndConditionsNavData orionTermsAndConditionsNavData, Location location, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            location = orionTermsAndConditionsNavData.location;
        }
        if ((i & 2) != 0) {
            str = orionTermsAndConditionsNavData.detailType;
        }
        return orionTermsAndConditionsNavData.copy(location, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetailType() {
        return this.detailType;
    }

    @NotNull
    public final OrionTermsAndConditionsNavData copy(@NotNull Location location, @NotNull String detailType) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(detailType, "detailType");
        return new OrionTermsAndConditionsNavData(location, detailType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionTermsAndConditionsNavData)) {
            return false;
        }
        OrionTermsAndConditionsNavData orionTermsAndConditionsNavData = (OrionTermsAndConditionsNavData) other;
        return this.location == orionTermsAndConditionsNavData.location && Intrinsics.areEqual(this.detailType, orionTermsAndConditionsNavData.detailType);
    }

    @NotNull
    public final String getDetailType() {
        return this.detailType;
    }

    @NotNull
    public final Location getLocation() {
        return this.location;
    }

    public int hashCode() {
        return (this.location.hashCode() * 31) + this.detailType.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionTermsAndConditionsNavData(location=" + this.location + ", detailType=" + this.detailType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.location.name());
        dest.writeString(this.detailType);
    }
}
