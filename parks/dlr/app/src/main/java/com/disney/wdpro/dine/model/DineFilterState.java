package com.disney.wdpro.dine.model;

import com.disney.wdpro.facility.model.CategoryListItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/model/DineFilterState;", "", "categoryListItem", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "<init>", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)V", "getCategoryListItem", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineFilterState {

    @NotNull
    private final CategoryListItem categoryListItem;

    /* JADX WARN: Illegal instructions before constructor call */
    public DineFilterState() {
        CategoryListItem categoryListItem = null;
        this(categoryListItem, 1, categoryListItem);
    }

    @NotNull
    public final CategoryListItem getCategoryListItem() {
        return this.categoryListItem;
    }

    public DineFilterState(@NotNull CategoryListItem categoryListItem) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        this.categoryListItem = categoryListItem;
    }

    public /* synthetic */ DineFilterState(CategoryListItem categoryListItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            CategoryListItem.Builder builder = new CategoryListItem.Builder();
            com.disney.wdpro.facilityui.model.finderfilter.b bVar = com.disney.wdpro.facilityui.model.finderfilter.b.DINING;
            categoryListItem = builder.id(bVar.getId()).name(bVar.getId()).build();
            Intrinsics.checkNotNullExpressionValue(categoryListItem, "build(...)");
        }
        this(categoryListItem);
    }
}
