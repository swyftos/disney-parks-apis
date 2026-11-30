package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor;

import androidx.recyclerview.widget.DiffUtil;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/ReviewAndConfirmDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmItem$GuestInfo;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReviewAndConfirmDiffCallback extends DiffUtil.ItemCallback {
    public static final ReviewAndConfirmDiffCallback INSTANCE = new ReviewAndConfirmDiffCallback();

    private ReviewAndConfirmDiffCallback() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areContentsTheSame(SHDRReviewAndConfirmItem.GuestInfo oldItem, SHDRReviewAndConfirmItem.GuestInfo newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public boolean areItemsTheSame(SHDRReviewAndConfirmItem.GuestInfo oldItem, SHDRReviewAndConfirmItem.GuestInfo newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getId(), newItem.getId());
    }
}
