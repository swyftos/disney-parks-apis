package com.go.disney.disneycruise.athome.adapter;

import androidx.recyclerview.widget.DiffUtil;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferenceCenterDiffCallback.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/PreferenceCenterDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "oldList", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "newList", AnalyticsConstants.WEB_FLOW_ERROR, "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "areItemsTheSame", "oldItemPosition", "", "newItemPosition", "getOldListSize", "getNewListSize", "areContentsTheSame", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PreferenceCenterDiffCallback extends DiffUtil.Callback {
    public static final int $stable = 8;
    private final boolean error;
    private final List<RecyclerViewType> newList;
    private final List<RecyclerViewType> oldList;

    public PreferenceCenterDiffCallback(List<? extends RecyclerViewType> list, List<? extends RecyclerViewType> list2, boolean z) {
        Intrinsics.checkNotNullParameter(list, "oldList");
        Intrinsics.checkNotNullParameter(list2, "newList");
        this.oldList = list;
        this.newList = list2;
        this.error = z;
    }

    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        return this.oldList.get(oldItemPosition).getViewType() == this.newList.get(newItemPosition).getViewType();
    }

    public int getOldListSize() {
        return this.oldList.size();
    }

    public int getNewListSize() {
        return this.newList.size();
    }

    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        RecyclerViewType recyclerViewType = this.oldList.get(oldItemPosition);
        RecyclerViewType recyclerViewType2 = this.newList.get(newItemPosition);
        if (recyclerViewType.getViewType() != 107 || recyclerViewType2.getViewType() != 107) {
            return recyclerViewType.getViewType() == recyclerViewType2.getViewType();
        }
        if (this.error) {
            return false;
        }
        return Intrinsics.areEqual(recyclerViewType, recyclerViewType2);
    }
}
