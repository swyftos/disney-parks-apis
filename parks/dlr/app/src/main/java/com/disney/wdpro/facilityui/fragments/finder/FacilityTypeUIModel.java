package com.disney.wdpro.facilityui.fragments.finder;

import com.disney.wdpro.facility.model.CategoryListItem;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.finder.n, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0014B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/finder/n;", "Lcom/disney/wdpro/commons/adapter/g;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "category", "<init>", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)V", "", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "a", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FacilityTypeUIModel implements com.disney.wdpro.commons.adapter.g, Serializable {
    public static final int FACILITY_VIEW_TYPE = 9000;

    @NotNull
    private final CategoryListItem category;

    public FacilityTypeUIModel(@NotNull CategoryListItem categoryListItem) {
        Intrinsics.checkNotNullParameter(categoryListItem, "category");
        this.category = categoryListItem;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CategoryListItem getCategory() {
        return this.category;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FacilityTypeUIModel) && Intrinsics.areEqual(this.category, ((FacilityTypeUIModel) other).category);
    }

    public int getViewType() {
        return 9000;
    }

    public int hashCode() {
        return this.category.hashCode();
    }

    @NotNull
    public String toString() {
        return "FacilityTypeUIModel(category=" + this.category + ")";
    }
}
