package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationInfoCopiesModel;", "", "clearButtonTitle", "", "rowTitle", "levelTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClearButtonTitle", "()Ljava/lang/String;", "getRowTitle", "getLevelTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class LocationInfoCopiesModel {

    @Nullable
    private final String clearButtonTitle;

    @Nullable
    private final String levelTitle;

    @Nullable
    private final String rowTitle;

    public LocationInfoCopiesModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ LocationInfoCopiesModel copy$default(LocationInfoCopiesModel locationInfoCopiesModel, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = locationInfoCopiesModel.getClearButtonTitle();
        }
        if ((i & 2) != 0) {
            str2 = locationInfoCopiesModel.getRowTitle();
        }
        if ((i & 4) != 0) {
            str3 = locationInfoCopiesModel.getLevelTitle();
        }
        return locationInfoCopiesModel.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return getClearButtonTitle();
    }

    @Nullable
    public final String component2() {
        return getRowTitle();
    }

    @Nullable
    public final String component3() {
        return getLevelTitle();
    }

    @NotNull
    public final LocationInfoCopiesModel copy(@Nullable String clearButtonTitle, @Nullable String rowTitle, @Nullable String levelTitle) {
        return new LocationInfoCopiesModel(clearButtonTitle, rowTitle, levelTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationInfoCopiesModel)) {
            return false;
        }
        LocationInfoCopiesModel locationInfoCopiesModel = (LocationInfoCopiesModel) other;
        return Intrinsics.areEqual(getClearButtonTitle(), locationInfoCopiesModel.getClearButtonTitle()) && Intrinsics.areEqual(getRowTitle(), locationInfoCopiesModel.getRowTitle()) && Intrinsics.areEqual(getLevelTitle(), locationInfoCopiesModel.getLevelTitle());
    }

    @Nullable
    public String getClearButtonTitle() {
        return this.clearButtonTitle;
    }

    @Nullable
    public String getLevelTitle() {
        return this.levelTitle;
    }

    @Nullable
    public String getRowTitle() {
        return this.rowTitle;
    }

    public int hashCode() {
        return ((((getClearButtonTitle() == null ? 0 : getClearButtonTitle().hashCode()) * 31) + (getRowTitle() == null ? 0 : getRowTitle().hashCode())) * 31) + (getLevelTitle() != null ? getLevelTitle().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LocationInfoCopiesModel(clearButtonTitle=" + getClearButtonTitle() + ", rowTitle=" + getRowTitle() + ", levelTitle=" + getLevelTitle() + ")";
    }

    public LocationInfoCopiesModel(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.clearButtonTitle = str;
        this.rowTitle = str2;
        this.levelTitle = str3;
    }

    public /* synthetic */ LocationInfoCopiesModel(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
