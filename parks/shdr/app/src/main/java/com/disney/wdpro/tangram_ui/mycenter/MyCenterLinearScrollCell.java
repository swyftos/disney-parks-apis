package com.disney.wdpro.tangram_ui.mycenter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.R;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.adapter.BinderViewHolder;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.cell.BaseWrapperCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010)\u001a\u00020*H\u0016J\"\u0010+\u001a\u00020*2\u0018\u0010,\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010/0.\u0018\u00010-H\u0017J\u000e\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u0012J\u0018\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020\u00022\u0006\u0010<\u001a\u00020=H\u0016J\u0018\u0010>\u001a\u00020*2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020AH\u0016J\u0018\u0010B\u001a\u00020*2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020*2\u0006\u0010?\u001a\u00020\u0002H\u0016J\"\u0010F\u001a\u00020\u00062\u0006\u0010G\u001a\u00020/2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010H\u001a\u00020\u0012H\u0016J\u0010\u0010I\u001a\u00020*2\u0006\u0010?\u001a\u00020\u0002H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0018\u00010\fR\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\u001a\u0010 \u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001b\u00100\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006K"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell;", "Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell;", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollView;", "<init>", "()V", "hasIndicator", "", "getHasIndicator", "()Z", "setHasIndicator", "(Z)V", "linearScrollAdapter", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell$LinearScrollAdapter;", "getLinearScrollAdapter", "()Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell$LinearScrollAdapter;", "setLinearScrollAdapter", "(Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell$LinearScrollAdapter;)V", "maxRows", "", "getMaxRows", "()I", "setMaxRows", "(I)V", "bgColor", "getBgColor", "setBgColor", "hGap", "getHGap", "setHGap", "marginGap", "getMarginGap", "setMarginGap", "retainScrollState", "getRetainScrollState", "setRetainScrollState", "viewSavedState", "Landroid/os/Parcelable;", "getViewSavedState", "()Landroid/os/Parcelable;", "setViewSavedState", "(Landroid/os/Parcelable;)V", "onAdded", "", "setCells", "cells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "Landroid/view/View;", "adapter", "Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "getAdapter", "()Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "recycledViewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "getRecycledViewPool", "()Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "getMapperPosition", "rawPosition", "initWrapperView", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "parseCellViewStyle", "view", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "unbindView", "onClickHandle", "targetView", "eventType", "dynamicBackgroundConfiguration", "LinearScrollAdapter", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterLinearScrollCell extends BaseWrapperCell<MyCenterLinearScrollView> {
    private int bgColor;
    private int hGap;
    private LinearScrollAdapter linearScrollAdapter;
    private int marginGap;
    private int maxRows;
    private Parcelable viewSavedState;
    private boolean hasIndicator = true;
    private boolean retainScrollState = true;

    @NBSInstrumented
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell$LinearScrollAdapter;", "Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell$WrapperNestAdapter;", "", "Landroid/view/View;", "groupBasicAdapter", "Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "<init>", "(Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell;Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;)V", "onBindViewHolder", "", "binderViewHolder", "Lcom/disney/wdpro/tangram/core/adapter/BinderViewHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class LinearScrollAdapter extends BaseWrapperCell.WrapperNestAdapter<Object, View> {
        private final GroupBasicAdapter<Object, Object> groupBasicAdapter;
        final /* synthetic */ MyCenterLinearScrollCell this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinearScrollAdapter(MyCenterLinearScrollCell myCenterLinearScrollCell, GroupBasicAdapter<Object, Object> groupBasicAdapter) {
            super(groupBasicAdapter, myCenterLinearScrollCell);
            Intrinsics.checkNotNullParameter(groupBasicAdapter, "groupBasicAdapter");
            this.this$0 = myCenterLinearScrollCell;
            Intrinsics.checkNotNull(myCenterLinearScrollCell, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.cell.BaseWrapperCell<android.view.View>");
            this.groupBasicAdapter = groupBasicAdapter;
        }

        @Override // com.disney.wdpro.tangram.structure.cell.BaseWrapperCell.WrapperNestAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i);
            onBindViewHolder((BinderViewHolder<Object, View>) viewHolder, i);
        }

        @Override // com.disney.wdpro.tangram.structure.cell.BaseWrapperCell.WrapperNestAdapter
        public void onBindViewHolder(BinderViewHolder<Object, View> binderViewHolder, int position) {
            Intrinsics.checkNotNullParameter(binderViewHolder, "binderViewHolder");
            int mapperPosition = this.this$0.getMapperPosition(position);
            binderViewHolder.bind(this.this$0.getMCells().get(mapperPosition));
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(binderViewHolder.itemView.getLayoutParams());
            Context context = binderViewHolder.itemView.getContext();
            int i = context.getResources().getDisplayMetrics().widthPixels;
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Intrinsics.checkNotNull(context);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = (i - densityUtils.dipToPx(context, 90.0f)) / 4;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            V v = binderViewHolder.itemView;
            v.setLayoutParams(layoutParams);
            v.setTag(R.id.TANGRAM_LINEAR_SCROLL_POS, Integer.valueOf(mapperPosition));
        }
    }

    private final void dynamicBackgroundConfiguration(MyCenterLinearScrollView view) {
        BaseCell<?> header;
        BaseData baseData;
        Card cardFindCardById = getTangramEngine().findCardById(getMCells().get(0).getParentId());
        if (TangramUtils.INSTANCE.isHeaderCell((cardFindCardById == null || (header = cardFindCardById.getHeader()) == null || (baseData = header.getBaseData()) == null) ? null : baseData.getStringType())) {
            view.getRecyclerView().setBackgroundResource(com.disney.wdpro.tangram_ui.R.drawable.mycenter_bottom_item_last_bg);
        } else {
            view.getRecyclerView().setBackgroundResource(com.disney.wdpro.tangram_ui.R.drawable.mycenter_list_bg);
        }
    }

    public final GroupBasicAdapter<?, ?> getAdapter() {
        if (getServiceManager() == null) {
            return null;
        }
        ServiceManager serviceManager = getServiceManager();
        Intrinsics.checkNotNull(serviceManager);
        return (GroupBasicAdapter) serviceManager.getService(GroupBasicAdapter.class);
    }

    public final int getBgColor() {
        return this.bgColor;
    }

    public final int getHGap() {
        return this.hGap;
    }

    public final boolean getHasIndicator() {
        return this.hasIndicator;
    }

    public final LinearScrollAdapter getLinearScrollAdapter() {
        return this.linearScrollAdapter;
    }

    public final int getMapperPosition(int rawPosition) {
        int size = getMCells().size();
        if (size == 0) {
            return rawPosition;
        }
        int i = this.maxRows;
        return ((rawPosition % i) * ((int) (((size * 1.0f) / i) + 0.5f))) + (rawPosition / i);
    }

    public final int getMarginGap() {
        return this.marginGap;
    }

    public final int getMaxRows() {
        return this.maxRows;
    }

    public final RecyclerView.RecycledViewPool getRecycledViewPool() {
        if (getServiceManager() == null) {
            return null;
        }
        ServiceManager serviceManager = getServiceManager();
        Intrinsics.checkNotNull(serviceManager);
        return (RecyclerView.RecycledViewPool) serviceManager.getService(RecyclerView.RecycledViewPool.class);
    }

    public final boolean getRetainScrollState() {
        return this.retainScrollState;
    }

    public final Parcelable getViewSavedState() {
        return this.viewSavedState;
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseWrapperCell
    public void initWrapperView(MyCenterLinearScrollView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        wrapperView.cellInited(this);
        dynamicBackgroundConfiguration(wrapperView);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    public void onAdded() {
        super.onAdded();
        GroupBasicAdapter<?, ?> adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter<kotlin.Any, kotlin.Any>");
        this.linearScrollAdapter = new LinearScrollAdapter(this, adapter);
    }

    @Override // com.disney.wdpro.tangram.structure.BaseCell, com.disney.wdpro.tangram.support.CellClickHandle
    public boolean onClickHandle(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        handleClickAndTrackEvents(targetView, baseData, eventType);
        return true;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(MyCenterLinearScrollView view, BaseData baseData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        view.postBindView(this);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(MyCenterLinearScrollView view, SimpleStyle simpleStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(simpleStyle, "simpleStyle");
    }

    public final void setBgColor(int i) {
        this.bgColor = i;
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseWrapperCell
    @SuppressLint({"NotifyDataSetChanged"})
    public void setCells(List<? extends BaseCell<? extends View>> cells) {
        super.setCells(cells);
        LinearScrollAdapter linearScrollAdapter = this.linearScrollAdapter;
        if (linearScrollAdapter != null) {
            linearScrollAdapter.notifyDataSetChanged();
        }
    }

    public final void setHGap(int i) {
        this.hGap = i;
    }

    public final void setHasIndicator(boolean z) {
        this.hasIndicator = z;
    }

    public final void setLinearScrollAdapter(LinearScrollAdapter linearScrollAdapter) {
        this.linearScrollAdapter = linearScrollAdapter;
    }

    public final void setMarginGap(int i) {
        this.marginGap = i;
    }

    public final void setMaxRows(int i) {
        this.maxRows = i;
    }

    public final void setRetainScrollState(boolean z) {
        this.retainScrollState = z;
    }

    public final void setViewSavedState(Parcelable parcelable) {
        this.viewSavedState = parcelable;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(MyCenterLinearScrollView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.postUnBindView(this);
    }
}
