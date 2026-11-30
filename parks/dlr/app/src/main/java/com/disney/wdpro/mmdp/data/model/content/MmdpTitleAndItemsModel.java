package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0086\u0002J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\rHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpTitleAndItemsModel;", "", "title", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "items", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;)V", "getTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getItems", "()Ljava/util/List;", "size", "", "getSize", "()I", "get", "index", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpTitleAndItemsModel {

    @NotNull
    private final List<MmdpAccessibilityText> items;

    @NotNull
    private final MmdpAccessibilityText title;

    public MmdpTitleAndItemsModel(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull List<MmdpAccessibilityText> list) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "title");
        Intrinsics.checkNotNullParameter(list, "items");
        this.title = mmdpAccessibilityText;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpTitleAndItemsModel copy$default(MmdpTitleAndItemsModel mmdpTitleAndItemsModel, MmdpAccessibilityText mmdpAccessibilityText, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpTitleAndItemsModel.title;
        }
        if ((i & 2) != 0) {
            list = mmdpTitleAndItemsModel.items;
        }
        return mmdpTitleAndItemsModel.copy(mmdpAccessibilityText, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    @NotNull
    public final List<MmdpAccessibilityText> component2() {
        return this.items;
    }

    @NotNull
    public final MmdpTitleAndItemsModel copy(@NotNull MmdpAccessibilityText title, @NotNull List<MmdpAccessibilityText> items) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(items, "items");
        return new MmdpTitleAndItemsModel(title, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpTitleAndItemsModel)) {
            return false;
        }
        MmdpTitleAndItemsModel mmdpTitleAndItemsModel = (MmdpTitleAndItemsModel) other;
        return Intrinsics.areEqual(this.title, mmdpTitleAndItemsModel.title) && Intrinsics.areEqual(this.items, mmdpTitleAndItemsModel.items);
    }

    @NotNull
    public final MmdpAccessibilityText get(int index) {
        return this.items.get(index);
    }

    @NotNull
    public final List<MmdpAccessibilityText> getItems() {
        return this.items;
    }

    public final int getSize() {
        return this.items.size();
    }

    @NotNull
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpTitleAndItemsModel(title=" + this.title + ", items=" + this.items + ")";
    }
}
