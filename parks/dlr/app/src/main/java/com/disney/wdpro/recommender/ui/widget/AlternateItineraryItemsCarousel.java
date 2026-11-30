package com.disney.wdpro.recommender.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.a0;
import androidx.core.view.c0;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.interfaces.SwapExperiencesActions;
import com.disney.wdpro.recommender.core.interfaces.SwapExperiencesContainerActions;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.AlternateItineraryItemCarouselBinding;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itemdecoration.HorizontalSpaceItemDecoration;
import com.disney.wdpro.recommender.ui.peek_views.swap_experience.AlternateItineraryItemsCarouselAdapter;
import com.disney.wdpro.recommender.ui.widget.AlternateItineraryItemsCarousel;
import com.disney.wdpro.recommender.ui.widget.AlternateItineraryItemsCarouselScrollListener;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\u000f2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e¢\u0006\u0004\b \u0010!J7\u0010)\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010,J/\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u00101J?\u00106\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u00107J/\u00108\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarousel;", "Landroidx/core/widget/NestedScrollView;", "Landroidx/core/view/a0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentPosition", "previousPosition", "Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarouselScrollListener$Companion$ScrollSwipeDirection;", "swipeDirection", "", "updateOptionView", "(IILcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarouselScrollListener$Companion$ScrollSwipeDirection;)V", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "swapExperiencesActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActions", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesContainerActions;", "swapExperiencesContainerActions", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "setup", "(Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesContainerActions;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;)V", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lkotlin/collections/ArrayList;", "itineraryItemOptions", "populateCarousel", "(Ljava/util/ArrayList;)V", "Landroid/view/View;", "target", "dx", "dy", "", "consumed", "type", "onNestedPreScroll", "(Landroid/view/View;II[II)V", "onStopNestedScroll", "(Landroid/view/View;I)V", "child", "axes", "", "onStartNestedScroll", "(Landroid/view/View;Landroid/view/View;II)Z", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "onNestedScroll", "(Landroid/view/View;IIIII)V", "onNestedScrollAccepted", "(Landroid/view/View;Landroid/view/View;II)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroidx/core/view/c0;", "parentHelper", "Landroidx/core/view/c0;", "Landroidx/recyclerview/widget/v;", "pagerSnapHelper", "Landroidx/recyclerview/widget/v;", "Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "indicator", "Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "getIndicator", "()Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "setIndicator", "(Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;)V", "Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarouselScrollListener;", "carouselScrollListener", "Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarouselScrollListener;", "itineraryItemsOptionsListPosition", "I", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesContainerActions;", "Lcom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter;", "itineraryItemsOptionsAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter;", "getItineraryItemsOptionsAdapter", "()Lcom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter;", "setItineraryItemsOptionsAdapter", "(Lcom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter;)V", "Lcom/disney/wdpro/recommender/databinding/AlternateItineraryItemCarouselBinding;", "binding", "Lcom/disney/wdpro/recommender/databinding/AlternateItineraryItemCarouselBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/AlternateItineraryItemCarouselBinding;", "setBinding", "(Lcom/disney/wdpro/recommender/databinding/AlternateItineraryItemCarouselBinding;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class AlternateItineraryItemsCarousel extends NestedScrollView implements a0 {
    public static final int $stable = 8;

    @NotNull
    private AlternateItineraryItemCarouselBinding binding;

    @NotNull
    private AlternateItineraryItemsCarouselScrollListener carouselScrollListener;

    @NotNull
    private CarouselPageIndicator indicator;
    public AlternateItineraryItemsCarouselAdapter itineraryItemsOptionsAdapter;
    private int itineraryItemsOptionsListPosition;

    @NotNull
    private v pagerSnapHelper;

    @NotNull
    private c0 parentHelper;

    @Inject
    public RecommenderThemer recommenderThemer;
    private SwapExperiencesContainerActions swapExperiencesContainerActions;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlternateItineraryItemsCarousel(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(AlternateItineraryItemsCarousel alternateItineraryItemsCarousel, int i, int i2, AlternateItineraryItemsCarouselScrollListener.Companion.ScrollSwipeDirection scrollSwipeDirection) {
        Intrinsics.checkNotNullParameter(scrollSwipeDirection, "swipeDirection");
        alternateItineraryItemsCarousel.updateOptionView(i, i2, scrollSwipeDirection);
        return Unit.INSTANCE;
    }

    private final void updateOptionView(int currentPosition, int previousPosition, AlternateItineraryItemsCarouselScrollListener.Companion.ScrollSwipeDirection swipeDirection) {
        this.indicator.setCurrentPage(currentPosition);
        SwapExperiencesContainerActions swapExperiencesContainerActions = this.swapExperiencesContainerActions;
        if (swapExperiencesContainerActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swapExperiencesContainerActions");
            swapExperiencesContainerActions = null;
        }
        swapExperiencesContainerActions.updateCounter(currentPosition + 1);
        if (currentPosition != this.itineraryItemsOptionsListPosition) {
            this.itineraryItemsOptionsListPosition = currentPosition;
        }
    }

    @NotNull
    public final AlternateItineraryItemCarouselBinding getBinding() {
        return this.binding;
    }

    @NotNull
    public final CarouselPageIndicator getIndicator() {
        return this.indicator;
    }

    @NotNull
    public final AlternateItineraryItemsCarouselAdapter getItineraryItemsOptionsAdapter() {
        AlternateItineraryItemsCarouselAdapter alternateItineraryItemsCarouselAdapter = this.itineraryItemsOptionsAdapter;
        if (alternateItineraryItemsCarouselAdapter != null) {
            return alternateItineraryItemsCarouselAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryItemsOptionsAdapter");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public void onNestedPreScroll(@NotNull View target, int dx, int dy, @NotNull int[] consumed, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        dispatchNestedPreScroll(dx, dy, consumed, (int[]) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNestedScroll(@NotNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        int scrollY = getScrollY();
        scrollBy(0, dyUnconsumed);
        int scrollY2 = getScrollY() - scrollY;
        dispatchNestedScroll(0, scrollY2, 0, dxUnconsumed - scrollY2, (int[]) null);
    }

    public void onNestedScrollAccepted(@NotNull View child, @NotNull View target, int axes, int type) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.parentHelper.c(child, target, axes, type);
        startNestedScroll(2);
    }

    public boolean onStartNestedScroll(@NotNull View child, @NotNull View target, int axes, int type) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return (axes & 2) != 0;
    }

    public void onStopNestedScroll(@NotNull View target, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.parentHelper.e(target, type);
        stopNestedScroll();
    }

    public final void populateCarousel(@NotNull ArrayList<UIRecommenderItem> itineraryItemOptions) {
        Intrinsics.checkNotNullParameter(itineraryItemOptions, "itineraryItemOptions");
        this.indicator.setPages(itineraryItemOptions.size() - 1);
        getItineraryItemsOptionsAdapter().loadAlternateItineraryOptions(itineraryItemOptions);
        smoothScrollTo(0, 0);
        updateOptionView(0, -1, AlternateItineraryItemsCarouselScrollListener.Companion.ScrollSwipeDirection.SWIPE_LEFT);
    }

    public final void setBinding(@NotNull AlternateItineraryItemCarouselBinding alternateItineraryItemCarouselBinding) {
        Intrinsics.checkNotNullParameter(alternateItineraryItemCarouselBinding, "<set-?>");
        this.binding = alternateItineraryItemCarouselBinding;
    }

    public final void setIndicator(@NotNull CarouselPageIndicator carouselPageIndicator) {
        Intrinsics.checkNotNullParameter(carouselPageIndicator, "<set-?>");
        this.indicator = carouselPageIndicator;
    }

    public final void setItineraryItemsOptionsAdapter(@NotNull AlternateItineraryItemsCarouselAdapter alternateItineraryItemsCarouselAdapter) {
        Intrinsics.checkNotNullParameter(alternateItineraryItemsCarouselAdapter, "<set-?>");
        this.itineraryItemsOptionsAdapter = alternateItineraryItemsCarouselAdapter;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setup(@NotNull SwapExperiencesActions swapExperiencesActions, @NotNull RecommenderItemActions clickActions, @NotNull SwapExperiencesContainerActions swapExperiencesContainerActions, @NotNull ItineraryActions itineraryActions) {
        Intrinsics.checkNotNullParameter(swapExperiencesActions, "swapExperiencesActions");
        Intrinsics.checkNotNullParameter(clickActions, "clickActions");
        Intrinsics.checkNotNullParameter(swapExperiencesContainerActions, "swapExperiencesContainerActions");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        this.swapExperiencesContainerActions = swapExperiencesContainerActions;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        RecyclerView recyclerView = this.binding.itineraryItemsOptionsRv;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "itineraryItemsOptionsRv");
        setItineraryItemsOptionsAdapter(new AlternateItineraryItemsCarouselAdapter(context, recommenderThemer, recyclerView, swapExperiencesActions, clickActions, itineraryActions));
        this.binding.itineraryItemsOptionsRv.setAdapter(getItineraryItemsOptionsAdapter());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlternateItineraryItemsCarousel(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AlternateItineraryItemsCarousel(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pagerSnapHelper = new v();
        this.itineraryItemsOptionsListPosition = -1;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.parentHelper = new c0(this);
        AlternateItineraryItemCarouselBinding alternateItineraryItemCarouselBindingInflate = AlternateItineraryItemCarouselBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(alternateItineraryItemCarouselBindingInflate, "inflate(...)");
        this.binding = alternateItineraryItemCarouselBindingInflate;
        CarouselPageIndicator carouselPageIndicator = alternateItineraryItemCarouselBindingInflate.alternateItineraryOptionsIndicator;
        Intrinsics.checkNotNullExpressionValue(carouselPageIndicator, "alternateItineraryOptionsIndicator");
        this.indicator = carouselPageIndicator;
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(0);
        this.binding.itineraryItemsOptionsRv.addItemDecoration(new HorizontalSpaceItemDecoration(getResources().getDimensionPixelSize(R.dimen.margin_xsmall)));
        this.binding.itineraryItemsOptionsRv.setLayoutManager(linearLayoutManager);
        this.binding.itineraryItemsOptionsRv.setNestedScrollingEnabled(false);
        if (!((AccessibilityManager) systemService).isEnabled()) {
            this.pagerSnapHelper.attachToRecyclerView(this.binding.itineraryItemsOptionsRv);
        }
        this.carouselScrollListener = new AlternateItineraryItemsCarouselScrollListener(this.pagerSnapHelper, new Function3() { // from class: y50.a
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AlternateItineraryItemsCarousel._init_$lambda$0(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (AlternateItineraryItemsCarouselScrollListener.Companion.ScrollSwipeDirection) obj3);
            }
        });
        this.binding.itineraryItemsOptionsRv.clearOnScrollListeners();
        this.binding.itineraryItemsOptionsRv.addOnScrollListener(this.carouselScrollListener);
    }

    public /* synthetic */ AlternateItineraryItemsCarousel(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
