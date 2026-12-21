package com.disney.wdpro.ma.support.list_ui.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: MABaseDiffUtilAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0016R\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "delegateAdapterMap", "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "diffUtilItemCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "(Ljava/util/Map;Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MABaseDiffUtilAdapter extends ListAdapter<MADiffUtilAdapterItem, RecyclerView.ViewHolder> {
    private final Map<Integer, DelegateAdapter<?, ?>> delegateAdapterMap;

    public /* synthetic */ MABaseDiffUtilAdapter(Map map, DiffUtil.ItemCallback itemCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? new MADefaultDiffUtilItemCallback() : itemCallback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MABaseDiffUtilAdapter(Map<Integer, DelegateAdapter<?, ?>> delegateAdapterMap, DiffUtil.ItemCallback<MADiffUtilAdapterItem> diffUtilItemCallback) {
        super(diffUtilItemCallback);
        Intrinsics.checkNotNullParameter(delegateAdapterMap, "delegateAdapterMap");
        Intrinsics.checkNotNullParameter(diffUtilItemCallback, "diffUtilItemCallback");
        this.delegateAdapterMap = delegateAdapterMap;
    }

    public int getItemViewType(int position) {
        return ((MADiffUtilAdapterItem) getItem(position)).getViewType();
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DelegateAdapter<?, ?> delegateAdapter = this.delegateAdapterMap.get(Integer.valueOf(viewType));
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = delegateAdapter != null ? delegateAdapter.onCreateViewHolder(parent) : null;
        if (viewHolderOnCreateViewHolder != null) {
            return viewHolderOnCreateViewHolder;
        }
        throw new IllegalArgumentException("Couldn't find adapter delegate to create ViewHolder");
    }

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) throws IllegalDelegateAdapterTypes, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MADiffUtilAdapterItem mADiffUtilAdapterItem = (MADiffUtilAdapterItem) getItem(position);
        DelegateAdapter<?, ?> delegateAdapter = this.delegateAdapterMap.get(Integer.valueOf(mADiffUtilAdapterItem.getViewType()));
        if (delegateAdapter == null) {
            throw new IllegalArgumentException("Couldn't find adapter delegate to create ViewHolder");
        }
        delegateAdapter.onBindViewHolder(holder, mADiffUtilAdapterItem);
        if (Unit.INSTANCE == null) {
            String simpleName = Reflection.getOrCreateKotlinClass(delegateAdapter.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "Not Found";
            }
            throw new IllegalDelegateAdapterTypes(simpleName);
        }
    }
}
