package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.dlog.DLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: ProfileRecyclerViewAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "()V", "onCreateViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "viewType", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ProfileRecyclerViewAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    @Override // com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
            Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "{\n            super.onCr…rent, viewType)\n        }");
            return viewHolderOnCreateViewHolder;
        } catch (IllegalStateException e) {
            DLog.e(e.getMessage(), new Object[0]);
            View view = LayoutInflater.from(parent.getContext()).inflate(viewType, parent);
            Intrinsics.checkNotNullExpressionValue(view, "view");
            return new EmptyViewHolder(view);
        }
    }
}
