package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u000eHÆ\u0003Ja\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Lot;", "", "id", "", "image", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "lotImage", "sections", "", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Section;", "title", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "description", "active", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;Ljava/util/List;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;Z)V", "getId", "()Ljava/lang/String;", "getImage", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Image;", "getLotImage", "getSections", "()Ljava/util/List;", "getTitle", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "getDescription", "getActive", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class Lot {
    private final boolean active;

    @Nullable
    private final Text description;

    @Nullable
    private final String id;

    @Nullable
    private final Image image;

    @Nullable
    private final Image lotImage;

    @Nullable
    private final List<Section> sections;

    @Nullable
    private final Text title;

    public Lot() {
        this(null, null, null, null, null, null, false, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Lot copy$default(Lot lot, String str, Image image, Image image2, List list, Text text, Text text2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = lot.getId();
        }
        if ((i & 2) != 0) {
            image = lot.getImage();
        }
        if ((i & 4) != 0) {
            image2 = lot.getLotImage();
        }
        if ((i & 8) != 0) {
            list = lot.getSections();
        }
        if ((i & 16) != 0) {
            text = lot.getTitle();
        }
        if ((i & 32) != 0) {
            text2 = lot.getDescription();
        }
        if ((i & 64) != 0) {
            z = lot.getActive();
        }
        Text text3 = text2;
        boolean z2 = z;
        Text text4 = text;
        Image image3 = image2;
        return lot.copy(str, image, image3, list, text4, text3, z2);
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
    public final List<Section> component4() {
        return getSections();
    }

    @Nullable
    public final Text component5() {
        return getTitle();
    }

    @Nullable
    public final Text component6() {
        return getDescription();
    }

    public final boolean component7() {
        return getActive();
    }

    @NotNull
    public final Lot copy(@Nullable String id, @Nullable Image image, @Nullable Image lotImage, @Nullable List<? extends Section> sections, @Nullable Text title, @Nullable Text description, boolean active) {
        return new Lot(id, image, lotImage, sections, title, description, active);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Lot)) {
            return false;
        }
        Lot lot = (Lot) other;
        return Intrinsics.areEqual(getId(), lot.getId()) && Intrinsics.areEqual(getImage(), lot.getImage()) && Intrinsics.areEqual(getLotImage(), lot.getLotImage()) && Intrinsics.areEqual(getSections(), lot.getSections()) && Intrinsics.areEqual(getTitle(), lot.getTitle()) && Intrinsics.areEqual(getDescription(), lot.getDescription()) && getActive() == lot.getActive();
    }

    public boolean getActive() {
        return this.active;
    }

    @Nullable
    public Text getDescription() {
        return this.description;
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
    public Image getLotImage() {
        return this.lotImage;
    }

    @Nullable
    public List<Section> getSections() {
        return this.sections;
    }

    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getImage() == null ? 0 : getImage().hashCode())) * 31) + (getLotImage() == null ? 0 : getLotImage().hashCode())) * 31) + (getSections() == null ? 0 : getSections().hashCode())) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getDescription() != null ? getDescription().hashCode() : 0)) * 31) + Boolean.hashCode(getActive());
    }

    @NotNull
    public String toString() {
        return "Lot(id=" + getId() + ", image=" + getImage() + ", lotImage=" + getLotImage() + ", sections=" + getSections() + ", title=" + getTitle() + ", description=" + getDescription() + ", active=" + getActive() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Lot(@Nullable String str, @Nullable Image image, @Nullable Image image2, @Nullable List<? extends Section> list, @Nullable Text text, @Nullable Text text2, boolean z) {
        this.id = str;
        this.image = image;
        this.lotImage = image2;
        this.sections = list;
        this.title = text;
        this.description = text2;
        this.active = z;
    }

    public /* synthetic */ Lot(String str, Image image, Image image2, List list, Text text, Text text2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : image, (i & 4) != 0 ? null : image2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : text, (i & 32) != 0 ? null : text2, (i & 64) != 0 ? true : z);
    }
}
