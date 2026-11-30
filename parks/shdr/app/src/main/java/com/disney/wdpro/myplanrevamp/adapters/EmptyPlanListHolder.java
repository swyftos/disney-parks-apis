package com.disney.wdpro.myplanrevamp.adapters;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanNoItemLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/EmptyPlanListHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanNoItemLayoutBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanNoItemLayoutBinding;)V", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanNoItemLayoutBinding;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EmptyPlanListHolder extends RecyclerView.ViewHolder {
    private final CellMyplanNoItemLayoutBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyPlanListHolder(CellMyplanNoItemLayoutBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final CellMyplanNoItemLayoutBinding getBinding() {
        return this.binding;
    }
}
