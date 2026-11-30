package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridModel;", "", "id", "", "title", "image", "imageSelected", "type", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getImage", "getImageSelected", "getType", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GridType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final /* data */ class GridModel {

    @Nullable
    private final String id;

    @Nullable
    private final String image;

    @Nullable
    private final String imageSelected;

    @Nullable
    private final String title;

    @NotNull
    private final GridType type;

    public GridModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull GridType gridType) {
        Intrinsics.checkNotNullParameter(gridType, "type");
        this.id = str;
        this.title = str2;
        this.image = str3;
        this.imageSelected = str4;
        this.type = gridType;
    }

    public static /* synthetic */ GridModel copy$default(GridModel gridModel, String str, String str2, String str3, String str4, GridType gridType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gridModel.id;
        }
        if ((i & 2) != 0) {
            str2 = gridModel.title;
        }
        if ((i & 4) != 0) {
            str3 = gridModel.image;
        }
        if ((i & 8) != 0) {
            str4 = gridModel.imageSelected;
        }
        if ((i & 16) != 0) {
            gridType = gridModel.type;
        }
        GridType gridType2 = gridType;
        String str5 = str3;
        return gridModel.copy(str, str2, str5, str4, gridType2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageSelected() {
        return this.imageSelected;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GridType getType() {
        return this.type;
    }

    @NotNull
    public final GridModel copy(@Nullable String id, @Nullable String title, @Nullable String image, @Nullable String imageSelected, @NotNull GridType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new GridModel(id, title, image, imageSelected, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridModel)) {
            return false;
        }
        GridModel gridModel = (GridModel) other;
        return Intrinsics.areEqual(this.id, gridModel.id) && Intrinsics.areEqual(this.title, gridModel.title) && Intrinsics.areEqual(this.image, gridModel.image) && Intrinsics.areEqual(this.imageSelected, gridModel.imageSelected) && this.type == gridModel.type;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final String getImageSelected() {
        return this.imageSelected;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final GridType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.image;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageSelected;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "GridModel(id=" + this.id + ", title=" + this.title + ", image=" + this.image + ", imageSelected=" + this.imageSelected + ", type=" + this.type + ")";
    }

    public /* synthetic */ GridModel(String str, String str2, String str3, String str4, GridType gridType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, gridType);
    }
}
