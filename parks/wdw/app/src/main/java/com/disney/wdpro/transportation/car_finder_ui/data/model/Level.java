package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Level;", "", "id", "", "title", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "sections", "", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Section;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "getSections", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class Level {

    @Nullable
    private final String id;

    @Nullable
    private final List<Section> sections;

    @Nullable
    private final Text title;

    public Level() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Level copy$default(Level level, String str, Text text, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = level.getId();
        }
        if ((i & 2) != 0) {
            text = level.getTitle();
        }
        if ((i & 4) != 0) {
            list = level.getSections();
        }
        return level.copy(str, text, list);
    }

    @Nullable
    public final String component1() {
        return getId();
    }

    @Nullable
    public final Text component2() {
        return getTitle();
    }

    @Nullable
    public final List<Section> component3() {
        return getSections();
    }

    @NotNull
    public final Level copy(@Nullable String id, @Nullable Text title, @Nullable List<? extends Section> sections) {
        return new Level(id, title, sections);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Level)) {
            return false;
        }
        Level level = (Level) other;
        return Intrinsics.areEqual(getId(), level.getId()) && Intrinsics.areEqual(getTitle(), level.getTitle()) && Intrinsics.areEqual(getSections(), level.getSections());
    }

    @Nullable
    public String getId() {
        return this.id;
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
        return ((((getId() == null ? 0 : getId().hashCode()) * 31) + (getTitle() == null ? 0 : getTitle().hashCode())) * 31) + (getSections() != null ? getSections().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Level(id=" + getId() + ", title=" + getTitle() + ", sections=" + getSections() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Level(@Nullable String str, @Nullable Text text, @Nullable List<? extends Section> list) {
        this.id = str;
        this.title = text;
        this.sections = list;
    }

    public /* synthetic */ Level(String str, Text text, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : text, (i & 4) != 0 ? null : list);
    }
}
