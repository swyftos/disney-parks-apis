package com.disney.wdpro.tangram_ui.mycenter;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.tangram.R;
import com.disney.wdpro.tangram.core.adapter.BinderViewHolder;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.view.SupportRecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u00192\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cJ\u0012\u0010\u001d\u001a\u00020\u00192\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cJ\u0012\u0010\u001e\u001a\u00020\u00192\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cJ\b\u0010\u001f\u001a\u00020\u0019H\u0002J\u001a\u0010 \u001a\u00020\u00192\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010\u001cH\u0002J\u0014\u0010\"\u001a\u00020#2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002J\u0006\u0010$\u001a\u00020\u0013R\"\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollView;", "Landroid/widget/LinearLayout;", "Lcom/disney/wdpro/tangram/structure/view/SupportRecycle;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mViewHolders", "", "Lcom/disney/wdpro/tangram/core/adapter/BinderViewHolder;", "getMViewHolders", "()Ljava/util/List;", "lSCell", "Lcom/disney/wdpro/tangram_ui/mycenter/MyCenterLinearScrollCell;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "itemDecoration", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "init", "", "cellInited", "cell", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "postBindView", "postUnBindView", "initRecyclerView", "bindHeaderView", "Landroid/view/View;", "initHeaderLayoutParams", "Landroid/widget/LinearLayout$LayoutParams;", "getRecyclerView", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyCenterLinearScrollView extends LinearLayout implements SupportRecycle {
    private RecyclerView.ItemDecoration itemDecoration;
    private MyCenterLinearScrollCell lSCell;
    private GridLayoutManager layoutManager;
    private final List<BinderViewHolder<?, ?>> mViewHolders;
    private RecyclerView recyclerView;

    public MyCenterLinearScrollView(Context context) {
        this(context, null, 0, 6, null);
    }

    public MyCenterLinearScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public MyCenterLinearScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mViewHolders = new ArrayList();
        init();
    }

    public /* synthetic */ MyCenterLinearScrollView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void bindHeaderView(BaseCell<? extends View> cell) {
        if (cell == null || !cell.isValid()) {
            return;
        }
        MyCenterLinearScrollCell myCenterLinearScrollCell = this.lSCell;
        View viewFromRecycler = myCenterLinearScrollCell != null ? myCenterLinearScrollCell.getViewFromRecycler(cell, this) : null;
        if (viewFromRecycler != null) {
            viewFromRecycler.setId(R.id.TANGRAM_BANNER_HEADER_ID);
            addView(viewFromRecycler, 0, initHeaderLayoutParams(cell));
        }
    }

    private final void init() {
        setGravity(1);
        setOrientation(1);
        View.inflate(getContext(), com.disney.wdpro.tangram_ui.R.layout.mycenter_linearscroll_view, this);
        setClickable(true);
        View viewFindViewById = findViewById(com.disney.wdpro.tangram_ui.R.id.mycenter_linearscrollview_container);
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
    }

    private final LinearLayout.LayoutParams initHeaderLayoutParams(BaseCell<?> cell) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Style style = cell.getStyle();
        if (style != null) {
            layoutParams.topMargin = style.getMargin()[1];
            layoutParams.leftMargin = style.getMargin()[0];
            layoutParams.bottomMargin = style.getMargin()[3];
            layoutParams.rightMargin = style.getMargin()[2];
        }
        if (layoutParams.bottomMargin == 0) {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.bottomMargin = -densityUtils.dipToPx(context, 2.0f);
        }
        return layoutParams;
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        MyCenterLinearScrollCell myCenterLinearScrollCell = this.lSCell;
        Intrinsics.checkNotNull(myCenterLinearScrollCell);
        recyclerView.setRecycledViewPool(myCenterLinearScrollCell.getRecycledViewPool());
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        RecyclerView.ItemDecoration itemDecoration = this.itemDecoration;
        if (itemDecoration != null) {
            recyclerView3.removeItemDecoration(itemDecoration);
        }
        final MyCenterLinearScrollCell myCenterLinearScrollCell2 = this.lSCell;
        if (myCenterLinearScrollCell2 == null) {
            return;
        }
        this.itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.disney.wdpro.tangram_ui.mycenter.MyCenterLinearScrollView.initRecyclerView.2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, 0, 0);
                int size = myCenterLinearScrollCell2.getMCells().size();
                Object tag = view.getTag(R.id.TANGRAM_LINEAR_SCROLL_POS);
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) tag).intValue();
                int size2 = (int) (((myCenterLinearScrollCell2.getMCells().size() * 1.0f) / myCenterLinearScrollCell2.getMaxRows()) + 0.5f);
                boolean z = (iIntValue + 1) % size2 == 0;
                int i = size - 1;
                if (iIntValue == i) {
                    z = true;
                }
                if (iIntValue % size2 == 0) {
                    outRect.right = myCenterLinearScrollCell2.getHGap() / 2;
                    outRect.left = myCenterLinearScrollCell2.getMarginGap();
                    return;
                }
                if (!z) {
                    outRect.left = myCenterLinearScrollCell2.getHGap() / 2;
                    outRect.right = myCenterLinearScrollCell2.getHGap() / 2;
                    return;
                }
                outRect.left = myCenterLinearScrollCell2.getHGap() / 2;
                outRect.right = myCenterLinearScrollCell2.getMarginGap();
                if (myCenterLinearScrollCell2.getMaxRows() > 1 && size % myCenterLinearScrollCell2.getMaxRows() == 1 && iIntValue == i) {
                    outRect.left = myCenterLinearScrollCell2.getMarginGap();
                    outRect.right = myCenterLinearScrollCell2.getMarginGap();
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
        recyclerView5.setAdapter(myCenterLinearScrollCell2.getLinearScrollAdapter());
        if (myCenterLinearScrollCell2.getRetainScrollState()) {
            RecyclerView recyclerView6 = this.recyclerView;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView2 = recyclerView6;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            ((GridLayoutManager) layoutManager).onRestoreInstanceState(myCenterLinearScrollCell2.getViewSavedState());
        }
    }

    public final void cellInited(BaseCell<?> cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        if (cell instanceof MyCenterLinearScrollCell) {
            MyCenterLinearScrollCell myCenterLinearScrollCell = (MyCenterLinearScrollCell) cell;
            this.lSCell = myCenterLinearScrollCell;
            GridLayoutManager gridLayoutManager = null;
            if (myCenterLinearScrollCell.getMaxRows() > 1) {
                GridLayoutManager gridLayoutManager2 = this.layoutManager;
                if (gridLayoutManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                } else {
                    gridLayoutManager = gridLayoutManager2;
                }
                gridLayoutManager.setSpanCount(myCenterLinearScrollCell.getMaxRows());
                return;
            }
            GridLayoutManager gridLayoutManager3 = this.layoutManager;
            if (gridLayoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            } else {
                gridLayoutManager = gridLayoutManager3;
            }
            gridLayoutManager.setSpanCount(1);
        }
    }

    @Override // com.disney.wdpro.tangram.structure.view.SupportRecycle
    public List<BinderViewHolder<?, ?>> getMViewHolders() {
        return this.mViewHolders;
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    public final void postBindView(BaseCell<?> cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        if (cell instanceof MyCenterLinearScrollCell) {
            MyCenterLinearScrollCell myCenterLinearScrollCell = (MyCenterLinearScrollCell) cell;
            setBackgroundColor(myCenterLinearScrollCell.getBgColor());
            initRecyclerView();
            MyCenterLinearScrollCell myCenterLinearScrollCell2 = this.lSCell;
            if (myCenterLinearScrollCell2 != null) {
                myCenterLinearScrollCell2.recyclerView(this);
            }
            bindHeaderView(myCenterLinearScrollCell.getMHeader());
        }
    }

    public final void postUnBindView(BaseCell<?> cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        MyCenterLinearScrollCell myCenterLinearScrollCell = this.lSCell;
        if (myCenterLinearScrollCell == null) {
            return;
        }
        GridLayoutManager gridLayoutManager = this.layoutManager;
        if (gridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            gridLayoutManager = null;
        }
        myCenterLinearScrollCell.setViewSavedState(gridLayoutManager.onSaveInstanceState());
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter(null);
        this.lSCell = null;
        myCenterLinearScrollCell.recyclerView(this);
    }
}
