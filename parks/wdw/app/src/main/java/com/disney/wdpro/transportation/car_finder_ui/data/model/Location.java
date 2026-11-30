package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015JJ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Location;", "", "id", "", "image", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "imageSelected", "title", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "active", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getImage", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "getImageSelected", "getTitle", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "getActive", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;Ljava/lang/Boolean;)Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Location;", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class Location {

    @Nullable
    private final Boolean active;

    @Nullable
    private final String id;

    @Nullable
    private final Image image;

    @Nullable
    private final Image imageSelected;

    @Nullable
    private final Text title;

    public Location() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ Location copy$default(Location location, String str, Image image, Image image2, Text text, Boolean bool, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = location.getId();
        }
        if ((i & 2) != 0) {
            image = location.getImage();
        }
        if ((i & 4) != 0) {
            image2 = location.getImageSelected();
        }
        if ((i & 8) != 0) {
            text = location.getTitle();
        }
        if ((i & 16) != 0) {
            bool = location.getActive();
        }
        Boolean bool2 = bool;
        Image image3 = image2;
        return location.copy(str, image, image3, text, bool2);
    }

    @Nullable
    public final String component1() {
        return getId();
    }

    @Nullable
    public final Image component2() {
        return getImage();
    }

    @Nullable
    public final Image component3() {
        return getImageSelected();
    }

    @Nullable
    public final Text component4() {
        return getTitle();
    }

    @Nullable
    public final Boolean component5() {
        return getActive();
    }

    @NotNull
    public final Location copy(@Nullable String id, @Nullable Image image, @Nullable Image imageSelected, @Nullable Text title, @Nullable Boolean active) {
        return new Location(id, image, imageSelected, title, active);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return Intrinsics.areEqual(getId(), location.getId()) && Intrinsics.areEqual(getImage(), location.getImage()) && Intrinsics.areEqual(getImageSelected(), location.getImageSelected()) && Intrinsics.areEqual(getTitle(), location.getTitle()) && Intrinsics.areEqual(getActive(), location.getActive());
    }

    @Nullable
    public Boolean getActive() {
        return this.active;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public Image getImage() {
        return this.image;
    }

    @Nullable
    public Image getImageSelected() {
        return this.imageSelected;
    }

    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getImage() == null ? 0 : getImage().hashCode())) * 31) + (getImageSelected() == null ? 0 : getImageSelected().hashCode())) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getActive() != null ? getActive().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Location(id=" + getId() + ", image=" + getImage() + ", imageSelected=" + getImageSelected() + ", title=" + getTitle() + ", active=" + getActive() + ")";
    }

    public Location(@Nullable String str, @Nullable Image image, @Nullable Image image2, @Nullable Text text, @Nullable Boolean bool) {
        this.id = str;
        this.image = image;
        this.imageSelected = image2;
        this.title = text;
        this.active = bool;
    }

    public /* synthetic */ Location(String str, Image image, Image image2, Text text, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : image, (i & 4) != 0 ? null : image2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? Boolean.TRUE : bool);
    }
}
