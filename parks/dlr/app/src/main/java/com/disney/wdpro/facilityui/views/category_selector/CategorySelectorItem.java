package com.disney.wdpro.facilityui.views.category_selector;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.views.category_selector.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\nR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/views/category_selector/e;", "", "", "categoryIcon", "categoryName", "", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "Z", "c", "()Z", "d", "(Z)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CategorySelectorItem {

    @NotNull
    private final String categoryIcon;

    @NotNull
    private final String categoryName;
    private boolean isSelected;

    public CategorySelectorItem(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "categoryIcon");
        Intrinsics.checkNotNullParameter(str2, "categoryName");
        this.categoryIcon = str;
        this.categoryName = str2;
        this.isSelected = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCategoryIcon() {
        return this.categoryIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void d(boolean z) {
        this.isSelected = z;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategorySelectorItem)) {
            return false;
        }
        CategorySelectorItem categorySelectorItem = (CategorySelectorItem) other;
        return Intrinsics.areEqual(this.categoryIcon, categorySelectorItem.categoryIcon) && Intrinsics.areEqual(this.categoryName, categorySelectorItem.categoryName) && this.isSelected == categorySelectorItem.isSelected;
    }

    public int hashCode() {
        return (((this.categoryIcon.hashCode() * 31) + this.categoryName.hashCode()) * 31) + Boolean.hashCode(this.isSelected);
    }

    @NotNull
    public String toString() {
        return "CategorySelectorItem(categoryIcon=" + this.categoryIcon + ", categoryName=" + this.categoryName + ", isSelected=" + this.isSelected + ")";
    }
}
