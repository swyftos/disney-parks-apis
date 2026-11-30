package com.disney.wdpro.tangram.structure.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.R;
import com.disney.wdpro.tangram.core.adapter.BinderViewHolder;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.cell.LinearScrollCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010 \u001a\u00020!H\u0002J\u0012\u0010\"\u001a\u00020!2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$J\u0012\u0010%\u001a\u00020!2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$J\u0012\u0010&\u001a\u00020!2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$J\b\u0010'\u001a\u00020!H\u0002J\b\u0010(\u001a\u00020!H\u0002J*\u0010)\u001a\u00020!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0002J\u001a\u0010-\u001a\u00020!2\b\u0010.\u001a\u0004\u0018\u00010\u00172\u0006\u0010/\u001a\u00020\bH\u0002J\u001a\u00103\u001a\u00020!2\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0017\u0018\u00010$H\u0002J\u001a\u00104\u001a\u00020!2\u0010\u0010#\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0017\u0018\u00010$H\u0002J\u0014\u00105\u001a\u0002062\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0002R\"\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00067"}, d2 = {"Lcom/disney/wdpro/tangram/structure/view/LinearScrollView;", "Landroid/widget/LinearLayout;", "Lcom/disney/wdpro/tangram/structure/view/SupportRecycle;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mViewHolders", "", "Lcom/disney/wdpro/tangram/core/adapter/BinderViewHolder;", "getMViewHolders", "()Ljava/util/List;", "lSCell", "Lcom/disney/wdpro/tangram/structure/cell/LinearScrollCell;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "indicatorContainer", "Landroid/view/View;", "indicator", "totalDistanceOfIndicator", "", "totalDistance", "itemDecoration", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "onScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "init", "", "cellInited", "cell", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "postBindView", "postUnBindView", "initRecyclerView", "initIndicator", "setIndicatorMeasure", UIProperty.width, UIProperty.height, UIProperty.margin, "setViewColor", "view", "color", "screenWidth", "getScreenWidth", "()I", "bindHeaderView", "bindFooterView", "initHeaderOrFooterLayoutParams", "Landroid/widget/LinearLayout$LayoutParams;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinearScrollView extends LinearLayout implements SupportRecycle {
    private View indicator;
    private View indicatorContainer;
    private RecyclerView.ItemDecoration itemDecoration;
    private LinearScrollCell lSCell;
    private GridLayoutManager layoutManager;
    private final List<BinderViewHolder<?, ?>> mViewHolders;
    private final RecyclerView.OnScrollListener onScrollListener;
    private RecyclerView recyclerView;
    private double totalDistance;
    private double totalDistanceOfIndicator;

    public LinearScrollView(Context context) {
        this(context, null, 0, 6, null);
    }

    public LinearScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public LinearScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mViewHolders = new ArrayList();
        this.onScrollListener = new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.tangram.structure.view.LinearScrollView$onScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                if (this.this$0.lSCell == null) {
                    return;
                }
                LinearScrollCell linearScrollCell = this.this$0.lSCell;
                Intrinsics.checkNotNull(linearScrollCell);
                linearScrollCell.setCurrentDistance(linearScrollCell.getCurrentDistance() + dx);
                LinearScrollCell linearScrollCell2 = this.this$0.lSCell;
                Intrinsics.checkNotNull(linearScrollCell2);
                if (!linearScrollCell2.getHasIndicator() || this.this$0.totalDistance <= TangramUtils.DEFAULT_ZERO_MARGIN) {
                    return;
                }
                LinearScrollCell linearScrollCell3 = this.this$0.lSCell;
                Intrinsics.checkNotNull(linearScrollCell3);
                double dCoerceAtLeast = RangesKt.coerceAtLeast(TangramUtils.DEFAULT_ZERO_MARGIN, RangesKt.coerceAtMost(((((double) linearScrollCell3.getCurrentDistance()) * this.this$0.totalDistanceOfIndicator) / this.this$0.totalDistance) + 0.5d, this.this$0.totalDistanceOfIndicator));
                View view = this.this$0.indicator;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indicator");
                    view = null;
                }
                view.setTranslationX((float) dCoerceAtLeast);
            }
        };
        init();
    }

    public /* synthetic */ LinearScrollView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void bindFooterView(BaseCell<? extends View> cell) {
        if (cell == null || !cell.isValid()) {
            return;
        }
        LinearScrollCell linearScrollCell = this.lSCell;
        View viewFromRecycler = linearScrollCell != null ? linearScrollCell.getViewFromRecycler(cell, this) : null;
        if (viewFromRecycler != null) {
            viewFromRecycler.setId(R.id.TANGRAM_BANNER_FOOTER_ID);
            addView(viewFromRecycler, initHeaderOrFooterLayoutParams(cell));
        }
    }

    private final void bindHeaderView(BaseCell<? extends View> cell) {
        if (cell == null || !cell.isValid()) {
            return;
        }
        LinearScrollCell linearScrollCell = this.lSCell;
        View viewFromRecycler = linearScrollCell != null ? linearScrollCell.getViewFromRecycler(cell, this) : null;
        if (viewFromRecycler != null) {
            viewFromRecycler.setId(R.id.TANGRAM_BANNER_HEADER_ID);
            addView(viewFromRecycler, 0, initHeaderOrFooterLayoutParams(cell));
        }
    }

    private final int getScreenWidth() {
        Resources resources = getContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return resources.getConfiguration().orientation == 1 ? displayMetrics.widthPixels : displayMetrics.heightPixels;
    }

    private final void init() {
        setGravity(1);
        setOrientation(1);
        View.inflate(getContext(), R.layout.tangram_linearscrollview, this);
        setClickable(true);
        View viewFindViewById = findViewById(R.id.tangram_linearscrollview_container);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.recyclerView = (RecyclerView) viewFindViewById;
        this.layoutManager = new GridLayoutManager(getContext(), 1, 0, false);
        RecyclerView recyclerView = this.recyclerView;
        GridLayoutManager gridLayoutManager = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        GridLayoutManager gridLayoutManager2 = this.layoutManager;
        if (gridLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        } else {
            gridLayoutManager = gridLayoutManager2;
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        this.indicator = findViewById(R.id.tangram_linearscrollview_indicator);
        this.indicatorContainer = findViewById(R.id.tangram_linearscrollview_indicator_container);
        this.totalDistanceOfIndicator = Style.INSTANCE.dp2px(34.0d);
    }

    private final LinearLayout.LayoutParams initHeaderOrFooterLayoutParams(BaseCell<?> cell) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Style style = cell.getStyle();
        if (style != null) {
            layoutParams.topMargin = style.getMargin()[1];
            layoutParams.leftMargin = style.getMargin()[0];
            layoutParams.bottomMargin = style.getMargin()[3];
            layoutParams.rightMargin = style.getMargin()[2];
            if (layoutParams.bottomMargin == 0) {
                layoutParams.bottomMargin = Style.INSTANCE.dp2px(18.0d);
            }
            if (layoutParams.leftMargin == 0) {
                LinearScrollCell linearScrollCell = this.lSCell;
                Integer numValueOf = linearScrollCell != null ? Integer.valueOf(linearScrollCell.getMarginGap()) : null;
                Intrinsics.checkNotNull(numValueOf);
                layoutParams.leftMargin = numValueOf.intValue();
            }
            if (layoutParams.rightMargin == 0) {
                LinearScrollCell linearScrollCell2 = this.lSCell;
                Integer numValueOf2 = linearScrollCell2 != null ? Integer.valueOf(linearScrollCell2.getMarginGap()) : null;
                Intrinsics.checkNotNull(numValueOf2);
                layoutParams.rightMargin = numValueOf2.intValue();
            }
        }
        return layoutParams;
    }

    private final void initIndicator() {
        LinearScrollCell linearScrollCell = this.lSCell;
        if (linearScrollCell == null) {
            return;
        }
        if (linearScrollCell.getMCells().size() > 0) {
            int size = linearScrollCell.getMCells().size();
            if (linearScrollCell.getMaxRows() > 1) {
                size = (int) (((size * 1.0f) / linearScrollCell.getMaxRows()) + 0.5f);
            }
            for (int i = 0; i < size; i++) {
                BaseCell<? extends View> baseCell = linearScrollCell.getMCells().get(linearScrollCell.getMapperPosition(linearScrollCell.getMaxRows() * i));
                if (baseCell.getStyle() != null) {
                    Style style = baseCell.getStyle();
                    Intrinsics.checkNotNull(style);
                    if (!(style.getMargin().length == 0)) {
                        double d = this.totalDistance;
                        Style style2 = baseCell.getStyle();
                        Intrinsics.checkNotNull(style2);
                        int i2 = style2.getMargin()[0];
                        Style style3 = baseCell.getStyle();
                        Intrinsics.checkNotNull(style3);
                        this.totalDistance = d + ((double) (i2 + style3.getMargin()[2]));
                    }
                }
                if (!Double.isNaN(linearScrollCell.getItemWidth())) {
                    this.totalDistance += (double) ((int) (linearScrollCell.getItemWidth() + 0.5d));
                }
                if (i > 0 && linearScrollCell.getHGap() > 0) {
                    this.totalDistance += (double) ((int) (((double) linearScrollCell.getHGap()) + 0.5d));
                }
            }
        }
        this.totalDistance -= (double) getScreenWidth();
        View view = null;
        if (!linearScrollCell.getHasIndicator() || this.totalDistance <= TangramUtils.DEFAULT_ZERO_MARGIN) {
            View view2 = this.indicatorContainer;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
            } else {
                view = view2;
            }
            view.setVisibility(8);
        } else {
            View view3 = this.indicator;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                view3 = null;
            }
            setViewColor(view3, linearScrollCell.getIndicatorColor());
            View view4 = this.indicatorContainer;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
                view4 = null;
            }
            setViewColor(view4, linearScrollCell.getDefaultIndicatorColor());
            View view5 = this.indicator;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                view5 = null;
            }
            setIndicatorMeasure(view5, MathKt.roundToInt(linearScrollCell.getIndicatorWidth()), MathKt.roundToInt(linearScrollCell.getIndicatorHeight()), 0);
            View view6 = this.indicatorContainer;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
                view6 = null;
            }
            setIndicatorMeasure(view6, MathKt.roundToInt(linearScrollCell.getDefaultIndicatorWidth()), MathKt.roundToInt(linearScrollCell.getIndicatorHeight()), MathKt.roundToInt(linearScrollCell.getIndicatorMargin()));
            View view7 = this.indicatorContainer;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicatorContainer");
            } else {
                view = view7;
            }
            view.setVisibility(0);
        }
        if (linearScrollCell.getScrollMarginLeft() > 0 || linearScrollCell.getScrollMarginRight() > 0) {
            setPadding(linearScrollCell.getScrollMarginLeft(), 0, linearScrollCell.getScrollMarginRight(), 0);
            setClipToPadding(false);
            setClipChildren(false);
        } else {
            setPadding(0, 0, 0, 0);
            setClipToPadding(true);
            setClipChildren(true);
        }
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        LinearScrollCell linearScrollCell = this.lSCell;
        Intrinsics.checkNotNull(linearScrollCell);
        recyclerView.setRecycledViewPool(linearScrollCell.getRecycledViewPool());
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        RecyclerView.ItemDecoration itemDecoration = this.itemDecoration;
        if (itemDecoration != null) {
            recyclerView3.removeItemDecoration(itemDecoration);
        }
        final LinearScrollCell linearScrollCell2 = this.lSCell;
        if (linearScrollCell2 == null) {
            return;
        }
        this.itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.disney.wdpro.tangram.structure.view.LinearScrollView.initRecyclerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, 0, 0);
                int size = linearScrollCell2.getMCells().size();
                Object tag = view.getTag(R.id.TANGRAM_LINEAR_SCROLL_POS);
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) tag).intValue();
                int size2 = (int) (((linearScrollCell2.getMCells().size() * 1.0f) / linearScrollCell2.getMaxRows()) + 0.5f);
                boolean z = (iIntValue + 1) % size2 == 0;
                int i = size - 1;
                if (iIntValue == i) {
                    z = true;
                }
                if (iIntValue % size2 == 0) {
                    outRect.right = linearScrollCell2.getHGap() / 2;
                    outRect.left = linearScrollCell2.getMarginGap();
                    return;
                }
                if (!z) {
                    outRect.left = linearScrollCell2.getHGap() / 2;
                    outRect.right = linearScrollCell2.getHGap() / 2;
                    return;
                }
                outRect.left = linearScrollCell2.getHGap() / 2;
                outRect.right = linearScrollCell2.getMarginGap();
                if (linearScrollCell2.getMaxRows() > 1 && size % linearScrollCell2.getMaxRows() == 1 && iIntValue == i) {
                    outRect.left = linearScrollCell2.getMarginGap();
                    outRect.right = linearScrollCell2.getMarginGap();
                }
            }
        };
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        RecyclerView.ItemDecoration itemDecoration2 = this.itemDecoration;
        Intrinsics.checkNotNull(itemDecoration2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ItemDecoration");
        recyclerView4.addItemDecoration(itemDecoration2);
        RecyclerView recyclerView5 = this.recyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView5 = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView5.getLayoutParams();
        if (!Double.isNaN(linearScrollCell2.getItemHeight())) {
            if (linearScrollCell2.getMaxRows() <= 1) {
                layoutParams.height = (int) (linearScrollCell2.getItemHeight() + ((double) 0.5f));
            } else {
                layoutParams.height = (int) ((linearScrollCell2.getItemHeight() * ((double) linearScrollCell2.getMaxRows())) + ((double) 0.5f));
            }
            if (linearScrollCell2.getMaxRows() > 1 && linearScrollCell2.getVGap() > 0) {
                layoutParams.height += (int) (((linearScrollCell2.getMaxRows() - 1) * linearScrollCell2.getVGap()) + 0.5f);
            }
        }
        RecyclerView recyclerView6 = this.recyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView6 = null;
        }
        recyclerView6.setLayoutParams(layoutParams);
        RecyclerView recyclerView7 = this.recyclerView;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView7 = null;
        }
        recyclerView7.setAdapter(linearScrollCell2.getLinearScrollAdapter());
        RecyclerView recyclerView8 = this.recyclerView;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView8 = null;
        }
        recyclerView8.addOnScrollListener(this.onScrollListener);
        if (linearScrollCell2.getRetainScrollState()) {
            RecyclerView recyclerView9 = this.recyclerView;
            if (recyclerView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView2 = recyclerView9;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            ((GridLayoutManager) layoutManager).onRestoreInstanceState(linearScrollCell2.getViewSavedState());
        }
    }

    private final void setIndicatorMeasure(View indicator, int width, int height, int margin) {
        if (indicator != null) {
            ViewGroup.LayoutParams layoutParams = indicator.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = height;
            if (margin > 0) {
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).topMargin = margin;
                } else if (layoutParams instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams).topMargin = margin;
                }
            }
            indicator.setLayoutParams(layoutParams);
        }
    }

    private final void setViewColor(View view, int color) {
        Intrinsics.checkNotNull(view);
        if (view.getBackground() instanceof GradientDrawable) {
            Drawable drawableMutate = view.getBackground().mutate();
            Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) drawableMutate).setColor(color);
        }
    }

    public final void cellInited(BaseCell<?> cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        if (cell instanceof LinearScrollCell) {
            LinearScrollCell linearScrollCell = (LinearScrollCell) cell;
            this.lSCell = linearScrollCell;
            GridLayoutManager gridLayoutManager = null;
            if (linearScrollCell.getMaxRows() > 1) {
                GridLayoutManager gridLayoutManager2 = this.layoutManager;
                if (gridLayoutManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                } else {
                    gridLayoutManager = gridLayoutManager2;
                }
                gridLayoutManager.setSpanCount(linearScrollCell.getMaxRows());
            } else {
                GridLayoutManager gridLayoutManager3 = this.layoutManager;
                if (gridLayoutManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                } else {
                    gridLayoutManager = gridLayoutManager3;
                }
                gridLayoutManager.setSpanCount(1);
            }
            this.totalDistanceOfIndicator = linearScrollCell.getDefaultIndicatorWidth() - linearScrollCell.getIndicatorWidth();
        }
    }

    @Override // com.disney.wdpro.tangram.structure.view.SupportRecycle
    public List<BinderViewHolder<?, ?>> getMViewHolders() {
        return this.mViewHolders;
    }

    public final void postBindView(BaseCell<?> cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        if (cell instanceof LinearScrollCell) {
            LinearScrollCell linearScrollCell = (LinearScrollCell) cell;
            setBackgroundColor(linearScrollCell.getBgColor());
            initRecyclerView();
            initIndicator();
            LinearScrollCell linearScrollCell2 = this.lSCell;
            if (linearScrollCell2 != null) {
                linearScrollCell2.recyclerView(this);
            }
            bindHeaderView(linearScrollCell.getMHeader());
            bindFooterView(linearScrollCell.getMFooter());
        }
    }

    public final void postUnBindView(BaseCell<?> cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        LinearScrollCell linearScrollCell = this.lSCell;
        if (linearScrollCell == null) {
            return;
        }
        GridLayoutManager gridLayoutManager = this.layoutManager;
        if (gridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            gridLayoutManager = null;
        }
        linearScrollCell.setViewSavedState(gridLayoutManager.onSaveInstanceState());
        this.totalDistance = TangramUtils.DEFAULT_ZERO_MARGIN;
        if (linearScrollCell.getHasIndicator()) {
            View view = this.indicator;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indicator");
                view = null;
            }
            view.setTranslationX(0.0f);
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.removeOnScrollListener(this.onScrollListener);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(null);
        this.lSCell = null;
        linearScrollCell.recyclerView(this);
    }
}
