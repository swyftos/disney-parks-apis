package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.childpermission.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionScreenEmptyViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenEmptyViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenEmptyViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenViewRM;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "childPermissionEmptyViewRM", "ViewHolder", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChildPermissionScreenEmptyViewDA implements DelegateAdapter<ViewHolder, ChildPermissionScreenViewRM> {
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public void onBindViewHolder(ViewHolder holder, ChildPermissionScreenViewRM childPermissionEmptyViewRM) {
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    /* JADX INFO: compiled from: ChildPermissionScreenEmptyViewDA.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenEmptyViewDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenEmptyViewDA;Landroid/view/ViewGroup;)V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ ChildPermissionScreenEmptyViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChildPermissionScreenEmptyViewDA childPermissionScreenEmptyViewDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.child_permission_pd_empty_view, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = childPermissionScreenEmptyViewDA;
        }
    }
}
