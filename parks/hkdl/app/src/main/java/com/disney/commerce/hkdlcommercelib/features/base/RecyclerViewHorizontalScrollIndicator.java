package com.disney.commerce.hkdlcommercelib.features.base;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u001b\u0010(\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010$R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/base/RecyclerViewHorizontalScrollIndicator;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "c", C4Constants.LogDomain.DEFAULT, "indicatorStartX", "indicatorPosY", C4Constants.LogDomain.DEFAULT, "highlightPosition", "progress", "itemWidth", "itemCount", C4Constants.LogDomain.DEFAULT, "drawHighlights", "(Landroid/graphics/Canvas;FFIFII)V", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$b0;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "indicatorHeight$delegate", "Lkotlin/Lazy;", "getIndicatorHeight", "()F", "indicatorHeight", "Landroid/graphics/Paint;", "paintActive$delegate", "getPaintActive", "()Landroid/graphics/Paint;", "paintActive", "patinInactive$delegate", "getPatinInactive", "patinInactive", "Landroid/view/animation/Interpolator;", "mInterpolator$delegate", "getMInterpolator", "()Landroid/view/animation/Interpolator;", "mInterpolator", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RecyclerViewHorizontalScrollIndicator extends RecyclerView.p {
    public static final int $stable = 8;
    private final Context context;

    /* JADX INFO: renamed from: indicatorHeight$delegate, reason: from kotlin metadata */
    private final Lazy indicatorHeight;

    /* JADX INFO: renamed from: mInterpolator$delegate, reason: from kotlin metadata */
    private final Lazy mInterpolator;

    /* JADX INFO: renamed from: paintActive$delegate, reason: from kotlin metadata */
    private final Lazy paintActive;

    /* JADX INFO: renamed from: patinInactive$delegate, reason: from kotlin metadata */
    private final Lazy patinInactive;

    public RecyclerViewHorizontalScrollIndicator(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.indicatorHeight = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.base.h
            public final Object invoke() {
                return Float.valueOf(RecyclerViewHorizontalScrollIndicator.indicatorHeight_delegate$lambda$0(this.a));
            }
        });
        this.paintActive = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.base.i
            public final Object invoke() {
                return RecyclerViewHorizontalScrollIndicator.paintActive_delegate$lambda$0(this.a);
            }
        });
        this.patinInactive = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.base.j
            public final Object invoke() {
                return RecyclerViewHorizontalScrollIndicator.patinInactive_delegate$lambda$0(this.a);
            }
        });
        this.mInterpolator = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.base.k
            public final Object invoke() {
                return RecyclerViewHorizontalScrollIndicator.mInterpolator_delegate$lambda$0();
            }
        });
    }

    private final void drawHighlights(Canvas c, float indicatorStartX, float indicatorPosY, int highlightPosition, float progress, int itemWidth, int itemCount) {
        if (progress == BitmapDescriptorFactory.HUE_RED) {
            float f = indicatorStartX + (highlightPosition * itemWidth);
            c.drawLine(f, indicatorPosY, f + itemWidth, indicatorPosY, getPaintActive());
            return;
        }
        float f2 = indicatorStartX + (itemWidth * highlightPosition);
        float f3 = itemWidth;
        float f4 = f3 * progress;
        float f5 = f2 + f3;
        c.drawLine(f2 + f4, indicatorPosY, f5, indicatorPosY, getPaintActive());
        if (highlightPosition < itemCount - 1) {
            c.drawLine(f5, indicatorPosY, f5 + f4, indicatorPosY, getPaintActive());
        }
    }

    private final float getIndicatorHeight() {
        return ((Number) this.indicatorHeight.getValue()).floatValue();
    }

    private final Interpolator getMInterpolator() {
        return (Interpolator) this.mInterpolator.getValue();
    }

    private final Paint getPaintActive() {
        return (Paint) this.paintActive.getValue();
    }

    private final Paint getPatinInactive() {
        return (Paint) this.patinInactive.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float indicatorHeight_delegate$lambda$0(RecyclerViewHorizontalScrollIndicator recyclerViewHorizontalScrollIndicator) {
        return ((int) recyclerViewHorizontalScrollIndicator.context.getResources().getDimension(R.dimen.margin_small)) / recyclerViewHorizontalScrollIndicator.context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccelerateDecelerateInterpolator mInterpolator_delegate$lambda$0() {
        return new AccelerateDecelerateInterpolator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint paintActive_delegate$lambda$0(RecyclerViewHorizontalScrollIndicator recyclerViewHorizontalScrollIndicator) {
        Paint paint = new Paint();
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(Color.parseColor("#FFFFFFFF"));
        paint.setStrokeWidth(recyclerViewHorizontalScrollIndicator.getIndicatorHeight());
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint patinInactive_delegate$lambda$0(RecyclerViewHorizontalScrollIndicator recyclerViewHorizontalScrollIndicator) {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#80FFFFFF"));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(recyclerViewHorizontalScrollIndicator.getIndicatorHeight());
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    public final Context getContext() {
        return this.context;
    }

    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.b0 state) {
        int iFindFirstVisibleItemPosition;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(c, parent, state);
        RecyclerView.h adapter = parent.getAdapter();
        Intrinsics.checkNotNull(adapter);
        int itemCount = adapter.getItemCount();
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.margin_normal);
        float f = dimensionPixelSize;
        float height = parent.getHeight() - f;
        int width = (parent.getWidth() - (dimensionPixelSize * 2)) / itemCount;
        c.drawLine(f, height, (width * itemCount) + f, height, getPatinInactive());
        LinearLayoutManager layoutManager = parent.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) == -1) {
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        drawHighlights(c, f, height, iFindFirstVisibleItemPosition, getMInterpolator().getInterpolation(((viewFindViewByPosition != null ? viewFindViewByPosition.getLeft() : 0) * (-1)) / (viewFindViewByPosition != null ? viewFindViewByPosition.getWidth() : 0)), width, itemCount);
    }
}
