package com.disney.wdpro.fnb.commons.compose.ui.components.filters;

import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.compose.ui.components.filters.m, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ4\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/m;", "", "", "id", AlertDialogFragment.TITLE, "", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/m;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "e", "Ljava/util/List;", "c", "()Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFilterToggleGroupModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterToggleGroupModel.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/FilterToggleGroupModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
public final /* data */ class FilterToggleGroupModel {
    public static final int $stable = 8;

    @NotNull
    private final List<FilterToggleModel> filters;

    @NotNull
    private final String id;

    @NotNull
    private final String title;

    public FilterToggleGroupModel(@NotNull String str, @NotNull String str2, @NotNull List<FilterToggleModel> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, AlertDialogFragment.TITLE);
        Intrinsics.checkNotNullParameter(list, "filters");
        this.id = str;
        this.title = str2;
        this.filters = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterToggleGroupModel b(FilterToggleGroupModel filterToggleGroupModel, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterToggleGroupModel.id;
        }
        if ((i & 2) != 0) {
            str2 = filterToggleGroupModel.title;
        }
        if ((i & 4) != 0) {
            list = filterToggleGroupModel.filters;
        }
        return filterToggleGroupModel.a(str, str2, list);
    }

    @NotNull
    public final FilterToggleGroupModel a(@NotNull String id, @NotNull String title, @NotNull List<FilterToggleModel> filters) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, AlertDialogFragment.TITLE);
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new FilterToggleGroupModel(id, title, filters);
    }

    @NotNull
    public final List<FilterToggleModel> c() {
        return this.filters;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterToggleGroupModel)) {
            return false;
        }
        FilterToggleGroupModel filterToggleGroupModel = (FilterToggleGroupModel) other;
        return Intrinsics.areEqual(this.id, filterToggleGroupModel.id) && Intrinsics.areEqual(this.title, filterToggleGroupModel.title) && Intrinsics.areEqual(this.filters, filterToggleGroupModel.filters);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.filters.hashCode();
    }

    @NotNull
    public String toString() {
        return "FilterToggleGroupModel(id=" + this.id + ", title=" + this.title + ", filters=" + this.filters + ")";
    }
}
