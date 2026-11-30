package com.disney.wdpro.recommender.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.b0;
import androidx.core.view.z;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.v;
import b50.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m40.b;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010 \u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarousel;", "Landroidx/core/widget/NestedScrollView;", "Landroidx/core/view/z;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "target", "dx", "dy", "", "consumed", "type", "", "l", "(Landroid/view/View;II[II)V", "i", "(Landroid/view/View;I)V", "child", "axes", "", "p", "(Landroid/view/View;Landroid/view/View;II)Z", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "j", "(Landroid/view/View;IIIII)V", "h", "(Landroid/view/View;Landroid/view/View;II)V", "Landroidx/core/view/b0;", "parentHelper", "Landroidx/core/view/b0;", "Landroidx/recyclerview/widget/v;", "pagerSnapHelper", "Landroidx/recyclerview/widget/v;", "Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "indicator", "Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "getIndicator", "()Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "setIndicator", "(Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;)V", "itineraryItemsOptionsListPosition", "I", "Li60/a;", "itineraryItemsOptionsAdapter", "Li60/a;", "getItineraryItemsOptionsAdapter", "()Li60/a;", "setItineraryItemsOptionsAdapter", "(Li60/a;)V", "Lb50/a;", "binding", "Lb50/a;", "getBinding", "()Lb50/a;", "setBinding", "(Lb50/a;)V", "Lx40/e;", "recommenderThemer", "Lx40/e;", "getRecommenderThemer", "()Lx40/e;", "setRecommenderThemer", "(Lx40/e;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AlternateItineraryItemsCarousel extends NestedScrollView implements z {
    private a binding;
    private CarouselPageIndicator indicator;
    public i60.a itineraryItemsOptionsAdapter;
    private int itineraryItemsOptionsListPosition;
    private v pagerSnapHelper;
    private b0 parentHelper;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlternateItineraryItemsCarousel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final a getBinding() {
        return this.binding;
    }

    public final CarouselPageIndicator getIndicator() {
        return this.indicator;
    }

    public final i60.a getItineraryItemsOptionsAdapter() {
        Intrinsics.throwUninitializedPropertyAccessException("itineraryItemsOptionsAdapter");
        return null;
    }

    public final e getRecommenderThemer() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public void h(View child, View target, int axes, int type) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.parentHelper.c(child, target, axes, type);
        startNestedScroll(2);
    }

    public void i(View target, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.parentHelper.e(target, type);
        stopNestedScroll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        int scrollY = getScrollY();
        scrollBy(0, dyUnconsumed);
        int scrollY2 = getScrollY() - scrollY;
        dispatchNestedScroll(0, scrollY2, 0, dxUnconsumed - scrollY2, (int[]) null);
    }

    public void l(View target, int dx, int dy, int[] consumed, int type) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        dispatchNestedPreScroll(dx, dy, consumed, (int[]) null);
    }

    public boolean p(View child, View target, int axes, int type) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return (axes & 2) != 0;
    }

    public final void setBinding(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.binding = aVar;
    }

    public final void setIndicator(CarouselPageIndicator carouselPageIndicator) {
        Intrinsics.checkNotNullParameter(carouselPageIndicator, "<set-?>");
        this.indicator = carouselPageIndicator;
    }

    public final void setItineraryItemsOptionsAdapter(i60.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.itineraryItemsOptionsAdapter = aVar;
    }

    public final void setRecommenderThemer(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlternateItineraryItemsCarousel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pagerSnapHelper = new v();
        this.itineraryItemsOptionsListPosition = -1;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((b) applicationContext).a();
        throw null;
    }

    public /* synthetic */ AlternateItineraryItemsCarousel(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
