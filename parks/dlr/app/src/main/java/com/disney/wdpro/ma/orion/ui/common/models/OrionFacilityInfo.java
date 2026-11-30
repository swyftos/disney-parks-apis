package com.disney.wdpro.ma.orion.ui.common.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0010J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ID_KEY, "", ServicesConstants.TYPE, "preferenceStatus", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;)V", "getId", "()Ljava/lang/String;", "getType", "getPreferenceStatus", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;", "getDbId", "isPreferred", "", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PreferenceStatus", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFacilityInfo implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<OrionFacilityInfo> CREATOR = new Creator();

    @NotNull
    private final String id;

    @NotNull
    private final PreferenceStatus preferenceStatus;

    @NotNull
    private final String type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFacilityInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFacilityInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionFacilityInfo(parcel.readString(), parcel.readString(), PreferenceStatus.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFacilityInfo[] newArray(int i) {
            return new OrionFacilityInfo[i];
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo$PreferenceStatus;", "", "<init>", "(Ljava/lang/String;I)V", "PREFERRED", "NOT_PREFERRED", "UNKNOWN", "isPreferred", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PreferenceStatus {
        PREFERRED,
        NOT_PREFERRED,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PreferenceStatus> getEntries() {
            return $ENTRIES;
        }

        public final boolean isPreferred() {
            return this == PREFERRED;
        }
    }

    public OrionFacilityInfo(@NotNull String str, @NotNull String str2, @NotNull PreferenceStatus preferenceStatus) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
        Intrinsics.checkNotNullParameter(str2, ServicesConstants.TYPE);
        Intrinsics.checkNotNullParameter(preferenceStatus, "preferenceStatus");
        this.id = str;
        this.type = str2;
        this.preferenceStatus = preferenceStatus;
    }

    public static /* synthetic */ OrionFacilityInfo copy$default(OrionFacilityInfo orionFacilityInfo, String str, String str2, PreferenceStatus preferenceStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFacilityInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = orionFacilityInfo.type;
        }
        if ((i & 4) != 0) {
            preferenceStatus = orionFacilityInfo.preferenceStatus;
        }
        return orionFacilityInfo.copy(str, str2, preferenceStatus);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PreferenceStatus getPreferenceStatus() {
        return this.preferenceStatus;
    }

    @NotNull
    public final OrionFacilityInfo copy(@NotNull String id, @NotNull String type, @NotNull PreferenceStatus preferenceStatus) {
        Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
        Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
        Intrinsics.checkNotNullParameter(preferenceStatus, "preferenceStatus");
        return new OrionFacilityInfo(id, type, preferenceStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFacilityInfo)) {
            return false;
        }
        OrionFacilityInfo orionFacilityInfo = (OrionFacilityInfo) other;
        return Intrinsics.areEqual(this.id, orionFacilityInfo.id) && Intrinsics.areEqual(this.type, orionFacilityInfo.type) && this.preferenceStatus == orionFacilityInfo.preferenceStatus;
    }

    @NotNull
    public final String getDbId() {
        return this.id + ";entityType=" + this.type;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final PreferenceStatus getPreferenceStatus() {
        return this.preferenceStatus;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.preferenceStatus.hashCode();
    }

    public final boolean isPreferred() {
        return this.preferenceStatus.isPreferred();
    }

    @NotNull
    public String toString() {
        return "OrionFacilityInfo(id=" + this.id + ", type=" + this.type + ", preferenceStatus=" + this.preferenceStatus + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type);
        dest.writeString(this.preferenceStatus.name());
    }

    public /* synthetic */ OrionFacilityInfo(String str, String str2, PreferenceStatus preferenceStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? PreferenceStatus.UNKNOWN : preferenceStatus);
    }
}
