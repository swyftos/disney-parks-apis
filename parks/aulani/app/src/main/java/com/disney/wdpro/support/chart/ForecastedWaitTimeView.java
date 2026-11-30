package com.disney.wdpro.support.chart;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ForecastedWaitTimeView.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002*+B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0014J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0007J\u0016\u0010\u001d\u001a\u00020\u00002\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010J\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0007J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0007J\u0006\u0010&\u001a\u00020\u0000J\u0006\u0010'\u001a\u00020\u0000J\b\u0010(\u001a\u00020\u0016H\u0002J\b\u0010)\u001a\u00020\u0016H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "adapter", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$BarChartAdapter;", "attr", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;", "data", "", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeModel;", "desiredHeight", "forecastedRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "init", "", "notifyDataSetChanged", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setBarBackground", "background", "setData", AppMeasurementSdk.ConditionalUserProperty.VALUE, "setSeparatorColor", TtmlNode.ATTR_TTS_COLOR, "setSeparatorHeight", "size", "", "setTextColor", "setTextSize", "startAutoScrollToCurrentTime", "turnOffAutoScrollToCurrentTime", "updateAdapter", "updateScroll", "BarChartAdapter", "BarChartViewHolder", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ForecastedWaitTimeView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private BarChartAdapter adapter;
    private ForecastedWaitTimeAttribute attr;
    private List<ForecastedWaitTimeModel> data;
    private int desiredHeight;
    private RecyclerView forecastedRecyclerView;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastedWaitTimeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.attr = new ForecastedWaitTimeAttribute();
        init(attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ForecastedWaitTimeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ForecastedWaitTimeView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void init(AttributeSet attrs) {
        ForecastedWaitTimeAttribute forecastedWaitTimeAttribute = this.attr;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        forecastedWaitTimeAttribute.parseAttributes(context, attrs);
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.custom_forecasted_waittime, this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.desiredHeight = getMeasuredHeight();
        updateAdapter();
    }

    public final ForecastedWaitTimeView setData(List<ForecastedWaitTimeModel> value) {
        this.data = value;
        return this;
    }

    private final void updateAdapter() {
        ViewGroup.LayoutParams layoutParams;
        if (this.desiredHeight > 0) {
            BarChartAdapter barChartAdapter = this.adapter;
            if (!Intrinsics.areEqual(barChartAdapter != null ? barChartAdapter.getData() : null, this.data)) {
                this.forecastedRecyclerView = findViewById(R.id.rvList);
                this.adapter = new BarChartAdapter(this.data, this.desiredHeight, this.attr);
                RecyclerView recyclerView = this.forecastedRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
                }
                RecyclerView recyclerView2 = this.forecastedRecyclerView;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(this.adapter);
                }
                RecyclerView recyclerView3 = this.forecastedRecyclerView;
                if (recyclerView3 != null) {
                    recyclerView3.setVisibility(0);
                }
                RecyclerView recyclerView4 = this.forecastedRecyclerView;
                if (recyclerView4 != null && (layoutParams = recyclerView4.getLayoutParams()) != null) {
                    layoutParams.height = this.desiredHeight;
                }
                updateScroll();
                return;
            }
        }
        BarChartAdapter barChartAdapter2 = this.adapter;
        if (barChartAdapter2 != null) {
            barChartAdapter2.notifyDataSetChanged();
        }
    }

    private final synchronized void updateScroll() {
        if (this.attr.getAutoScrollEnabled()) {
            BarChartAdapter barChartAdapter = this.adapter;
            int i = 0;
            if ((barChartAdapter != null ? barChartAdapter.getItemCount() : 0) > 0) {
                List<ForecastedWaitTimeModel> list = this.data;
                if (list != null) {
                    Iterator<ForecastedWaitTimeModel> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (it.next().isEnabled()) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                RecyclerView recyclerView = this.forecastedRecyclerView;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(i);
                }
            }
        }
    }

    public final ForecastedWaitTimeView setTextColor(int color) {
        ForecastedWaitTimeAttribute.TextStyle barTextStyle = this.attr.getBarTextStyle();
        if (barTextStyle == null) {
            return this;
        }
        barTextStyle.setTextColor(color);
        return this;
    }

    public final ForecastedWaitTimeView setTextSize(int size) {
        ForecastedWaitTimeAttribute.TextStyle barTextStyle = this.attr.getBarTextStyle();
        if (barTextStyle == null) {
            return this;
        }
        barTextStyle.setTextSize(size);
        return this;
    }

    public final ForecastedWaitTimeView setBarBackground(int background) {
        this.attr.setBarBackground(Integer.valueOf(background));
        return this;
    }

    public final ForecastedWaitTimeView setSeparatorColor(int color) {
        this.attr.setGridColor(color);
        return this;
    }

    public final ForecastedWaitTimeView setSeparatorHeight(float size) {
        this.attr.setGridHeight(size);
        return this;
    }

    public final ForecastedWaitTimeView startAutoScrollToCurrentTime() {
        this.attr.setAutoScrollEnabled(true);
        return this;
    }

    public final ForecastedWaitTimeView turnOffAutoScrollToCurrentTime() {
        this.attr.setAutoScrollEnabled(false);
        return this;
    }

    /* JADX INFO: compiled from: ForecastedWaitTimeView.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0007H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$BarChartAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$BarChartViewHolder;", "data", "", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeModel;", "height", "", "attr", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;", "(Ljava/util/List;ILcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;)V", "getAttr", "()Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;", "getData", "()Ljava/util/List;", "getHeight", "()I", "getItemCount", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class BarChartAdapter extends RecyclerView.Adapter<BarChartViewHolder> {
        private final ForecastedWaitTimeAttribute attr;
        private final List<ForecastedWaitTimeModel> data;
        private final int height;

        public final List<ForecastedWaitTimeModel> getData() {
            return this.data;
        }

        public final int getHeight() {
            return this.height;
        }

        public final ForecastedWaitTimeAttribute getAttr() {
            return this.attr;
        }

        public BarChartAdapter(List<ForecastedWaitTimeModel> list, int i, ForecastedWaitTimeAttribute forecastedWaitTimeAttribute) {
            Intrinsics.checkNotNullParameter(forecastedWaitTimeAttribute, "attr");
            this.data = list;
            this.height = i;
            this.attr = forecastedWaitTimeAttribute;
        }

        public BarChartViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_forecasted_waittime_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
            return new BarChartViewHolder(viewInflate, this.height, this.attr);
        }

        public void onBindViewHolder(BarChartViewHolder holder, int position) {
            ForecastedWaitTimeModel forecastedWaitTimeModel;
            Intrinsics.checkNotNullParameter(holder, "holder");
            List<ForecastedWaitTimeModel> list = this.data;
            if (list == null || (forecastedWaitTimeModel = list.get(position)) == null) {
                return;
            }
            holder.bind(forecastedWaitTimeModel, position, this.data.size());
        }

        public int getItemCount() {
            List<ForecastedWaitTimeModel> list = this.data;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: ForecastedWaitTimeView.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$BarChartViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "height", "", "attr", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;", "(Landroid/view/View;ILcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;)V", "getAttr", "()Lcom/disney/wdpro/support/chart/ForecastedWaitTimeAttribute;", "barValue", "Landroid/widget/TextView;", "getBarValue", "()Landroid/widget/TextView;", "barView", "getBarView", "()Landroid/view/View;", "dash", "getDash", "grid1", "getGrid1", "grid2", "getGrid2", "grid3", "getGrid3", "getHeight", "()I", "legend", "getLegend", "bind", "", "item", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeModel;", "index", "size", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class BarChartViewHolder extends RecyclerView.ViewHolder {
        private final ForecastedWaitTimeAttribute attr;
        private final TextView barValue;
        private final View barView;
        private final View dash;
        private final View grid1;
        private final View grid2;
        private final View grid3;
        private final int height;
        private final View legend;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BarChartViewHolder(View view, int i, ForecastedWaitTimeAttribute forecastedWaitTimeAttribute) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(forecastedWaitTimeAttribute, "attr");
            this.height = i;
            this.attr = forecastedWaitTimeAttribute;
            View viewFindViewById = view.findViewById(R.id.bar_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.bar_view)");
            this.barView = viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.barValue);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.barValue)");
            this.barValue = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.grid1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.grid1)");
            this.grid1 = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.grid2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.grid2)");
            this.grid2 = viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.grid3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.grid3)");
            this.grid3 = viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.legend);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "view.findViewById(R.id.legend)");
            this.legend = viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.dash);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "view.findViewById(R.id.dash)");
            this.dash = viewFindViewById7;
        }

        public final ForecastedWaitTimeAttribute getAttr() {
            return this.attr;
        }

        public final int getHeight() {
            return this.height;
        }

        public final View getBarView() {
            return this.barView;
        }

        public final TextView getBarValue() {
            return this.barValue;
        }

        public final View getGrid1() {
            return this.grid1;
        }

        public final View getGrid2() {
            return this.grid2;
        }

        public final View getGrid3() {
            return this.grid3;
        }

        public final View getLegend() {
            return this.legend;
        }

        public final View getDash() {
            return this.dash;
        }

        public final void bind(ForecastedWaitTimeModel item, int index, int size) {
            int dimensionPixelSize;
            int dimensionPixelSize2;
            Intrinsics.checkNotNullParameter(item, "item");
            this.grid1.getLayoutParams().height = (int) this.attr.getGridHeight();
            this.grid1.setBackgroundColor(this.attr.getGridColor());
            this.grid2.getLayoutParams().height = (int) this.attr.getGridHeight();
            this.grid2.setBackgroundColor(this.attr.getGridColor());
            this.grid3.getLayoutParams().height = (int) this.attr.getGridHeight();
            this.grid3.setBackgroundColor(this.attr.getGridColor());
            this.legend.getLayoutParams().height = (int) this.attr.getGridHeight();
            TextView textView = this.barValue;
            ForecastedWaitTimeAttribute.TextStyle barTextStyle = this.attr.getBarTextStyle();
            textView.setTypeface(barTextStyle != null ? barTextStyle.getTextTypeface() : null);
            ForecastedWaitTimeAttribute.TextStyle barTextStyle2 = this.attr.getBarTextStyle();
            int textUnit = barTextStyle2 != null ? barTextStyle2.getTextUnit() : 0;
            ForecastedWaitTimeAttribute.TextStyle barTextStyle3 = this.attr.getBarTextStyle();
            textView.setTextSize(textUnit, barTextStyle3 != null ? barTextStyle3.getTextSize() : 0.0f);
            ForecastedWaitTimeAttribute.TextStyle barTextStyle4 = this.attr.getBarTextStyle();
            textView.setTextColor(barTextStyle4 != null ? barTextStyle4.getTextColor() : 0);
            this.barValue.setText(DateFormat.is24HourFormat(((RecyclerView.ViewHolder) this).itemView.getContext()) ? item.getTimeDisplayValue24h() : item.getTimeDisplayValue12h());
            ViewGroup.LayoutParams layoutParams = this.barView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ConstraintLayout.LayoutParams) layoutParams2).matchConstraintPercentHeight = RangesKt.coerceAtMost((float) (((double) item.getPercentage()) * 0.01d), 1.0f);
            ((ConstraintLayout.LayoutParams) layoutParams2).width = (int) this.attr.getBarWidth();
            if (index == 0) {
                dimensionPixelSize = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(R.dimen.forecast_wait_time_bar_margin) * 2;
            } else {
                dimensionPixelSize = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(R.dimen.forecast_wait_time_bar_margin);
            }
            layoutParams2.setMarginStart(dimensionPixelSize);
            if (index == size - 1) {
                dimensionPixelSize2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(R.dimen.forecast_wait_time_bar_margin) * 2;
            } else {
                dimensionPixelSize2 = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDimensionPixelSize(R.dimen.forecast_wait_time_bar_margin);
            }
            layoutParams2.setMarginEnd(dimensionPixelSize2);
            this.dash.setVisibility(item.getPercentage() == 0 ? 0 : 8);
            this.barView.setLayoutParams(layoutParams2);
            View view = this.barView;
            Integer barBackground = this.attr.getBarBackground();
            view.setBackgroundResource(barBackground != null ? barBackground.intValue() : 0);
            this.barView.setEnabled(item.isEnabled());
            this.barView.setSelected(item.isSelected());
            Drawable.ConstantState constantState = this.barView.getBackground().getConstantState();
            Intrinsics.checkNotNull(constantState, "null cannot be cast to non-null type android.graphics.drawable.DrawableContainer.DrawableContainerState");
            Drawable[] children = ((DrawableContainer.DrawableContainerState) constantState).getChildren();
            Drawable drawable = children[0];
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            Drawable drawable2 = ((LayerDrawable) drawable).getDrawable(0);
            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            Drawable drawable3 = children[1];
            Intrinsics.checkNotNull(drawable3, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            Drawable drawable4 = ((LayerDrawable) drawable3).getDrawable(0);
            Intrinsics.checkNotNull(drawable4, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) drawable2).setStroke((int) this.attr.getBarStrokeWidth(), this.attr.getBarStrokeColor());
            ((GradientDrawable) drawable4).setStroke((int) this.attr.getBarStrokeWidth(), this.attr.getBarStrokeColor());
            View view2 = ((RecyclerView.ViewHolder) this).itemView;
            String accessibility24h = DateFormat.is24HourFormat(((RecyclerView.ViewHolder) this).itemView.getContext()) ? item.getAccessibility24h() : item.getAccessibility12h();
            view2.setContentDescription(accessibility24h != null ? accessibility24h : String.valueOf(item.getForecastedWaitMinutes()));
        }
    }

    public final synchronized void notifyDataSetChanged() {
        updateScroll();
        updateAdapter();
    }
}
