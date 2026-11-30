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
import com.disney.wdpro.service.utils.Constants;
import h70.d;
import h70.g;
import h70.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import o70.ForecastedWaitTimeModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\f\u001cB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00002\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u000fR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "a", "(Landroid/util/AttributeSet;)V", "e", "()V", "f", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "Lo70/a;", Constants.VALUE, "c", "(Ljava/util/List;)Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "d", "()Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView;", "b", "Lcom/disney/wdpro/support/chart/a;", "attr", "Lcom/disney/wdpro/support/chart/a;", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$a;", "adapter", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$a;", "data", "Ljava/util/List;", "desiredHeight", "I", "Landroidx/recyclerview/widget/RecyclerView;", "forecastedRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nForecastedWaitTimeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForecastedWaitTimeView.kt\ncom/disney/wdpro/support/chart/ForecastedWaitTimeView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n360#2,7:219\n*S KotlinDebug\n*F\n+ 1 ForecastedWaitTimeView.kt\ncom/disney/wdpro/support/chart/ForecastedWaitTimeView\n*L\n78#1:219,7\n*E\n"})
public final class ForecastedWaitTimeView extends FrameLayout {
    public static final int $stable = 8;

    @Nullable
    private a adapter;

    @NotNull
    private com.disney.wdpro.support.chart.a attr;

    @Nullable
    private List<ForecastedWaitTimeModel> data;
    private int desiredHeight;

    @Nullable
    private RecyclerView forecastedRecyclerView;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$b;", "", "Lo70/a;", "data", "", "height", "Lcom/disney/wdpro/support/chart/a;", "attr", "<init>", "(Ljava/util/List;ILcom/disney/wdpro/support/chart/a;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "K", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$b;", "holder", "position", "", "J", "(Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$b;I)V", "getItemCount", "()I", "Ljava/util/List;", "I", "()Ljava/util/List;", "getHeight", "Lcom/disney/wdpro/support/chart/a;", "getAttr", "()Lcom/disney/wdpro/support/chart/a;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nForecastedWaitTimeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForecastedWaitTimeView.kt\ncom/disney/wdpro/support/chart/ForecastedWaitTimeView$BarChartAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
    private static final class a extends RecyclerView.h<b> {

        @NotNull
        private final com.disney.wdpro.support.chart.a attr;

        @Nullable
        private final List<ForecastedWaitTimeModel> data;
        private final int height;

        public a(@Nullable List<ForecastedWaitTimeModel> list, int i, @NotNull com.disney.wdpro.support.chart.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "attr");
            this.data = list;
            this.height = i;
            this.attr = aVar;
        }

        @Nullable
        public final List<ForecastedWaitTimeModel> I() {
            return this.data;
        }

        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull b holder, int position) {
            ForecastedWaitTimeModel forecastedWaitTimeModel;
            Intrinsics.checkNotNullParameter(holder, "holder");
            List<ForecastedWaitTimeModel> list = this.data;
            if (list == null || (forecastedWaitTimeModel = list.get(position)) == null) {
                return;
            }
            holder.c(forecastedWaitTimeModel, position, this.data.size());
        }

