package com.disney.wdpro.sag.util.decorations;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ViewExtensionsKt;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BP\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R/\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R$\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000200\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/sag/util/decorations/HeaderItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "", "shouldFadeOutHeader", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", ServicesConstants.NAME, "itemPosition", "isHeader", "idButtonToClick", "isClickable", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;ZLkotlin/jvm/functions/Function1;IZ)V", "Landroid/view/View;", "getHeaderViewForItem", "(ILandroidx/recyclerview/widget/RecyclerView;)Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "header", "paddingTop", "", "drawHeader", "(Landroid/graphics/Canvas;Landroid/view/View;I)V", "c", "currentHeader", "nextHeader", "moveHeader", "(Landroid/graphics/Canvas;Landroid/view/View;Landroid/view/View;I)V", "contactPoint", "getChildInContact", "(Landroidx/recyclerview/widget/RecyclerView;I)Landroid/view/View;", "Landroid/view/ViewGroup;", "view", "fixLayoutSize", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "getHeaderPositionForItem", "(I)I", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Z", "Lkotlin/jvm/functions/Function1;", "I", "Lkotlin/Pair;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lkotlin/Pair;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderItemDecoration.kt\ncom/disney/wdpro/sag/util/decorations/HeaderItemDecoration\n+ 2 HeaderItemDecoration.kt\ncom/disney/wdpro/sag/util/decorations/HeaderItemDecorationKt\n*L\n1#1,208:1\n205#2,4:209\n*S KotlinDebug\n*F\n+ 1 HeaderItemDecoration.kt\ncom/disney/wdpro/sag/util/decorations/HeaderItemDecoration\n*L\n36#1:209,4\n*E\n"})
public final class HeaderItemDecoration extends RecyclerView.p {
    public static final int $stable = 8;

    @Nullable
    private Pair<Integer, ? extends RecyclerView.g0> currentHeader;
    private final int idButtonToClick;

    @NotNull
    private final Function1<Integer, Boolean> isHeader;
    private final boolean shouldFadeOutHeader;

