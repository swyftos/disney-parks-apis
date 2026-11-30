package com.disney.wdpro.recommender.ui.experiences;

import android.text.Spanned;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/experiences/DisplayableFacetAdapterItem;", "", "title", "", "icon", "Landroid/text/Spanned;", "<init>", "(Ljava/lang/String;Landroid/text/Spanned;)V", "getTitle", "()Ljava/lang/String;", "getIcon", "()Landroid/text/Spanned;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class DisplayableFacetAdapterItem {
    public static final int $stable = 8;

    @Nullable
    private final Spanned icon;

    @NotNull
    private final String title;

    public DisplayableFacetAdapterItem(@NotNull String str, @Nullable Spanned spanned) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.title = str;
        this.icon = spanned;
    }

    public static /* synthetic */ DisplayableFacetAdapterItem copy$default(DisplayableFacetAdapterItem displayableFacetAdapterItem, String str, Spanned spanned, int i, Object obj) {
        if ((i & 1) != 0) {
            str = displayableFacetAdapterItem.title;
        }
        if ((i & 2) != 0) {
            spanned = displayableFacetAdapterItem.icon;
        }
        return displayableFacetAdapterItem.copy(str, spanned);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Spanned getIcon() {
        return this.icon;
    }

    @NotNull
    public final DisplayableFacetAdapterItem copy(@NotNull String title, @Nullable Spanned icon) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new DisplayableFacetAdapterItem(title, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayableFacetAdapterItem)) {
            return false;
        }
        DisplayableFacetAdapterItem displayableFacetAdapterItem = (DisplayableFacetAdapterItem) other;
        return Intrinsics.areEqual(this.title, displayableFacetAdapterItem.title) && Intrinsics.areEqual(this.icon, displayableFacetAdapterItem.icon);
    }

    @Nullable
    public final Spanned getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Spanned spanned = this.icon;
        return iHashCode + (spanned == null ? 0 : spanned.hashCode());
    }

    @NotNull
    public String toString() {
        return "DisplayableFacetAdapterItem(title=" + this.title + ", icon=" + ((Object) this.icon) + ")";
    }
}
