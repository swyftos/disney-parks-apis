package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JU\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Garage;", "", "id", "", "image", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "lotImage", "levels", "", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Level;", "title", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "active", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Ljava/util/List;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;Z)V", "getId", "()Ljava/lang/String;", "getImage", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "getLotImage", "getLevels", "()Ljava/util/List;", "getTitle", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "getActive", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class Garage {
    private final boolean active;

    @Nullable
    private final String id;

    @Nullable
    private final Image image;

    @Nullable
    private final List<Level> levels;

    @Nullable
    private final Image lotImage;

    @Nullable
    private final Text title;

    public Garage() {
        this(null, null, null, null, null, false, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Garage copy$default(Garage garage, String str, Image image, Image image2, List list, Text text, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = garage.getId();
        }
        if ((i & 2) != 0) {
            image = garage.getImage();
        }
        if ((i & 4) != 0) {
            image2 = garage.getLotImage();
        }
        if ((i & 8) != 0) {
            list = garage.getLevels();
        }
        if ((i & 16) != 0) {
            text = garage.getTitle();
        }
        if ((i & 32) != 0) {
            z = garage.getActive();
        }
        Text text2 = text;
        boolean z2 = z;
        return garage.copy(str, image, image2, list, text2, z2);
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
        return getLotImage();
    }

    @Nullable
    public final List<Level> component4() {
        return getLevels();
    }

    @Nullable
    public final Text component5() {
        return getTitle();
    }

    public final boolean component6() {
        return getActive();
    }

    @NotNull
    public final Garage copy(@Nullable String id, @Nullable Image image, @Nullable Image lotImage, @Nullable List<? extends Level> levels, @Nullable Text title, boolean active) {
        return new Garage(id, image, lotImage, levels, title, active);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Garage)) {
            return false;
        }
        Garage garage = (Garage) other;
        return Intrinsics.areEqual(getId(), garage.getId()) && Intrinsics.areEqual(getImage(), garage.getImage()) && Intrinsics.areEqual(getLotImage(), garage.getLotImage()) && Intrinsics.areEqual(getLevels(), garage.getLevels()) && Intrinsics.areEqual(getTitle(), garage.getTitle()) && getActive() == garage.getActive();
    }

    public boolean getActive() {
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
    public List<Level> getLevels() {
        return this.levels;
    }

    @Nullable
    public Image getLotImage() {
        return this.lotImage;
    }

    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getImage() == null ? 0 : getImage().hashCode())) * 31) + (getLotImage() == null ? 0 : getLotImage().hashCode())) * 31) + (getLevels() == null ? 0 : getLevels().hashCode())) * 31) + (getTitle() != null ? getTitle().hashCode() : 0)) * 31) + Boolean.hashCode(getActive());
    }

    @NotNull
    public String toString() {
        return "Garage(id=" + getId() + ", image=" + getImage() + ", lotImage=" + getLotImage() + ", levels=" + getLevels() + ", title=" + getTitle() + ", active=" + getActive() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Garage(@Nullable String str, @Nullable Image image, @Nullable Image image2, @Nullable List<? extends Level> list, @Nullable Text text, boolean z) {
        this.id = str;
        this.image = image;
        this.lotImage = image2;
        this.levels = list;
        this.title = text;
        this.active = z;
    }

    public /* synthetic */ Garage(String str, Image image, Image image2, List list, Text text, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : image, (i & 4) != 0 ? null : image2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : text, (i & 32) != 0 ? true : z);
    }
}
