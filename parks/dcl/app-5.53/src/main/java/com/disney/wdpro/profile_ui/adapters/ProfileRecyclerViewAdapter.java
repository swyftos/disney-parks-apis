package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileRecyclerViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "()V", "onCreateViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class ProfileRecyclerViewAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    @Override // com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
            Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "{\n            super.onCr…rent, viewType)\n        }");
            return viewHolderOnCreateViewHolder;
        } catch (IllegalStateException e) {
            DLog.e(e.getMessage(), new Object[0]);
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(viewType, parent);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
            return new EmptyViewHolder(viewInflate);
        }
    }
}
