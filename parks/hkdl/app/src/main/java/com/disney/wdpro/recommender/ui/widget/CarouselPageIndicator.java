package com.disney.wdpro.recommender.ui.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.a;
import b40.b;
import b40.d;
import com.disney.wdpro.service.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fR*\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R*\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u0014R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010\u0014R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010\u0014R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0014R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "a", "()V", "c", "Landroid/view/View;", "b", "()Landroid/view/View;", "d", Constants.VALUE, "currentPage", "I", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "pages", "getPages", "setPages", "currentPageColor", "getCurrentPageColor", "setCurrentPageColor", "unselectedPageColor", "getUnselectedPageColor", "setUnselectedPageColor", "normalDotWidth", "dotHeight", "highlightedDotWidth", "dotSpacing", "dpAsPixels", "", "pageDots", "Ljava/util/List;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselPageIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselPageIndicator.kt\ncom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1869#2,2:116\n1878#2,3:118\n*S KotlinDebug\n*F\n+ 1 CarouselPageIndicator.kt\ncom/disney/wdpro/recommender/ui/widget/CarouselPageIndicator\n*L\n60#1:116,2\n97#1:118,3\n*E\n"})
public final class CarouselPageIndicator extends LinearLayout {
    private int currentPage;
    private int currentPageColor;
    private final int dotHeight;
    private final int dotSpacing;
    private int dpAsPixels;
    private final int highlightedDotWidth;
    private final int normalDotWidth;
    private List<View> pageDots;
    private int pages;
    private int unselectedPageColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarouselPageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void a() {
        Iterator<T> it = this.pageDots.iterator();
        while (it.hasNext()) {
            removeView((View) it.next());
        }
        this.pageDots.clear();
    }

    private final View b() {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.normalDotWidth, this.dotHeight);
        layoutParams.setMarginStart(this.dpAsPixels / 2);
        layoutParams.setMarginEnd(this.dpAsPixels / 2);
        view.setLayoutParams(layoutParams);
        view.setBackgroundResource(d.rounded_corners);
        Drawable background = view.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        background.setColorFilter(new PorterDuffColorFilter(this.unselectedPageColor, PorterDuff.Mode.SRC_ATOP));
        view.postInvalidate();
        return view;
    }

    private final void c() {
        int i = this.pages;
        int i2 = 0;
        if (i <= 1) {
            i = 0;
        }
        if (i >= 0) {
            while (true) {
                View viewB = b();
                this.pageDots.add(viewB);
                addView(viewB);
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        postInvalidate();
    }

    private final void d() {
        int i;
        int i2 = 0;
        for (Object obj : this.pageDots) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
            if (i2 == this.currentPage) {
                i = this.currentPageColor;
                layoutParams.width = this.highlightedDotWidth;
            } else {
                i = this.unselectedPageColor;
                layoutParams.width = this.normalDotWidth;
            }
            background.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP));
            view.setLayoutParams(layoutParams);
            view.postInvalidate();
            i2 = i3;
        }
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final int getCurrentPageColor() {
        return this.currentPageColor;
    }

    public final int getPages() {
        return this.pages;
    }

    public final int getUnselectedPageColor() {
        return this.unselectedPageColor;
    }

    public final void setCurrentPage(int i) {
        this.currentPage = i;
        d();
    }

    public final void setCurrentPageColor(int i) {
        this.currentPageColor = i;
        d();
    }

    public final void setPages(int i) {
        this.pages = i;
        a();
        c();
    }

    public final void setUnselectedPageColor(int i) {
        this.unselectedPageColor = i;
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarouselPageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentPageColor = -1;
        this.unselectedPageColor = a.getColor(context, b.unselected_page_color);
        this.normalDotWidth = 14;
        this.dotHeight = 14;
        this.highlightedDotWidth = 14;
        this.dotSpacing = 14;
        this.pageDots = new ArrayList();
        int i2 = (int) (14 * getResources().getDisplayMetrics().density);
        this.dpAsPixels = i2;
        setPadding(i2, getPaddingTop(), this.dpAsPixels, getPaddingBottom());
    }

    public /* synthetic */ CarouselPageIndicator(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
