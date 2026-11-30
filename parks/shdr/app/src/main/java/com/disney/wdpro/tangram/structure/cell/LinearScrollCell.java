package com.disney.wdpro.tangram.structure.cell;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.tangram.R;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.core.adapter.BinderViewHolder;
import com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.view.LinearScrollView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 w2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002vwB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010Y\u001a\u00020ZH\u0016J\"\u0010[\u001a\u00020Z2\u0018\u0010\\\u001a\u0014\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010_0^\u0018\u00010]H\u0017J\u000e\u0010h\u001a\u00020\u001b2\u0006\u0010i\u001a\u00020\u001bJ\u0018\u0010j\u001a\u00020Z2\u0006\u0010k\u001a\u00020\u00022\u0006\u0010l\u001a\u00020mH\u0016J\u0018\u0010n\u001a\u00020Z2\u0006\u0010o\u001a\u00020\u00022\u0006\u0010p\u001a\u00020qH\u0016J\u0018\u0010r\u001a\u00020Z2\u0006\u0010o\u001a\u00020\u00022\u0006\u0010s\u001a\u00020tH\u0016J\u0010\u0010u\u001a\u00020Z2\u0006\u0010o\u001a\u00020\u0002H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u001a\u0010\u0017\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001a\u0010#\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR \u0010&\u001a\b\u0018\u00010'R\u00020\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR\u001a\u00105\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\u001a\u00108\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010\u001fR\u001a\u0010;\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR\u001a\u0010>\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010\u001fR\u001a\u0010A\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR\u001a\u0010D\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u001d\"\u0004\bF\u0010\u001fR\u001a\u0010G\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010\u001fR\u001a\u0010J\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\b\"\u0004\bL\u0010\nR\u001a\u0010M\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u001d\"\u0004\bO\u0010\u001fR\u001a\u0010P\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0011\"\u0004\bR\u0010\u0013R\u001c\u0010S\u001a\u0004\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001b\u0010`\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010a8F¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0013\u0010d\u001a\u0004\u0018\u00010e8F¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006x"}, d2 = {"Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell;", "Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell;", "Lcom/disney/wdpro/tangram/structure/view/LinearScrollView;", "<init>", "()V", "itemWidth", "", "getItemWidth", "()D", "setItemWidth", "(D)V", "itemHeight", "getItemHeight", "setItemHeight", "hasIndicator", "", "getHasIndicator", "()Z", "setHasIndicator", "(Z)V", "indicatorWidth", "getIndicatorWidth", "setIndicatorWidth", "indicatorHeight", "getIndicatorHeight", "setIndicatorHeight", "indicatorColor", "", "getIndicatorColor", "()I", "setIndicatorColor", "(I)V", "defaultIndicatorWidth", "getDefaultIndicatorWidth", "setDefaultIndicatorWidth", "defaultIndicatorColor", "getDefaultIndicatorColor", "setDefaultIndicatorColor", "linearScrollAdapter", "Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell$LinearScrollAdapter;", "getLinearScrollAdapter", "()Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell$LinearScrollAdapter;", "setLinearScrollAdapter", "(Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell$LinearScrollAdapter;)V", "footerType", "", "getFooterType", "()Ljava/lang/String;", "setFooterType", "(Ljava/lang/String;)V", "maxRows", "getMaxRows", "setMaxRows", "maxCols", "getMaxCols", "setMaxCols", "bgColor", "getBgColor", "setBgColor", "scrollMarginLeft", "getScrollMarginLeft", "setScrollMarginLeft", "scrollMarginRight", "getScrollMarginRight", "setScrollMarginRight", "hGap", "getHGap", "setHGap", "vGap", "getVGap", "setVGap", "marginGap", "getMarginGap", "setMarginGap", "indicatorMargin", "getIndicatorMargin", "setIndicatorMargin", "currentDistance", "getCurrentDistance", "setCurrentDistance", "retainScrollState", "getRetainScrollState", "setRetainScrollState", "viewSavedState", "Landroid/os/Parcelable;", "getViewSavedState", "()Landroid/os/Parcelable;", "setViewSavedState", "(Landroid/os/Parcelable;)V", "onAdded", "", "setCells", "cells", "", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "Landroid/view/View;", "adapter", "Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "getAdapter", "()Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "recycledViewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "getRecycledViewPool", "()Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "getMapperPosition", "rawPosition", "initWrapperView", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "parseCellViewStyle", "view", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "parseCellViewData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "unbindView", "LinearScrollAdapter", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinearScrollCell extends BaseWrapperCell<LinearScrollView> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_DEFAULT_INDICATOR_COLOR = Color.parseColor("#80ffffff");
    private static final int DEFAULT_INDICATOR_COLOR = Color.parseColor("#ffffff");
    public static final int DEFAULT_MAX_ROWS = 1;
    private int bgColor;
    private int currentDistance;
    private String footerType;
    private int hGap;
    private double indicatorMargin;
    private LinearScrollAdapter linearScrollAdapter;
    private int marginGap;
    private int maxCols;
    private int maxRows;
    private int scrollMarginLeft;
    private int scrollMarginRight;
    private int vGap;
    private Parcelable viewSavedState;
    private double itemWidth = Double.NaN;
    private double itemHeight = Double.NaN;
    private boolean hasIndicator = true;
    private double indicatorWidth = Double.NaN;
    private double indicatorHeight = Double.NaN;
    private int indicatorColor = DEFAULT_INDICATOR_COLOR;
    private double defaultIndicatorWidth = Double.NaN;
    private int defaultIndicatorColor = DEFAULT_DEFAULT_INDICATOR_COLOR;
    private boolean retainScrollState = true;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell$Companion;", "", "<init>", "()V", "DEFAULT_MAX_ROWS", "", "DEFAULT_DEFAULT_INDICATOR_COLOR", "getDEFAULT_DEFAULT_INDICATOR_COLOR", "()I", "DEFAULT_INDICATOR_COLOR", "getDEFAULT_INDICATOR_COLOR", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getDEFAULT_DEFAULT_INDICATOR_COLOR() {
            return LinearScrollCell.DEFAULT_DEFAULT_INDICATOR_COLOR;
        }

        public final int getDEFAULT_INDICATOR_COLOR() {
            return LinearScrollCell.DEFAULT_INDICATOR_COLOR;
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell$LinearScrollAdapter;", "Lcom/disney/wdpro/tangram/structure/cell/BaseWrapperCell$WrapperNestAdapter;", "", "Landroid/view/View;", "groupBasicAdapter", "Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;", "<init>", "(Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell;Lcom/disney/wdpro/tangram/core/adapter/GroupBasicAdapter;)V", "onBindViewHolder", "", "binderViewHolder", "Lcom/disney/wdpro/tangram/core/adapter/BinderViewHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class LinearScrollAdapter extends BaseWrapperCell.WrapperNestAdapter<Object, View> {
        private final GroupBasicAdapter<Object, Object> groupBasicAdapter;
        final /* synthetic */ LinearScrollCell this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinearScrollAdapter(LinearScrollCell linearScrollCell, GroupBasicAdapter<Object, Object> groupBasicAdapter) {
            super(groupBasicAdapter, linearScrollCell);
            Intrinsics.checkNotNullParameter(groupBasicAdapter, "groupBasicAdapter");
            this.this$0 = linearScrollCell;
            Intrinsics.checkNotNull(linearScrollCell, "null cannot be cast to non-null type com.disney.wdpro.tangram.structure.cell.BaseWrapperCell<android.view.View>");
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
            BaseCell<? extends View> baseCell = this.this$0.getMCells().get(mapperPosition);
            binderViewHolder.bind(baseCell);
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(binderViewHolder.itemView.getLayoutParams());
            if (Double.isNaN(this.this$0.getItemWidth())) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) (this.this$0.getItemWidth() + 0.5d);
            }
            if (Double.isNaN(this.this$0.getItemHeight())) {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) (this.this$0.getItemHeight() + 0.5d);
            }
            int[] margin = {0, 0, 0, 0};
            if (baseCell.getStyle() != null) {
                Style style = baseCell.getStyle();
                Intrinsics.checkNotNull(style);
                margin = style.getMargin();
            }
            int i = margin[0];
            int i2 = margin[2];
            layoutParams.setMargins(i, i2, i2, margin[3]);
            V v = binderViewHolder.itemView;
            v.setLayoutParams(layoutParams);
            v.setTag(R.id.TANGRAM_LINEAR_SCROLL_POS, Integer.valueOf(mapperPosition));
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

    public final int getCurrentDistance() {
        return this.currentDistance;
    }

    public final int getDefaultIndicatorColor() {
        return this.defaultIndicatorColor;
    }

    public final double getDefaultIndicatorWidth() {
        return this.defaultIndicatorWidth;
    }

    public final String getFooterType() {
        return this.footerType;
    }

    public final int getHGap() {
        return this.hGap;
    }

    public final boolean getHasIndicator() {
        return this.hasIndicator;
    }

    public final int getIndicatorColor() {
        return this.indicatorColor;
    }

    public final double getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public final double getIndicatorMargin() {
        return this.indicatorMargin;
    }

    public final double getIndicatorWidth() {
        return this.indicatorWidth;
    }

    public final double getItemHeight() {
        return this.itemHeight;
    }

    public final double getItemWidth() {
        return this.itemWidth;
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

    public final int getMaxCols() {
        return this.maxCols;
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

    public final int getScrollMarginLeft() {
        return this.scrollMarginLeft;
    }

    public final int getScrollMarginRight() {
        return this.scrollMarginRight;
    }

    public final int getVGap() {
        return this.vGap;
    }

    public final Parcelable getViewSavedState() {
        return this.viewSavedState;
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseWrapperCell
    public void initWrapperView(LinearScrollView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        wrapperView.cellInited(this);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    public void onAdded() {
        super.onAdded();
        GroupBasicAdapter<?, ?> adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.tangram.core.adapter.GroupBasicAdapter<kotlin.Any, kotlin.Any>");
        this.linearScrollAdapter = new LinearScrollAdapter(this, adapter);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewData(LinearScrollView view, BaseData baseData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        view.postBindView(this);
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell
    public void parseCellViewStyle(LinearScrollView view, SimpleStyle simpleStyle) {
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

    public final void setCurrentDistance(int i) {
        this.currentDistance = i;
    }

    public final void setDefaultIndicatorColor(int i) {
        this.defaultIndicatorColor = i;
    }

    public final void setDefaultIndicatorWidth(double d) {
        this.defaultIndicatorWidth = d;
    }

    public final void setFooterType(String str) {
        this.footerType = str;
    }

    public final void setHGap(int i) {
        this.hGap = i;
    }

    public final void setHasIndicator(boolean z) {
        this.hasIndicator = z;
    }

    public final void setIndicatorColor(int i) {
        this.indicatorColor = i;
    }

    public final void setIndicatorHeight(double d) {
        this.indicatorHeight = d;
    }

    public final void setIndicatorMargin(double d) {
        this.indicatorMargin = d;
    }

    public final void setIndicatorWidth(double d) {
        this.indicatorWidth = d;
    }

    public final void setItemHeight(double d) {
        this.itemHeight = d;
    }

    public final void setItemWidth(double d) {
        this.itemWidth = d;
    }

    public final void setLinearScrollAdapter(LinearScrollAdapter linearScrollAdapter) {
        this.linearScrollAdapter = linearScrollAdapter;
    }

    public final void setMarginGap(int i) {
        this.marginGap = i;
    }

    public final void setMaxCols(int i) {
        this.maxCols = i;
    }

    public final void setMaxRows(int i) {
        this.maxRows = i;
    }

    public final void setRetainScrollState(boolean z) {
        this.retainScrollState = z;
    }

    public final void setScrollMarginLeft(int i) {
        this.scrollMarginLeft = i;
    }

    public final void setScrollMarginRight(int i) {
        this.scrollMarginRight = i;
    }

    public final void setVGap(int i) {
        this.vGap = i;
    }

    public final void setViewSavedState(Parcelable parcelable) {
        this.viewSavedState = parcelable;
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(LinearScrollView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.postUnBindView(this);
    }
}
