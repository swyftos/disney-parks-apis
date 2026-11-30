package com.disney.media.ar.plus.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001c\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/media/ar/plus/model/DisneyLensLocation;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "iconUri", "locationDescription", "locationCta", C4Constants.LogDomain.DEFAULT, "isGeolocated", "Lcom/disney/media/ar/plus/model/DisneyBadge;", "geolocationBadge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/media/ar/plus/model/DisneyBadge;)V", C4Constants.LogDomain.DEFAULT, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", C4Constants.LogDomain.DEFAULT, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getIconUri", "b", "getLocationDescription", "c", "getLocationCta", "d", "Z", "()Z", "e", "Lcom/disney/media/ar/plus/model/DisneyBadge;", "getGeolocationBadge", "()Lcom/disney/media/ar/plus/model/DisneyBadge;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DisneyLensLocation implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DisneyLensLocation> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String iconUri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String locationDescription;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final String locationCta;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean isGeolocated;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final DisneyBadge geolocationBadge;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<DisneyLensLocation> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DisneyLensLocation createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DisneyLensLocation(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, DisneyBadge.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DisneyLensLocation[] newArray(int i) {
            return new DisneyLensLocation[i];
        }
    }

    public DisneyLensLocation() {
        this(null, null, null, false, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsGeolocated() {
        return this.isGeolocated;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyLensLocation)) {
            return false;
        }
        DisneyLensLocation disneyLensLocation = (DisneyLensLocation) other;
        return Intrinsics.areEqual(this.iconUri, disneyLensLocation.iconUri) && Intrinsics.areEqual(this.locationDescription, disneyLensLocation.locationDescription) && Intrinsics.areEqual(this.locationCta, disneyLensLocation.locationCta) && this.isGeolocated == disneyLensLocation.isGeolocated && Intrinsics.areEqual(this.geolocationBadge, disneyLensLocation.geolocationBadge);
    }

    public int hashCode() {
        return (((((((this.iconUri.hashCode() * 31) + this.locationDescription.hashCode()) * 31) + this.locationCta.hashCode()) * 31) + Boolean.hashCode(this.isGeolocated)) * 31) + this.geolocationBadge.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisneyLensLocation(iconUri=" + this.iconUri + ", locationDescription=" + this.locationDescription + ", locationCta=" + this.locationCta + ", isGeolocated=" + this.isGeolocated + ", geolocationBadge=" + this.geolocationBadge + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.iconUri);
        dest.writeString(this.locationDescription);
        dest.writeString(this.locationCta);
        dest.writeInt(this.isGeolocated ? 1 : 0);
        this.geolocationBadge.writeToParcel(dest, flags);
    }

    public DisneyLensLocation(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull DisneyBadge disneyBadge) {
        Intrinsics.checkNotNullParameter(str, "iconUri");
        Intrinsics.checkNotNullParameter(str2, "locationDescription");
        Intrinsics.checkNotNullParameter(str3, "locationCta");
        Intrinsics.checkNotNullParameter(disneyBadge, "geolocationBadge");
        this.iconUri = str;
        this.locationDescription = str2;
        this.locationCta = str3;
        this.isGeolocated = z;
        this.geolocationBadge = disneyBadge;
    }

    public /* synthetic */ DisneyLensLocation(String str, String str2, String str3, boolean z, DisneyBadge disneyBadge, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str2, (i & 4) != 0 ? C4Constants.LogDomain.DEFAULT : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? new DisneyBadge(null, null, 3, null) : disneyBadge);
    }
}
