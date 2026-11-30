package com.disney.wdpro.tangram.structure.cell;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.core.adapter.BinderViewHolder;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.StructuralCell;
import com.disney.wdpro.tangram.structure.view.SupportRecycle;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 1*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004:\u000212B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u001e\u001a\u00020\u001f2\u0016\u0010\u0014\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u000f0 2\u0006\u0010!\u001a\u00020\bH\u0016J\"\u0010\"\u001a\u00020\u001f2\u0018\u0010\u0014\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u000f\u0018\u00010 H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0013\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00028\u0000¢\u0006\u0002\u0010'J\u001d\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\bH\u0016¢\u0006\u0002\u0010*J\u0015\u0010+\u001a\u00020\u001f2\u0006\u0010&\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'J&\u0010,\u001a\u0004\u0018\u00010\u00022\u0012\u0010-\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000f2\u0006\u0010.\u001a\u00020/H\u0007J\u0010\u00100\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/H\u0007R\u001a\u0010\u0007\u001a\u00020\bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u000f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R!\u0010\u0014\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R$\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u00063"}, d2 = {"Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell;", "T", "Landroid/view/View;", "Lcom/disney/wdpro/tangram/structure/StructuralCell;", "Lcom/disney/wdpro/tangram/structure/cell/CardAgency;", "<init>", "()V", "wrapperCardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getWrapperCardData", "()Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "setWrapperCardData", "(Lcom/disney/wdpro/tangram/config/model/SegmentBean;)V", "mCells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "getMCells", "()Ljava/util/List;", "setMCells", "(Ljava/util/List;)V", "cells", "getCells", "mHeader", "getMHeader", "()Lcom/disney/wdpro/tangram/structure/BaseCell;", "setMHeader", "(Lcom/disney/wdpro/tangram/structure/BaseCell;)V", "mFooter", "getMFooter", "setMFooter", "initWrapper", "", "", "cardData", "setCells", "parseStyleBySelf", "", "initView", "view", "(Landroid/view/View;)V", "initWrapperView", "wrapperView", "(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/SegmentBean;)V", "beforeUnBindView", "getViewFromRecycler", "cell", "parent", "Landroid/view/ViewGroup;", "recyclerView", "Companion", "WrapperNestAdapter", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseWrapperCell<T extends View> extends StructuralCell<T> implements CardAgency {
    public static final String SUFFIX_KEY = "_T_CELL_WRAPPER";
    private final List<BaseCell<? extends View>> cells;
    private List<BaseCell<? extends View>> mCells;
    private BaseCell<? extends View> mFooter;
    private BaseCell<? extends View> mHeader;
    protected SegmentBean wrapperCardData;

    @NBSInstrumented
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0002*\u00020\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00050\u0004B)\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u001c\u0010\u0017\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016J\u001c\u0010\u0019\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016J\u001c\u0010\u001a\u001a\u00020\u00132\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell$WrapperNestAdapter;", "C", "V", "Landroid/view/View;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/tangram/core/adapter/BinderViewHolder;", "groupBasicAdapter", "Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "", "wrapperCell", "Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell;", "<init>", "(Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell;)V", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "onBindViewHolder", "", "binderViewHolder", "getItemViewType", "getItemCount", "onViewRecycled", "holder", "onViewAttachedToWindow", "onViewDetachedFromWindow", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class WrapperNestAdapter<C, V extends View> extends RecyclerView.Adapter {
        private final GroupBasicAdapter<Object, Object> groupBasicAdapter;
        private final BaseWrapperCell<V> wrapperCell;

        public WrapperNestAdapter(GroupBasicAdapter<Object, Object> groupBasicAdapter, BaseWrapperCell<V> wrapperCell) {
            Intrinsics.checkNotNullParameter(groupBasicAdapter, "groupBasicAdapter");
            Intrinsics.checkNotNullParameter(wrapperCell, "wrapperCell");
            this.groupBasicAdapter = groupBasicAdapter;
            this.wrapperCell = wrapperCell;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.wrapperCell.getCells().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return this.groupBasicAdapter.getItemType(this.wrapperCell.getCells().get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i);
            onBindViewHolder((BinderViewHolder) viewHolder, i);
        }

        public void onBindViewHolder(BinderViewHolder<C, V> binderViewHolder, int position) {
            Intrinsics.checkNotNullParameter(binderViewHolder, "binderViewHolder");
            BaseCell baseCell = (BaseCell) CollectionsKt.getOrNull(this.wrapperCell.getCells(), position);
            if (baseCell == null) {
                return;
            }
            binderViewHolder.bind(baseCell);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public BinderViewHolder<C, V> onCreateViewHolder(ViewGroup viewGroup, int position) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            BinderViewHolder<C, V> binderViewHolder = (BinderViewHolder<C, V>) this.groupBasicAdapter.onCreateViewHolder(viewGroup, position);
            Intrinsics.checkNotNull(binderViewHolder, "null cannot be cast to non-null type com.disney.wdpro.tangram.core.adapter.BinderViewHolder<C of com.disney.wdpro.tangram.structure.cell.BaseWrapperCell.WrapperNestAdapter, V of com.disney.wdpro.tangram.structure.cell.BaseWrapperCell.WrapperNestAdapter>");
            return binderViewHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewAttachedToWindow(BinderViewHolder<C, V> holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewAttachedToWindow((RecyclerView.ViewHolder) holder);
            holder.viewAttachedFromWindow();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewDetachedFromWindow(BinderViewHolder<C, V> holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onViewDetachedFromWindow((RecyclerView.ViewHolder) holder);
            holder.viewDetachedFromWindow();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(BinderViewHolder<C, V> holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.groupBasicAdapter.onViewRecycled((BinderViewHolder<Object, ? extends View>) holder);
        }
    }

    public BaseWrapperCell() {
        ArrayList arrayList = new ArrayList();
        this.mCells = arrayList;
        this.cells = arrayList;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void beforeUnBindView(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.beforeUnBindView(view);
        if (view instanceof ViewGroup) {
            recyclerView((ViewGroup) view);
        }
    }

    @Override // com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return CardAgency.DefaultImpls.getCardStyle(this);
    }

    public final List<BaseCell<? extends View>> getCells() {
        return this.cells;
    }

    public final List<BaseCell<? extends View>> getMCells() {
        return this.mCells;
    }

    public final BaseCell<? extends View> getMFooter() {
        return this.mFooter;
    }

    public final BaseCell<? extends View> getMHeader() {
        return this.mHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View getViewFromRecycler(BaseCell<? extends View> cell, ViewGroup parent) {
        ServiceManager serviceManager;
        GroupBasicAdapter groupBasicAdapter;
        ServiceManager serviceManager2;
        RecyclerView.RecycledViewPool recycledViewPool;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (cell == null || (serviceManager = cell.getServiceManager()) == null || (groupBasicAdapter = (GroupBasicAdapter) serviceManager.getService(GroupBasicAdapter.class)) == null || (serviceManager2 = cell.getServiceManager()) == null || (recycledViewPool = (RecyclerView.RecycledViewPool) serviceManager2.getService(RecyclerView.RecycledViewPool.class)) == null) {
            return null;
        }
        int itemType = groupBasicAdapter.getItemType(cell);
        BinderViewHolder<?, ?> binderViewHolder = (BinderViewHolder) recycledViewPool.getRecycledView(itemType);
        if (binderViewHolder == null) {
            binderViewHolder = (BinderViewHolder) groupBasicAdapter.createViewHolder(parent, itemType);
        }
        binderViewHolder.bind(cell);
        if (parent instanceof SupportRecycle) {
            ((SupportRecycle) parent).getMViewHolders().add(binderViewHolder);
        }
        return binderViewHolder.itemView;
    }

    protected final SegmentBean getWrapperCardData() {
        SegmentBean segmentBean = this.wrapperCardData;
        if (segmentBean != null) {
            return segmentBean;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wrapperCardData");
        return null;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public final void initView(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initWrapperView(view, getWrapperCardData());
    }

    public void initWrapper(List<? extends BaseCell<? extends View>> cells, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.mCells.addAll(cells);
        setWrapperCardData(cardData);
    }

    public void initWrapperView(T wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell
    public boolean parseStyleBySelf() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void recyclerView(ViewGroup parent) {
        ServiceManager serviceManager;
        RecyclerView.RecycledViewPool recycledViewPool;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent instanceof SupportRecycle) {
            SupportRecycle supportRecycle = (SupportRecycle) parent;
            if (supportRecycle.getMViewHolders().isEmpty() || (serviceManager = getServiceManager()) == null || (recycledViewPool = (RecyclerView.RecycledViewPool) serviceManager.getService(RecyclerView.RecycledViewPool.class)) == null) {
                return;
            }
            for (BinderViewHolder<?, ?> binderViewHolder : supportRecycle.getMViewHolders()) {
                binderViewHolder.unbind();
                parent.removeView(binderViewHolder.itemView);
                recycledViewPool.putRecycledView(binderViewHolder);
            }
            supportRecycle.getMViewHolders().clear();
        }
    }

    public void setCells(List<? extends BaseCell<? extends View>> cells) {
        this.mCells.clear();
        List<? extends BaseCell<? extends View>> list = cells;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.mCells.addAll(list);
    }

    public final void setMCells(List<BaseCell<? extends View>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mCells = list;
    }

    public final void setMFooter(BaseCell<? extends View> baseCell) {
        this.mFooter = baseCell;
    }

    public final void setMHeader(BaseCell<? extends View> baseCell) {
        this.mHeader = baseCell;
    }

    protected final void setWrapperCardData(SegmentBean segmentBean) {
        Intrinsics.checkNotNullParameter(segmentBean, "<set-?>");
        this.wrapperCardData = segmentBean;
    }
}
