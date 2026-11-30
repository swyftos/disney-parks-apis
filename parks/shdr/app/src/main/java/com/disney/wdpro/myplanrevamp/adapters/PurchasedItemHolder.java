package com.disney.wdpro.myplanrevamp.adapters;

import android.view.View;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanPurchasedItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/PurchasedItemHolder;", "Lcom/disney/wdpro/myplanrevamp/adapters/BaseItemHolder;", "Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanPurchasedItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanPurchasedItemBinding;)V", "upLine", "Landroid/view/View;", "getUpLine", "()Landroid/view/View;", "downLine", "getDownLine", "indexCardView", "Landroidx/cardview/widget/CardView;", "getIndexCardView", "()Landroidx/cardview/widget/CardView;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PurchasedItemHolder extends BaseItemHolder<CellMyplanPurchasedItemBinding> {
    private final View downLine;
    private final CardView indexCardView;
    private final View upLine;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchasedItemHolder(CellMyplanPurchasedItemBinding binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        View upLine = binding.upLine;
        Intrinsics.checkNotNullExpressionValue(upLine, "upLine");
        this.upLine = upLine;
        View downLine = binding.downLine;
        Intrinsics.checkNotNullExpressionValue(downLine, "downLine");
        this.downLine = downLine;
        CardView itemIndexCardView = binding.itemIndexCardView;
        Intrinsics.checkNotNullExpressionValue(itemIndexCardView, "itemIndexCardView");
        this.indexCardView = itemIndexCardView;
    }

    @Override // com.disney.wdpro.myplanrevamp.adapters.BaseItemHolder
    public View getDownLine() {
        return this.downLine;
    }

    @Override // com.disney.wdpro.myplanrevamp.adapters.BaseItemHolder
    public CardView getIndexCardView() {
        return this.indexCardView;
    }

    @Override // com.disney.wdpro.myplanrevamp.adapters.BaseItemHolder
    public View getUpLine() {
        return this.upLine;
    }
}
