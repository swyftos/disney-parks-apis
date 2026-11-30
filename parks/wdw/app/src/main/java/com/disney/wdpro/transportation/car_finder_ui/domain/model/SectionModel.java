package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003JM\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "", "id", "", "title", "rows", "", "aisles", "sections", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getRows", "()Ljava/util/List;", "getAisles", "getSections", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class SectionModel {

    @NotNull
    private final List<String> aisles;

    @NotNull
    private final String id;

    @NotNull
    private final List<String> rows;

    @NotNull
    private final List<String> sections;

    @NotNull
    private final String title;

    public SectionModel(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(list, "rows");
        Intrinsics.checkNotNullParameter(list2, "aisles");
        Intrinsics.checkNotNullParameter(list3, "sections");
        this.id = str;
        this.title = str2;
        this.rows = list;
        this.aisles = list2;
        this.sections = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SectionModel copy$default(SectionModel sectionModel, String str, String str2, List list, List list2, List list3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = sectionModel.getId();
        }
        if ((i & 2) != 0) {
            str2 = sectionModel.getTitle();
        }
        if ((i & 4) != 0) {
            list = sectionModel.getRows();
        }
        if ((i & 8) != 0) {
            list2 = sectionModel.getAisles();
        }
        if ((i & 16) != 0) {
            list3 = sectionModel.getSections();
        }
        List list4 = list3;
        List list5 = list;
        return sectionModel.copy(str, str2, list5, list2, list4);
    }

    @NotNull
    public final String component1() {
        return getId();
    }

    @NotNull
    public final String component2() {
        return getTitle();
    }

    @NotNull
    public final List<String> component3() {
        return getRows();
    }

    @NotNull
    public final List<String> component4() {
        return getAisles();
    }

    @NotNull
    public final List<String> component5() {
        return getSections();
    }

    @NotNull
    public final SectionModel copy(@NotNull String id, @NotNull String title, @NotNull List<String> rows, @NotNull List<String> aisles, @NotNull List<String> sections) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(aisles, "aisles");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new SectionModel(id, title, rows, aisles, sections);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionModel)) {
            return false;
        }
        SectionModel sectionModel = (SectionModel) other;
        return Intrinsics.areEqual(getId(), sectionModel.getId()) && Intrinsics.areEqual(getTitle(), sectionModel.getTitle()) && Intrinsics.areEqual(getRows(), sectionModel.getRows()) && Intrinsics.areEqual(getAisles(), sectionModel.getAisles()) && Intrinsics.areEqual(getSections(), sectionModel.getSections());
    }

    @NotNull
    public List<String> getAisles() {
        return this.aisles;
    }

    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public List<String> getRows() {
        return this.rows;
    }

    @NotNull
    public List<String> getSections() {
        return this.sections;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((getId().hashCode() * 31) + getTitle().hashCode()) * 31) + getRows().hashCode()) * 31) + getAisles().hashCode()) * 31) + getSections().hashCode();
    }

    @NotNull
    public String toString() {
        return "SectionModel(id=" + getId() + ", title=" + getTitle() + ", rows=" + getRows() + ", aisles=" + getAisles() + ", sections=" + getSections() + ")";
    }
}
