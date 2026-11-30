package com.disney.wdpro.ma.support.adapter;

import androidx.recyclerview.widget.h;
import com.disney.wdpro.ma.support.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Deprecated(message = "Moved to ma-list-ui", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.list_ui.adapter.MADefaultDiffUtilItemCallback", imports = {}))
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/adapter/MADefaultDiffUtilItemCallback;", "Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/ma/support/adapter/model/MADiffUtilAdapterItem;", "<init>", "()V", "oldItem", "newItem", MAAnalyticsSList.EMPTY, "areItemsTheSame", "(Lcom/disney/wdpro/ma/support/adapter/model/MADiffUtilAdapterItem;Lcom/disney/wdpro/ma/support/adapter/model/MADiffUtilAdapterItem;)Z", "areContentsTheSame", "ma-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADefaultDiffUtilItemCallback extends h.f<MADiffUtilAdapterItem> {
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
