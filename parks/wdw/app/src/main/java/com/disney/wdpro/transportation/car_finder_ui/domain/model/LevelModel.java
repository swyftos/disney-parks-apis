package com.disney.wdpro.transportation.car_finder_ui.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LevelModel;", "", "id", "", "title", "sections", "", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getSections", "()Ljava/util/List;", "rowsPicker", "", "getRowsPicker", "()[Ljava/lang/String;", "setRowsPicker", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public /* data */ class LevelModel {

    @NotNull
    private final String id;

    @NotNull
    private String[] rowsPicker;

    @Nullable
    private final List<SectionModel> sections;

    @NotNull
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public LevelModel(@NotNull String str, @NotNull String str2, @Nullable List<? extends SectionModel> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "title");
        this.id = str;
        this.title = str2;
        this.sections = list;
        this.rowsPicker = new String[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LevelModel copy$default(LevelModel levelModel, String str, String str2, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = levelModel.getId();
        }
        if ((i & 2) != 0) {
            str2 = levelModel.getTitle();
        }
        if ((i & 4) != 0) {
            list = levelModel.getSections();
        }
        return levelModel.copy(str, str2, list);
    }

    @NotNull
    public final String component1() {
        return getId();
    }

    @NotNull
    public final String component2() {
        return getTitle();
    }

    @Nullable
    public final List<SectionModel> component3() {
        return getSections();
    }

    @NotNull
    public final LevelModel copy(@NotNull String id, @NotNull String title, @Nullable List<? extends SectionModel> sections) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new LevelModel(id, title, sections);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LevelModel)) {
            return false;
        }
        LevelModel levelModel = (LevelModel) other;
        return Intrinsics.areEqual(getId(), levelModel.getId()) && Intrinsics.areEqual(getTitle(), levelModel.getTitle()) && Intrinsics.areEqual(getSections(), levelModel.getSections());
    }

    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public String[] getRowsPicker() {
        return this.rowsPicker;
    }

    @Nullable
    public List<SectionModel> getSections() {
        return this.sections;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((getId().hashCode() * 31) + getTitle().hashCode()) * 31) + (getSections() == null ? 0 : getSections().hashCode());
    }

    public void setRowsPicker(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.rowsPicker = strArr;
    }

    @NotNull
    public String toString() {
        return "LevelModel(id=" + getId() + ", title=" + getTitle() + ", sections=" + getSections() + ")";
    }
}
