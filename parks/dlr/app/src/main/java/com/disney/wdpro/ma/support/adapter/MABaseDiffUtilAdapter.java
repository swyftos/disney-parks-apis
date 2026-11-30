package com.disney.wdpro.ma.support.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Deprecated(message = "Moved to ma-list-ui", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter", imports = {}))
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B3\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/adapter/MABaseDiffUtilAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/ma/support/adapter/model/MADiffUtilAdapterItem;", "Landroidx/recyclerview/widget/RecyclerView$g0;", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapterMap", "Landroidx/recyclerview/widget/h$f;", "diffUtilItemCallback", "<init>", "(Ljava/util/Map;Landroidx/recyclerview/widget/h$f;)V", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", MAAnalyticsSList.EMPTY, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Ljava/util/Map;", "ma-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MABaseDiffUtilAdapter extends r<MADiffUtilAdapterItem, RecyclerView.g0> {

    @NotNull
    private final Map<Integer, c<?, ?>> delegateAdapterMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MABaseDiffUtilAdapter(@NotNull Map<Integer, c<?, ?>> map, @NotNull h.f<MADiffUtilAdapterItem> fVar) {
        super(fVar);
        Intrinsics.checkNotNullParameter(map, "delegateAdapterMap");
        Intrinsics.checkNotNullParameter(fVar, "diffUtilItemCallback");
        this.delegateAdapterMap = map;
    }

    public int getItemViewType(int position) {
        return ((MADiffUtilAdapterItem) getItem(position)).getViewType();
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) throws IllegalDelegateAdapterTypes, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MADiffUtilAdapterItem mADiffUtilAdapterItem = (MADiffUtilAdapterItem) getItem(position);
        c<?, ?> cVar = this.delegateAdapterMap.get(Integer.valueOf(mADiffUtilAdapterItem.getViewType()));
        if (cVar == null) {
            throw new IllegalArgumentException("Couldn't find adapter delegate to create ViewHolder");
        }
        cVar.onBindViewHolder(holder, mADiffUtilAdapterItem);
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) throws IllegalArgumentException {
        RecyclerView.g0 g0VarOnCreateViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        c<?, ?> cVar = this.delegateAdapterMap.get(Integer.valueOf(viewType));
        if (cVar == null || (g0VarOnCreateViewHolder = cVar.onCreateViewHolder(parent)) == null) {
            throw new IllegalArgumentException("Couldn't find adapter delegate to create ViewHolder");
        }
        return g0VarOnCreateViewHolder;
    }

    public /* synthetic */ MABaseDiffUtilAdapter(Map map, h.f fVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? new MADefaultDiffUtilItemCallback() : fVar);
    }
}
