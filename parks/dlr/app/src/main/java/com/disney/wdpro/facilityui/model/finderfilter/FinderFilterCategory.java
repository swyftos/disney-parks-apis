package com.disney.wdpro.facilityui.model.finderfilter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.model.finderfilter.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/h;", "Lcom/disney/wdpro/support/filter/e;", "", "categoryKey", "categoryId", "", "isMultipleSelectionAllowed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "()Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategoryKey", "a", "Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FinderFilterCategory implements com.disney.wdpro.support.filter.e {

    @NotNull
    private final String categoryId;

    @NotNull
    private final String categoryKey;
    private final boolean isMultipleSelectionAllowed;

    public FinderFilterCategory(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "categoryKey");
        Intrinsics.checkNotNullParameter(str2, "categoryId");
        this.categoryKey = str;
        this.categoryId = str2;
        this.isMultipleSelectionAllowed = z;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderFilterCategory)) {
            return false;
        }
        FinderFilterCategory finderFilterCategory = (FinderFilterCategory) other;
        return Intrinsics.areEqual(this.categoryKey, finderFilterCategory.categoryKey) && Intrinsics.areEqual(this.categoryId, finderFilterCategory.categoryId) && this.isMultipleSelectionAllowed == finderFilterCategory.isMultipleSelectionAllowed;
    }

    public int hashCode() {
        return (((this.categoryKey.hashCode() * 31) + this.categoryId.hashCode()) * 31) + Boolean.hashCode(this.isMultipleSelectionAllowed);
    }

    /* JADX INFO: renamed from: isMultipleSelectionAllowed, reason: from getter */
    public boolean getIsMultipleSelectionAllowed() {
        return this.isMultipleSelectionAllowed;
    }

    @NotNull
    public String toString() {
        return "FinderFilterCategory(categoryKey=" + this.categoryKey + ", categoryId=" + this.categoryId + ", isMultipleSelectionAllowed=" + this.isMultipleSelectionAllowed + ")";
    }
}
