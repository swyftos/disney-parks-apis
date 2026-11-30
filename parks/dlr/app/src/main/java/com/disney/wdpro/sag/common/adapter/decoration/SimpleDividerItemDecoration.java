package com.disney.wdpro.sag.common.adapter.decoration;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/common/adapter/decoration/SimpleDividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "", "dividerColor", "", "dividerHeight", "dividerMarginStart", "dividerMarginEnd", "excludeDividerViewType", "<init>", "(IFFFLjava/lang/Integer;)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "F", "Ljava/lang/Integer;", "Landroid/graphics/Paint;", "dividerPaint", "Landroid/graphics/Paint;", "Landroid/graphics/Rect;", "childBounds", "Landroid/graphics/Rect;", "dividerRect", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SimpleDividerItemDecoration extends RecyclerView.p {
    public static final int $stable = 8;

    @NotNull
    private final Rect childBounds;
    private final int dividerColor;
    private final float dividerHeight;
    private final float dividerMarginEnd;
    private final float dividerMarginStart;

    @NotNull
    private final Paint dividerPaint;

    @NotNull
    private final Rect dividerRect;

    @Nullable
    private final Integer excludeDividerViewType;

    public SimpleDividerItemDecoration(int i, float f, float f2, float f3, @Nullable Integer num) {
        this.dividerColor = i;
        this.dividerHeight = f;
        this.dividerMarginStart = f2;
        this.dividerMarginEnd = f3;
        this.excludeDividerViewType = num;
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.dividerPaint = paint;
        this.childBounds = new Rect();
        this.dividerRect = new Rect();
    }

    public void onDraw(@NotNull Canvas canvas, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        canvas.save();
        RecyclerView.h adapter = parent.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount() - 1;
            for (View view : x0.a(parent)) {
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.h adapter2 = parent.getAdapter();
                Integer numValueOf = adapter2 != null ? Integer.valueOf(adapter2.getItemViewType(childAdapterPosition)) : null;
                if (childAdapterPosition != itemCount && !Intrinsics.areEqual(numValueOf, this.excludeDividerViewType)) {
                    parent.getDecoratedBoundsWithMargins(view, this.childBounds);
                    this.dividerRect.set(MathKt.roundToInt(parent.getLeft() + this.dividerMarginStart), this.childBounds.bottom, MathKt.roundToInt(parent.getRight() - this.dividerMarginEnd), MathKt.roundToInt(this.childBounds.bottom + this.dividerHeight));
                    canvas.drawRect(this.dividerRect, this.dividerPaint);
                }
            }
        }
        canvas.restore();
    }

    public /* synthetic */ SimpleDividerItemDecoration(int i, float f, float f2, float f3, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, f, f2, f3, (i2 & 16) != 0 ? null : num);
    }
}
