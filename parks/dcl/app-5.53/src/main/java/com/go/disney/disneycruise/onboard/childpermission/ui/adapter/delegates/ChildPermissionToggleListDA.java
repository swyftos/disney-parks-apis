package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.onboard.childpermission.R;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionListAdapter;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsScreen;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPermissionToggleListDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0018\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J \u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016J\u0006\u0010\u0017\u001a\u00020\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListRM;", "delegateClickEventListener", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;)V", "getDelegateClickEventListener", "()Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "adapter", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter;", "getAdapter", "()Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter;", "setAdapter", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "childPermissionToggleListRM", "notifyUi", "ViewHolder", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionToggleListDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionToggleListDA.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class ChildPermissionToggleListDA implements DelegateAdapter<ViewHolder, ChildPermissionToggleListRM> {
    public static final int TOGGLE_CHANGE_EVENT = 0;
    private ChildPermissionListAdapter adapter;
    private final DelegateClickEventListener delegateClickEventListener;

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public ChildPermissionToggleListDA(DelegateClickEventListener delegateClickEventListener) {
        Intrinsics.checkNotNullParameter(delegateClickEventListener, "delegateClickEventListener");
        this.delegateClickEventListener = delegateClickEventListener;
    }

    public final DelegateClickEventListener getDelegateClickEventListener() {
        return this.delegateClickEventListener;
    }

    public final ChildPermissionListAdapter getAdapter() {
        return this.adapter;
    }

    public final void setAdapter(ChildPermissionListAdapter childPermissionListAdapter) {
        this.adapter = childPermissionListAdapter;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, ChildPermissionToggleListRM childPermissionToggleListRM) {
        ChildPermissionsScreen.Apps item;
        if (childPermissionToggleListRM == null || (item = childPermissionToggleListRM.getItem()) == null || holder == null) {
            return;
        }
        holder.bind(item);
    }

    /* JADX INFO: compiled from: ChildPermissionToggleListDA.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\fH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/ChildPermissionListAdapter$UpdateToggleListener;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleListDA;Landroid/view/ViewGroup;)V", "getParent", "()Landroid/view/ViewGroup;", "childPermissionsRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "bind", "", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "updateMainToggle", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder implements ChildPermissionListAdapter.UpdateToggleListener {
        private RecyclerView childPermissionsRecyclerView;
        private final ViewGroup parent;
        final /* synthetic */ ChildPermissionToggleListDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ChildPermissionToggleListDA childPermissionToggleListDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.child_permissions_child_list, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = childPermissionToggleListDA;
            this.parent = viewGroup;
            RecyclerView recyclerViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.set_child_permissions_rv);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.childPermissionsRecyclerView = recyclerViewFindViewById;
        }

        public final ViewGroup getParent() {
            return this.parent;
        }

        public final void bind(ChildPermissionsScreen.Apps item) {
            Intrinsics.checkNotNullParameter(item, "item");
            RecyclerView recyclerView = this.childPermissionsRecyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            this.this$0.setAdapter(new ChildPermissionListAdapter(this, item.getGuests()));
            this.childPermissionsRecyclerView.setAdapter(this.this$0.getAdapter());
        }

        @Override // com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionListAdapter.UpdateToggleListener
        public void updateMainToggle() {
            this.this$0.getDelegateClickEventListener().onClickEvent(0, null);
        }
    }

    public final void notifyUi() {
        ChildPermissionListAdapter childPermissionListAdapter = this.adapter;
        if (childPermissionListAdapter != null) {
            childPermissionListAdapter.notifyDataSetChanged();
        }
    }
}
