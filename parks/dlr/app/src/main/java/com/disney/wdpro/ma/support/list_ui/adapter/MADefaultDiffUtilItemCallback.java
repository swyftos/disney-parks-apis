package com.disney.wdpro.ma.support.list_ui.adapter;

import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MADefaultDiffUtilItemCallback;", "Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "()V", "oldItem", "newItem", "", "areItemsTheSame", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "areContentsTheSame", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADefaultDiffUtilItemCallback extends androidx.recyclerview.widget.h.f<MADiffUtilAdapterItem> {
    @Inject
    public MADefaultDiffUtilItemCallback() {
    }

    public boolean areContentsTheSame(@NotNull MADiffUtilAdapterItem oldItem, @NotNull MADiffUtilAdapterItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.compareContentTo(newItem);
    }

    public boolean areItemsTheSame(@NotNull MADiffUtilAdapterItem oldItem, @NotNull MADiffUtilAdapterItem newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.isTheSameAs(newItem);
    }
}
