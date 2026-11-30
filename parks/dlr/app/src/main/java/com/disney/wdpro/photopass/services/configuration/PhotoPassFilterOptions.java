package com.disney.wdpro.photopass.services.configuration;

import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J@\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "", "showNewestFirst", "", "onlyMine", "", "locations", "", "Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;", "dashboardFilter", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Z)V", "getShowNewestFirst", "()Ljava/lang/Boolean;", "setShowNewestFirst", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOnlyMine", "()Ljava/lang/String;", "setOnlyMine", "(Ljava/lang/String;)V", "getLocations", "()Ljava/util/List;", "setLocations", "(Ljava/util/List;)V", "getDashboardFilter", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Z)Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "equals", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class PhotoPassFilterOptions {
    private final boolean dashboardFilter;

    @Nullable
    private List<PhotoPassFilterLocation> locations;

    @NotNull
    private String onlyMine;

    @Nullable
    private Boolean showNewestFirst;

    public PhotoPassFilterOptions(@Nullable Boolean bool, @NotNull String str, @Nullable List<PhotoPassFilterLocation> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "onlyMine");
        this.showNewestFirst = bool;
        this.onlyMine = str;
        this.locations = list;
        this.dashboardFilter = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoPassFilterOptions copy$default(PhotoPassFilterOptions photoPassFilterOptions, Boolean bool, String str, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = photoPassFilterOptions.showNewestFirst;
        }
        if ((i & 2) != 0) {
            str = photoPassFilterOptions.onlyMine;
        }
        if ((i & 4) != 0) {
            list = photoPassFilterOptions.locations;
        }
        if ((i & 8) != 0) {
            z = photoPassFilterOptions.dashboardFilter;
        }
        return photoPassFilterOptions.copy(bool, str, list, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getShowNewestFirst() {
        return this.showNewestFirst;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOnlyMine() {
        return this.onlyMine;
    }

    @Nullable
    public final List<PhotoPassFilterLocation> component3() {
        return this.locations;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDashboardFilter() {
        return this.dashboardFilter;
    }

    @NotNull
    public final PhotoPassFilterOptions copy(@Nullable Boolean showNewestFirst, @NotNull String onlyMine, @Nullable List<PhotoPassFilterLocation> locations, boolean dashboardFilter) {
        Intrinsics.checkNotNullParameter(onlyMine, "onlyMine");
        return new PhotoPassFilterOptions(showNewestFirst, onlyMine, locations, dashboardFilter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPassFilterOptions)) {
            return false;
        }
        PhotoPassFilterOptions photoPassFilterOptions = (PhotoPassFilterOptions) other;
        return Intrinsics.areEqual(this.showNewestFirst, photoPassFilterOptions.showNewestFirst) && Intrinsics.areEqual(this.onlyMine, photoPassFilterOptions.onlyMine) && Intrinsics.areEqual(this.locations, photoPassFilterOptions.locations) && this.dashboardFilter == photoPassFilterOptions.dashboardFilter;
    }

    public final boolean getDashboardFilter() {
        return this.dashboardFilter;
    }

    @Nullable
    public final List<PhotoPassFilterLocation> getLocations() {
        return this.locations;
    }

    @NotNull
    public final String getOnlyMine() {
        return this.onlyMine;
    }

    @Nullable
    public final Boolean getShowNewestFirst() {
        return this.showNewestFirst;
    }

    public int hashCode() {
        Boolean bool = this.showNewestFirst;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + this.onlyMine.hashCode()) * 31;
        List<PhotoPassFilterLocation> list = this.locations;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.dashboardFilter);
    }

    public final void setLocations(@Nullable List<PhotoPassFilterLocation> list) {
        this.locations = list;
    }

    public final void setOnlyMine(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.onlyMine = str;
    }

    public final void setShowNewestFirst(@Nullable Boolean bool) {
        this.showNewestFirst = bool;
    }

    @NotNull
    public String toString() {
        return "PhotoPassFilterOptions(showNewestFirst=" + this.showNewestFirst + ", onlyMine=" + this.onlyMine + ", locations=" + this.locations + ", dashboardFilter=" + this.dashboardFilter + ")";
    }

    public /* synthetic */ PhotoPassFilterOptions(Boolean bool, String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, list, (i & 8) != 0 ? false : z);
    }
}
