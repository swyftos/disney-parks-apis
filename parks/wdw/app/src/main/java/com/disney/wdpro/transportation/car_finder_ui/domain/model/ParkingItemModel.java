package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkingItemModel;", "", "id", "", "title", "image", "imageSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getImage", "getImageSelected", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class ParkingItemModel {

    @Nullable
    private final String id;

    @Nullable
    private final String image;

    @Nullable
    private final String imageSelected;

    @Nullable
    private final String title;

    public ParkingItemModel() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ParkingItemModel copy$default(ParkingItemModel parkingItemModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = parkingItemModel.getId();
        }
        if ((i & 2) != 0) {
            str2 = parkingItemModel.getTitle();
        }
        if ((i & 4) != 0) {
            str3 = parkingItemModel.getImage();
        }
        if ((i & 8) != 0) {
            str4 = parkingItemModel.getImageSelected();
        }
        return parkingItemModel.copy(str, str2, str3, str4);
    }

    @Nullable
    public final String component1() {
        return getId();
    }

    @Nullable
    public final String component2() {
        return getTitle();
    }

    @Nullable
    public final String component3() {
        return getImage();
    }

    @Nullable
    public final String component4() {
        return getImageSelected();
    }

    @NotNull
    public final ParkingItemModel copy(@Nullable String id, @Nullable String title, @Nullable String image, @Nullable String imageSelected) {
        return new ParkingItemModel(id, title, image, imageSelected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkingItemModel)) {
            return false;
        }
        ParkingItemModel parkingItemModel = (ParkingItemModel) other;
        return Intrinsics.areEqual(getId(), parkingItemModel.getId()) && Intrinsics.areEqual(getTitle(), parkingItemModel.getTitle()) && Intrinsics.areEqual(getImage(), parkingItemModel.getImage()) && Intrinsics.areEqual(getImageSelected(), parkingItemModel.getImageSelected());
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public String getImage() {
        return this.image;
    }

    @Nullable
    public String getImageSelected() {
        return this.imageSelected;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getImage() == null ? 0 : getImage().hashCode())) * 31) + (getImageSelected() != null ? getImageSelected().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParkingItemModel(id=" + getId() + ", title=" + getTitle() + ", image=" + getImage() + ", imageSelected=" + getImageSelected() + ")";
    }

    public ParkingItemModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.id = str;
        this.title = str2;
        this.image = str3;
        this.imageSelected = str4;
    }

    public /* synthetic */ ParkingItemModel(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