        @NotNull
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i.custom_forecasted_waittime_item, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new b(viewInflate, this.height, this.attr);
        }

        public int getItemCount() {
            List<ForecastedWaitTimeModel> list = this.data;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001aR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001aR\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u0017\u0010(\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u001a¨\u0006*"}, d2 = {"Lcom/disney/wdpro/support/chart/ForecastedWaitTimeView$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "", "height", "Lcom/disney/wdpro/support/chart/a;", "attr", "<init>", "(Landroid/view/View;ILcom/disney/wdpro/support/chart/a;)V", "Lo70/a;", "item", "index", "size", "", "c", "(Lo70/a;II)V", "I", "getHeight", "()I", "Lcom/disney/wdpro/support/chart/a;", "getAttr", "()Lcom/disney/wdpro/support/chart/a;", "barView", "Landroid/view/View;", "getBarView", "()Landroid/view/View;", "Landroid/widget/TextView;", "barValue", "Landroid/widget/TextView;", "getBarValue", "()Landroid/widget/TextView;", "grid1", "getGrid1", "grid2", "getGrid2", "grid3", "getGrid3", "legend", "getLegend", "dash", "getDash", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class b extends RecyclerView.g0 {

        @NotNull
        private final com.disney.wdpro.support.chart.a attr;

        @NotNull
        private final TextView barValue;

        @NotNull
        private final View barView;

        @NotNull
        private final View dash;

        @NotNull
        private final View grid1;

        @NotNull
        private final View grid2;

        @NotNull
        private final View grid3;
        private final int height;

        @NotNull
        private final View legend;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view, int i, @NotNull com.disney.wdpro.support.chart.a aVar) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(aVar, "attr");
            this.height = i;
            this.attr = aVar;
            View viewFindViewById = view.findViewById(g.bar_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.barView = viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(g.barValue);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.barValue = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(g.grid1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.grid1 = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(g.grid2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.grid2 = viewFindViewById4;
            View viewFindViewById5 = view.findViewById(g.grid3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.grid3 = viewFindViewById5;
            View viewFindViewById6 = view.findViewById(g.legend);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.legend = viewFindViewById6;
            View viewFindViewById7 = view.findViewById(g.dash);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.dash = viewFindViewById7;
        }

        public final void c(@NotNull ForecastedWaitTimeModel item, int index, int size) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.grid1.getLayoutParams().height = (int) this.attr.getGridHeight();
            this.grid1.setBackgroundColor(this.attr.getGridColor());
            this.grid2.getLayoutParams().height = (int) this.attr.getGridHeight();
            this.grid2.setBackgroundColor(this.attr.getGridColor());
            this.grid3.getLayoutParams().height = (int) this.attr.getGridHeight();
            this.grid3.setBackgroundColor(this.attr.getGridColor());
            this.legend.getLayoutParams().height = (int) this.attr.getGridHeight();
            TextView textView = this.barValue;
            com.disney.wdpro.support.chart.a.TextStyle barTextStyle = this.attr.getBarTextStyle();
            textView.setTypeface(barTextStyle != null ? barTextStyle.getTextTypeface() : null);
            com.disney.wdpro.support.chart.a.TextStyle barTextStyle2 = this.attr.getBarTextStyle();
            int textUnit = barTextStyle2 != null ? barTextStyle2.getTextUnit() : 0;
            com.disney.wdpro.support.chart.a.TextStyle barTextStyle3 = this.attr.getBarTextStyle();
            textView.setTextSize(textUnit, barTextStyle3 != null ? barTextStyle3.getTextSize() : 0.0f);
            com.disney.wdpro.support.chart.a.TextStyle barTextStyle4 = this.attr.getBarTextStyle();
            textView.setTextColor(barTextStyle4 != null ? barTextStyle4.getTextColor() : 0);
            this.barValue.setText(DateFormat.is24HourFormat(((RecyclerView.g0) this).itemView.getContext()) ? item.getTimeDisplayValue24h() : item.getTimeDisplayValue12h());
            ConstraintLayout.b layoutParams = this.barView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = layoutParams;
            bVar.W = RangesKt.coerceAtMost((float) (((double) item.getPercentage()) * 0.01d), 1.0f);
            ((ViewGroup.MarginLayoutParams) bVar).width = (int) this.attr.getBarWidth();
            bVar.setMarginStart(index == 0 ? ((RecyclerView.g0) this).itemView.getContext().getResources().getDimensionPixelSize(d.forecast_wait_time_bar_margin) * 2 : ((RecyclerView.g0) this).itemView.getContext().getResources().getDimensionPixelSize(d.forecast_wait_time_bar_margin));
            bVar.setMarginEnd(index == size - 1 ? ((RecyclerView.g0) this).itemView.getContext().getResources().getDimensionPixelSize(d.forecast_wait_time_bar_margin) * 2 : ((RecyclerView.g0) this).itemView.getContext().getResources().getDimensionPixelSize(d.forecast_wait_time_bar_margin));
            this.dash.setVisibility(item.getPercentage() == 0 ? 0 : 8);
            this.barView.setLayoutParams(bVar);
            View view = this.barView;
            Integer barBackground = this.attr.getBarBackground();
            view.setBackgroundResource(barBackground != null ? barBackground.intValue() : 0);
            this.barView.setEnabled(item.g());
            this.barView.setSelected(item.h());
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
            View view2 = ((RecyclerView.g0) this).itemView;
            String accessibility24h = DateFormat.is24HourFormat(view2.getContext()) ? item.getAccessibility24h() : item.getAccessibility12h();
            if (accessibility24h == null) {
                accessibility24h = String.valueOf(item.getForecastedWaitMinutes());
            }
            view2.setContentDescription(accessibility24h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastedWaitTimeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attr = new com.disney.wdpro.support.chart.a();
        a(attributeSet);
    }

    private final void a(AttributeSet attrs) {
        com.disney.wdpro.support.chart.a aVar = this.attr;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        aVar.k(context, attrs);
        Object systemService = getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(i.custom_forecasted_waittime, this);
    }

    private final void e() {
        ViewGroup.LayoutParams layoutParams;
        if (this.desiredHeight > 0) {
            a aVar = this.adapter;
            if (!Intrinsics.areEqual(aVar != null ? aVar.I() : null, this.data)) {
                this.forecastedRecyclerView = findViewById(g.rvList);
                this.adapter = new a(this.data, this.desiredHeight, this.attr);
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
                f();
                return;
            }
        }
        a aVar2 = this.adapter;
        if (aVar2 != null) {
            aVar2.notifyDataSetChanged();
        }
    }

    private final synchronized void f() {
        try {
            if (this.attr.getAutoScrollEnabled()) {
                a aVar = this.adapter;
                int i = 0;
                if ((aVar != null ? aVar.getItemCount() : 0) > 0) {
                    List<ForecastedWaitTimeModel> list = this.data;
                    if (list != null) {
                        Iterator<ForecastedWaitTimeModel> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                                break;
                            } else if (it.next().g()) {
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
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        f();
        e();
    }

    @NotNull
    public final ForecastedWaitTimeView c(@Nullable List<ForecastedWaitTimeModel> value) {
        this.data = value;
        return this;
    }

    @NotNull
    public final ForecastedWaitTimeView d() {
        this.attr.l(true);
        return this;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.desiredHeight = getMeasuredHeight();
        e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ForecastedWaitTimeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
