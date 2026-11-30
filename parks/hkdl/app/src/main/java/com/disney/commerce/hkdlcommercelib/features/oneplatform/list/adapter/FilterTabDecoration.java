package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSection;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.model.OnePlatformSectionItem;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B2\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'R/\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010)R&\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/FilterTabDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", "index", C4Constants.LogDomain.DEFAULT, "onClickTab", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter;", "adapter", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter;)V", "Landroid/widget/HorizontalScrollView;", "horizontalScrollView", "updateItemBounds", "(Landroid/widget/HorizontalScrollView;)V", "itemPosition", "tabSectionIndex", "getPositionToDisplayHeader", "(II)Ljava/lang/Integer;", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$b0;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$b0;)V", "Landroid/view/MotionEvent;", "event", C4Constants.LogDomain.DEFAULT, "handleTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lkotlin/jvm/functions/Function1;", "Lcom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/OnePlatformListAdapter;", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "itemBounds", "Ljava/util/List;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFilterTabDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterTabDecoration.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/FilterTabDecoration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,166:1\n808#2,11:167\n1869#2,2:192\n27#3,7:178\n27#3,7:185\n*S KotlinDebug\n*F\n+ 1 FilterTabDecoration.kt\ncom/disney/commerce/hkdlcommercelib/features/oneplatform/list/adapter/FilterTabDecoration\n*L\n36#1:167,11\n156#1:192,2\n87#1:178,7\n104#1:185,7\n*E\n"})
public final class FilterTabDecoration extends RecyclerView.p {
    public static final int $stable = 8;
    private final OnePlatformListAdapter adapter;
    private final List<Pair<Rect, Integer>> itemBounds;
    private final Function1<Integer, Unit> onClickTab;

    /* JADX WARN: Multi-variable type inference failed */
    public FilterTabDecoration(Function1<? super Integer, Unit> function1, OnePlatformListAdapter onePlatformListAdapter) {
        Intrinsics.checkNotNullParameter(function1, "onClickTab");
        Intrinsics.checkNotNullParameter(onePlatformListAdapter, "adapter");
        this.onClickTab = function1;
        this.adapter = onePlatformListAdapter;
        this.itemBounds = new ArrayList();
    }

    private final Integer getPositionToDisplayHeader(int itemPosition, int tabSectionIndex) {
        if (itemPosition >= tabSectionIndex) {
            return Integer.valueOf(itemPosition);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDrawOver$lambda$0(FilterTabDecoration filterTabDecoration, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        filterTabDecoration.onClickTab.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    private final void updateItemBounds(HorizontalScrollView horizontalScrollView) {
        this.itemBounds.clear();
        LinearLayout linearLayout = (LinearLayout) horizontalScrollView.findViewById(R.id.tab_scroll_content_view);
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            this.itemBounds.add(TuplesKt.to(new Rect(childAt.getLeft() + horizontalScrollView.getScrollX(), childAt.getTop(), childAt.getRight() + horizontalScrollView.getScrollX(), childAt.getBottom()), Integer.valueOf(i)));
        }
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.b0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.x0(view) == -1) {
            return;
        }
        outRect.top = 0;
    }

    public final boolean handleTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() != 0) {
            return false;
        }
        int x = (int) event.getX();
        int y = (int) event.getY();
        Iterator<T> it = this.itemBounds.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Rect rect = (Rect) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            if (rect.contains(x, y)) {
                this.onClickTab.invoke(Integer.valueOf(iIntValue));
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"UseKtx"})
    public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.b0 state) {
        int iFindFirstVisibleItemPosition;
        Integer positionToDisplayHeader;
        int iX0;
        Integer positionToDisplayHeader2;
        View childAt;
        int top;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(canvas, parent, state);
        LinearLayoutManager layoutManager = parent.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) == -1) {
            return;
        }
        Iterable data = this.adapter.getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (obj instanceof OnePlatformSectionItem.ItemFilterTabSection) {
                arrayList.add(obj);
            }
        }
        OnePlatformSectionItem.ItemFilterTabSection itemFilterTabSection = (OnePlatformSectionItem.ItemFilterTabSection) CollectionsKt.firstOrNull(arrayList);
        if (itemFilterTabSection == null) {
            return;
        }
        int iIndexOf = this.adapter.getData().indexOf(itemFilterTabSection);
        List<OnePlatformSection> list = itemFilterTabSection.getList();
        if (list == null || (positionToDisplayHeader = getPositionToDisplayHeader(iFindFirstVisibleItemPosition, iIndexOf)) == null) {
            return;
        }
        int iIntValue = positionToDisplayHeader.intValue();
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.commerce_one_platform_list_tab_section, (ViewGroup) parent, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) viewInflate;
        LinearLayout linearLayout = (LinearLayout) horizontalScrollView.findViewById(R.id.tab_scroll_content_view);
        OnePlatformListAdapter.Companion companion = OnePlatformListAdapter.INSTANCE;
        Function2<? super Integer, ? super String, Unit> function2 = new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.adapter.a
            public final Object invoke(Object obj2, Object obj3) {
                return FilterTabDecoration.onDrawOver$lambda$0(this.a, ((Integer) obj2).intValue(), (String) obj3);
            }
        };
        Intrinsics.checkNotNull(linearLayout);
        companion.invalidateFilterTabSection(function2, list, horizontalScrollView, linearLayout);
        updateItemBounds(horizontalScrollView);
        horizontalScrollView.measure(View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        horizontalScrollView.layout(0, 0, horizontalScrollView.getMeasuredWidth(), horizontalScrollView.getMeasuredHeight());
        int iSave = canvas.save();
        try {
            horizontalScrollView.draw(canvas);
            canvas.restore();
            canvas.restoreToCount(iSave);
            View childAt2 = parent.getChildAt(0);
            if (childAt2 == null || (positionToDisplayHeader2 = getPositionToDisplayHeader((iX0 = parent.x0(childAt2) + 1), iIndexOf)) == null || positionToDisplayHeader2.intValue() == iIntValue || this.adapter.getItemViewType(iX0) != iIndexOf || (childAt = parent.getChildAt(1)) == null || (top = childAt.getTop() - horizontalScrollView.getMeasuredHeight()) >= horizontalScrollView.getMeasuredHeight()) {
                return;
            }
            int iSave2 = canvas.save();
            try {
                canvas.translate(BitmapDescriptorFactory.HUE_RED, top);
                horizontalScrollView.draw(canvas);
                canvas.restore();
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }
}