    /* JADX WARN: Multi-variable type inference failed */
    public HeaderItemDecoration(@NotNull RecyclerView recyclerView, boolean z, @NotNull Function1<? super Integer, Boolean> function1, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(function1, "isHeader");
        this.shouldFadeOutHeader = z;
        this.isHeader = function1;
        this.idButtonToClick = i;
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new RecyclerView.j() { // from class: com.disney.wdpro.sag.util.decorations.HeaderItemDecoration.1
                public void onChanged() {
                    HeaderItemDecoration.this.currentHeader = null;
                }
            });
        }
        recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.sag.util.decorations.HeaderItemDecoration$special$$inlined$doOnEachNextLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                Intrinsics.checkNotNull(view);
                this.this$0.currentHeader = null;
            }
        });
        if (z2) {
            recyclerView.addOnItemTouchListener(new RecyclerView.a0() { // from class: com.disney.wdpro.sag.util.decorations.HeaderItemDecoration.3
                public boolean onInterceptTouchEvent(RecyclerView recyclerView2, MotionEvent motionEvent) {
                    RecyclerView.g0 g0Var;
                    View view;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                    boolean z3 = true;
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                        Pair pair = HeaderItemDecoration.this.currentHeader;
                        View viewFindViewById = (pair == null || (g0Var = (RecyclerView.g0) pair.getSecond()) == null || (view = g0Var.itemView) == null) ? null : view.findViewById(HeaderItemDecoration.this.idButtonToClick);
                        if (motionEvent.getAction() == 0) {
                            if (viewFindViewById != null) {
                                viewFindViewById.setPressed(ViewExtensionsKt.containsPoint(viewFindViewById, motionEvent.getX(), motionEvent.getY()));
                                recyclerView2.scrollBy(recyclerView2.getScrollX(), recyclerView2.getScrollY() + 1);
                                return false;
                            }
                        } else if (motionEvent.getAction() == 1) {
                            if (viewFindViewById != null && viewFindViewById.isPressed() && ViewExtensionsKt.containsPoint(viewFindViewById, motionEvent.getX(), motionEvent.getY())) {
                                viewFindViewById.performClick();
                            } else {
                                z3 = false;
                            }
                            if (viewFindViewById != null) {
                                viewFindViewById.setPressed(false);
                            }
                            return z3;
                        }
                    }
                    return false;
                }
            });
        }
    }

    private final void drawHeader(Canvas canvas, View header, int paddingTop) {
        canvas.save();
        canvas.translate(0.0f, paddingTop);
        header.draw(canvas);
        canvas.restore();
    }

    private final void fixLayoutSize(ViewGroup parent, View view) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824), parent.getPaddingLeft() + parent.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(parent.getHeight(), 0), parent.getPaddingTop() + parent.getPaddingBottom(), view.getLayoutParams().height));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private final View getChildInContact(RecyclerView parent, int contactPoint) {
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            Rect rect = new Rect();
            parent.getDecoratedBoundsWithMargins(childAt, rect);
            if (rect.bottom > contactPoint && rect.top <= contactPoint) {
                return childAt;
            }
        }
        return null;
    }

    private final int getHeaderPositionForItem(int itemPosition) {
        while (!((Boolean) this.isHeader.invoke(Integer.valueOf(itemPosition))).booleanValue()) {
            itemPosition--;
            if (itemPosition < 0) {
                return -1;
            }
        }
        return itemPosition;
    }

    private final View getHeaderViewForItem(int itemPosition, RecyclerView parent) {
        int headerPositionForItem;
        RecyclerView.h adapter;
        Pair<Integer, ? extends RecyclerView.g0> pair;
        RecyclerView.g0 g0Var;
        RecyclerView.g0 g0Var2;
        if (parent.getAdapter() != null && (headerPositionForItem = getHeaderPositionForItem(itemPosition)) != -1 && (adapter = parent.getAdapter()) != null) {
            int itemViewType = adapter.getItemViewType(headerPositionForItem);
            Pair<Integer, ? extends RecyclerView.g0> pair2 = this.currentHeader;
            if (pair2 != null && ((Number) pair2.getFirst()).intValue() == headerPositionForItem && (pair = this.currentHeader) != null && (g0Var = (RecyclerView.g0) pair.getSecond()) != null && g0Var.getItemViewType() == itemViewType) {
                Pair<Integer, ? extends RecyclerView.g0> pair3 = this.currentHeader;
                if (pair3 == null || (g0Var2 = (RecyclerView.g0) pair3.getSecond()) == null) {
                    return null;
                }
                return g0Var2.itemView;
            }
            RecyclerView.h adapter2 = parent.getAdapter();
            RecyclerView.g0 g0VarCreateViewHolder = adapter2 != null ? adapter2.createViewHolder(parent, itemViewType) : null;
            if (g0VarCreateViewHolder != null) {
                RecyclerView.h adapter3 = parent.getAdapter();
                if (adapter3 != null) {
                    adapter3.onBindViewHolder(g0VarCreateViewHolder, headerPositionForItem);
                }
                View view = g0VarCreateViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                fixLayoutSize(parent, view);
                this.currentHeader = TuplesKt.to(Integer.valueOf(headerPositionForItem), g0VarCreateViewHolder);
            }
            if (g0VarCreateViewHolder != null) {
                return g0VarCreateViewHolder.itemView;
            }
        }
        return null;
    }

    private final void moveHeader(Canvas c, View currentHeader, View nextHeader, int paddingTop) {
        c.save();
        if (this.shouldFadeOutHeader) {
            c.saveLayerAlpha(new RectF(0.0f, 0.0f, c.getWidth(), c.getHeight()), (int) (((nextHeader.getTop() - paddingTop) / nextHeader.getHeight()) * 255));
        } else {
            c.clipRect(0, paddingTop, c.getWidth(), currentHeader.getHeight() + paddingTop);
        }
        c.translate(0.0f, nextHeader.getTop() - currentHeader.getHeight());
        currentHeader.draw(c);
        if (this.shouldFadeOutHeader) {
            c.restore();
        }
        c.restore();
    }

    public void onDrawOver(@NotNull Canvas canvas, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        int childAdapterPosition;
        View headerViewForItem;
        View childInContact;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(canvas, parent, state);
        View viewFindChildViewUnder = parent.findChildViewUnder(parent.getPaddingLeft(), parent.getPaddingTop());
        if (viewFindChildViewUnder == null || (childAdapterPosition = parent.getChildAdapterPosition(viewFindChildViewUnder)) == -1 || (headerViewForItem = getHeaderViewForItem(childAdapterPosition, parent)) == null || (childInContact = getChildInContact(parent, headerViewForItem.getBottom() + parent.getPaddingTop())) == null) {
            return;
        }
        if (((Boolean) this.isHeader.invoke(Integer.valueOf(parent.getChildAdapterPosition(childInContact)))).booleanValue()) {
            moveHeader(canvas, headerViewForItem, childInContact, parent.getPaddingTop());
        } else {
            drawHeader(canvas, headerViewForItem, parent.getPaddingTop());
        }
    }

    public /* synthetic */ HeaderItemDecoration(RecyclerView recyclerView, boolean z, Function1 function1, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(recyclerView, (i2 & 2) != 0 ? false : z, function1, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? true : z2);
    }
}
