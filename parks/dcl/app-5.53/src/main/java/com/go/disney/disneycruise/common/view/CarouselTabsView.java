package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CarouselTabsAdapter;
import com.go.disney.disneycruise.common.model.CarouselTabModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselTabsView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002'(B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J#\u0010\u001a\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0015J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0016J\u0006\u0010#\u001a\u00020\u0015J\u0016\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00060\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CarouselTabsView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter$CarouselTabClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "carouselTabsAdapter", "Lcom/go/disney/disneycruise/common/adapter/CarouselTabsAdapter;", "carouselTabsListener", "Lcom/go/disney/disneycruise/common/view/CarouselTabsView$CarouselTabsListener;", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "carouselTabsLinearSmoothScroller", "Lcom/go/disney/disneycruise/common/view/CarouselTabsView$CarouselTabsLinearSmoothScroller;", "scrollOffsetToLeft", "setMenuTabsListener", "", "onTabClicked", "categoryPosition", "categoryName", "", "setTabs", "categoryList", "", "Lcom/go/disney/disneycruise/common/model/CarouselTabModel;", "(Ljava/util/List;Ljava/lang/Integer;)V", "revealTabs", "onDraw", "c", "Landroid/graphics/Canvas;", "hideTabs", "changeSelectedCategory", "prevCategoryTabPosition", "currentCategoryTabPosition", "CarouselTabsListener", "CarouselTabsLinearSmoothScroller", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CarouselTabsView extends RecyclerView implements CarouselTabsAdapter.CarouselTabClickListener {
    private final CarouselTabsAdapter carouselTabsAdapter;
    private CarouselTabsLinearSmoothScroller carouselTabsLinearSmoothScroller;
    private CarouselTabsListener carouselTabsListener;
    private final LinearLayoutManager linearLayoutManager;
    private int scrollOffsetToLeft;

    /* JADX INFO: compiled from: CarouselTabsView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CarouselTabsView$CarouselTabsListener;", "", "onTabClicked", "", "categoryPosition", "", "categoryName", "", "onCategoryScrolledChanged", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface CarouselTabsListener {
        void onCategoryScrolledChanged(String categoryName);

        void onTabClicked(int categoryPosition, String categoryName);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarouselTabsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CarouselTabsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CarouselTabsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        CarouselTabsAdapter carouselTabsAdapter = new CarouselTabsAdapter(this);
        this.carouselTabsAdapter = carouselTabsAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.linearLayoutManager = linearLayoutManager;
        setHasFixedSize(true);
        SimpleItemAnimator itemAnimator = getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        itemAnimator.setSupportsChangeAnimations(false);
        setLayoutManager(linearLayoutManager);
        setAdapter(carouselTabsAdapter);
        this.carouselTabsLinearSmoothScroller = new CarouselTabsLinearSmoothScroller(this, this.scrollOffsetToLeft, context);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.go.disney.disneycruise.common.view.CarouselTabsView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if ((CarouselTabsView.this.getMeasuredWidth() <= 0 || CarouselTabsView.this.getMeasuredHeight() <= 0) && CarouselTabsView.this.getVisibility() == 0) {
                    return;
                }
                CarouselTabsView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                CarouselTabsView.this.carouselTabsLinearSmoothScroller.setScrollOffsetToLeft(CarouselTabsView.this.scrollOffsetToLeft);
            }
        });
        setVisibility(4);
    }

    public final void setMenuTabsListener(CarouselTabsListener carouselTabsListener) {
        Intrinsics.checkNotNullParameter(carouselTabsListener, "carouselTabsListener");
        this.carouselTabsListener = carouselTabsListener;
    }

    @Override // com.go.disney.disneycruise.common.adapter.CarouselTabsAdapter.CarouselTabClickListener
    public void onTabClicked(int categoryPosition, String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        CarouselTabsListener carouselTabsListener = this.carouselTabsListener;
        if (carouselTabsListener != null) {
            carouselTabsListener.onTabClicked(categoryPosition, categoryName);
        }
    }

    public final void setTabs(List<CarouselTabModel> categoryList, Integer scrollOffsetToLeft) {
        Intrinsics.checkNotNullParameter(categoryList, "categoryList");
        CarouselTabsAdapter carouselTabsAdapter = this.carouselTabsAdapter;
        if (scrollOffsetToLeft != null) {
            this.scrollOffsetToLeft = scrollOffsetToLeft.intValue();
            this.carouselTabsLinearSmoothScroller.setScrollOffsetToLeft(scrollOffsetToLeft.intValue());
        }
        carouselTabsAdapter.setItems(categoryList);
        carouselTabsAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void revealTabs() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        super.onDraw(c);
        if (this.carouselTabsAdapter.getItemCount() <= 0 || getMeasuredHeight() != 0) {
            return;
        }
        this.carouselTabsAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideTabs() {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            setVisibility(8);
        }
    }

    public final void changeSelectedCategory(int prevCategoryTabPosition, int currentCategoryTabPosition) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null || adapter.getItemCount() != 0) {
            this.carouselTabsLinearSmoothScroller.setTargetPosition(currentCategoryTabPosition);
            this.linearLayoutManager.startSmoothScroll(this.carouselTabsLinearSmoothScroller);
            CarouselTabModel itemAtIndex = this.carouselTabsAdapter.getItemAtIndex(currentCategoryTabPosition);
            CarouselTabsListener carouselTabsListener = this.carouselTabsListener;
            if (carouselTabsListener != null) {
                carouselTabsListener.onCategoryScrolledChanged(itemAtIndex.getName());
            }
            this.carouselTabsAdapter.selectCategoryByPosition(prevCategoryTabPosition, currentCategoryTabPosition);
        }
    }

    /* JADX INFO: compiled from: CarouselTabsView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CarouselTabsView$CarouselTabsLinearSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "", "scrollOffsetToLeft", "Landroid/content/Context;", "context", "<init>", "(Lcom/go/disney/disneycruise/common/view/CarouselTabsView;ILandroid/content/Context;)V", "getHorizontalSnapPreference", "()I", "Landroid/view/View;", "view", "snapPreference", "calculateDxToMakeVisible", "(Landroid/view/View;I)I", "I", "getScrollOffsetToLeft", "setScrollOffsetToLeft", "(I)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class CarouselTabsLinearSmoothScroller extends LinearSmoothScroller {
        private int scrollOffsetToLeft;
        final /* synthetic */ CarouselTabsView this$0;

        protected int getHorizontalSnapPreference() {
            return -1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarouselTabsLinearSmoothScroller(CarouselTabsView carouselTabsView, int i, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = carouselTabsView;
            this.scrollOffsetToLeft = i;
        }

        public final void setScrollOffsetToLeft(int i) {
            this.scrollOffsetToLeft = i;
        }

        public int calculateDxToMakeVisible(View view, int snapPreference) {
            return this.scrollOffsetToLeft + super.calculateDxToMakeVisible(view, snapPreference);
        }
    }
}
