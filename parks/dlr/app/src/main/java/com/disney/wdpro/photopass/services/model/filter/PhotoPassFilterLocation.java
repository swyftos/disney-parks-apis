package com.disney.wdpro.photopass.services.model.filter;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;", PhotoPassFilterLocation.ALL_LOCATIONS_FILTER_VALUE, "id", PhotoPassFilterLocation.ALL_LOCATIONS_FILTER_VALUE, "locationName", "isSelected", PhotoPassFilterLocation.ALL_LOCATIONS_FILTER_VALUE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getLocationName", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", PhotoPassFilterLocation.ALL_LOCATIONS_FILTER_VALUE, "toString", "Companion", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class PhotoPassFilterLocation {

    @NotNull
    private final String id;
    private boolean isSelected;

    @NotNull
    private final String locationName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String ALL_LOCATIONS_FILTER_VALUE = "";

    @NotNull
    private static final PhotoPassFilterLocation DEFAULT_FILTER_LOCATION = new PhotoPassFilterLocation(ALL_LOCATIONS_FILTER_VALUE, "All locations", false);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation$Companion;", PhotoPassFilterLocation.ALL_LOCATIONS_FILTER_VALUE, "<init>", "()V", "ALL_LOCATIONS_FILTER_VALUE", PhotoPassFilterLocation.ALL_LOCATIONS_FILTER_VALUE, "DEFAULT_FILTER_LOCATION", "Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;", "getDEFAULT_FILTER_LOCATION", "()Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoPassFilterLocation getDEFAULT_FILTER_LOCATION() {
            return PhotoPassFilterLocation.DEFAULT_FILTER_LOCATION;
        }

        private Companion() {
        }
    }

    public PhotoPassFilterLocation(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "locationName");
        this.id = str;
        this.locationName = str2;
        this.isSelected = z;
    }

    public static /* synthetic */ PhotoPassFilterLocation copy$default(PhotoPassFilterLocation photoPassFilterLocation, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = photoPassFilterLocation.id;
        }
        if ((i & 2) != 0) {
            str2 = photoPassFilterLocation.locationName;
        }
        if ((i & 4) != 0) {
            z = photoPassFilterLocation.isSelected;
        }
        return photoPassFilterLocation.copy(str, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocationName() {
        return this.locationName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    public final PhotoPassFilterLocation copy(@NotNull String id, @NotNull String locationName, boolean isSelected) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(locationName, "locationName");
        return new PhotoPassFilterLocation(id, locationName, isSelected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPassFilterLocation)) {
            return false;
        }
        PhotoPassFilterLocation photoPassFilterLocation = (PhotoPassFilterLocation) other;
        return Intrinsics.areEqual(this.id, photoPassFilterLocation.id) && Intrinsics.areEqual(this.locationName, photoPassFilterLocation.locationName) && this.isSelected == photoPassFilterLocation.isSelected;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLocationName() {
        return this.locationName;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.locationName.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        return "PhotoPassFilterLocation(id=" + this.id + ", locationName=" + this.locationName + ", isSelected=" + this.isSelected + ")";
    }
}
