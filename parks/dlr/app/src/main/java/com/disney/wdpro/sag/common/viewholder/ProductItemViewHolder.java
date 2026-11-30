package com.disney.wdpro.sag.common.viewholder;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.databinding.ItemScanngoProductComposeBinding;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00128\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/common/viewholder/ProductItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;", "binding", "Landroid/view/ViewGroup;", "parentView", "", "firstItemIndex", "<init>", "(Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;Landroid/view/ViewGroup;I)V", "", "productName", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "getContentDescriptionForProductSku$scan_and_go_lib_release", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getContentDescriptionForProductSku", "Lcom/disney/wdpro/sag/databinding/ItemScanngoProductComposeBinding;", "I", "Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "Landroidx/recyclerview/widget/RecyclerView$h;", "getAdapter", "()Landroidx/recyclerview/widget/RecyclerView$h;", "getPositionInList", "()I", "positionInList", "getItemCountForAccessibility", "itemCountForAccessibility", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class ProductItemViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @Nullable
    private final RecyclerView.h<RecyclerView.g0> adapter;

    @NotNull
    private final ItemScanngoProductComposeBinding binding;
    private final int firstItemIndex;

    public /* synthetic */ ProductItemViewHolder(ItemScanngoProductComposeBinding itemScanngoProductComposeBinding, ViewGroup viewGroup, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(itemScanngoProductComposeBinding, viewGroup, (i2 & 4) != 0 ? 0 : i);
    }

    private final int getPositionInList() {
        return (getAdapterPosition() - this.firstItemIndex) + 1;
    }

    @Nullable
    protected final RecyclerView.h<RecyclerView.g0> getAdapter() {
        return this.adapter;
    }

    @NotNull
    public final String getContentDescriptionForProductSku$scan_and_go_lib_release(@NotNull String productName, @NotNull String sku) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        StringBuilder sb = new StringBuilder();
        if (getPositionInList() == 1) {
            sb.append(this.binding.getRoot().getResources().getQuantityString(R.plurals.scanngo_accessibility_item_count, getItemCountForAccessibility(), Integer.valueOf(getItemCountForAccessibility())));
            sb.append(", ");
        }
        sb.append(this.binding.getRoot().getResources().getString(R.string.scanngo_accessibility_number_of_count, Integer.valueOf(getPositionInList()), Integer.valueOf(getItemCountForAccessibility()), productName, sku));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public abstract int getItemCountForAccessibility();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductItemViewHolder(@NotNull ItemScanngoProductComposeBinding itemScanngoProductComposeBinding, @NotNull ViewGroup viewGroup, int i) {
        super(itemScanngoProductComposeBinding.getRoot());
        Intrinsics.checkNotNullParameter(itemScanngoProductComposeBinding, "binding");
        Intrinsics.checkNotNullParameter(viewGroup, "parentView");
        this.binding = itemScanngoProductComposeBinding;
        this.firstItemIndex = i;
        RecyclerView recyclerView = viewGroup instanceof RecyclerView ? (RecyclerView) viewGroup : null;
        this.adapter = recyclerView != null ? recyclerView.getAdapter() : null;
    }
}
