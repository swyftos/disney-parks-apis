package com.disney.wdpro.transportation.car_finder_ui.data.model;

import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JW\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Section;", "", "id", "", "rows", "", "sections", "aisles", "title", "Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;)V", "getId", "()Ljava/lang/String;", "getRows", "()Ljava/util/List;", "getSections", "getAisles", "getTitle", "()Lcom/disney/wdpro/transportation/car_finder_ui/data/model/Text;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class Section {

    @Nullable
    private final List<String> aisles;

    @Nullable
    private final String id;

    @Nullable
    private final List<String> rows;

    @Nullable
    private final List<String> sections;

    @Nullable
    private final Text title;

    public Section() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Section copy$default(Section section, String str, List list, List list2, List list3, Text text, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = section.getId();
        }
        if ((i & 2) != 0) {
            list = section.getRows();
        }
        if ((i & 4) != 0) {
            list2 = section.getSections();
        }
        if ((i & 8) != 0) {
            list3 = section.getAisles();
        }
        if ((i & 16) != 0) {
            text = section.getTitle();
        }
        Text text2 = text;
        List list4 = list2;
        return section.copy(str, list, list4, list3, text2);
    }

    @Nullable
    public final String component1() {
        return getId();
    }

    @Nullable
    public final List<String> component2() {
        return getRows();
    }

    @Nullable
    public final List<String> component3() {
        return getSections();
    }

    @Nullable
    public final List<String> component4() {
        return getAisles();
    }

    @Nullable
    public final Text component5() {
        return getTitle();
    }

    @NotNull
    public final Section copy(@Nullable String id, @Nullable List<String> rows, @Nullable List<String> sections, @Nullable List<String> aisles, @Nullable Text title) {
        return new Section(id, rows, sections, aisles, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Section)) {
            return false;
        }
        Section section = (Section) other;
        return Intrinsics.areEqual(getId(), section.getId()) && Intrinsics.areEqual(getRows(), section.getRows()) && Intrinsics.areEqual(getSections(), section.getSections()) && Intrinsics.areEqual(getAisles(), section.getAisles()) && Intrinsics.areEqual(getTitle(), section.getTitle());
    }

    @Nullable
    public List<String> getAisles() {
        return this.aisles;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public List<String> getRows() {
        return this.rows;
    }

    @Nullable
    public List<String> getSections() {
        return this.sections;
    }

    @Nullable
    public Text getTitle() {
        return this.title;
    }

    public int hashCode() {
        return ((((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getRows() == null ? 0 : getRows().hashCode())) * 31) + (getSections() == null ? 0 : getSections().hashCode())) * 31) + (getAisles() == null ? 0 : getAisles().hashCode())) * 31) + (getTitle() != null ? getTitle().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Section(id=" + getId() + ", rows=" + getRows() + ", sections=" + getSections() + ", aisles=" + getAisles() + ", title=" + getTitle() + ")";
    }

    public Section(@Nullable String str, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable Text text) {
        this.id = str;
        this.rows = list;
        this.sections = list2;
        this.aisles = list3;
        this.title = text;
    }

    public /* synthetic */ Section(String str, List list, List list2, List list3, Text text, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) != 0 ? null : list3, (i & 16) != 0 ? null : text);
    }
}
