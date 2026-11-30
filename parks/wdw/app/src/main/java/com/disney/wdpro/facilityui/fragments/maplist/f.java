package com.disney.wdpro.facilityui.fragments.maplist;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BJ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R/\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/f;", "Lcom/disney/wdpro/support/widget/i;", "Landroid/content/Context;", "context", "", "paddingLeftOrTop", "paddingRightOrBottom", "", "showDividerAfterLastItem", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "position", "checkDividerPresentOrNot", "<init>", "(Landroid/content/Context;IIZLkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "", "drawHorizontalDivider", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "I", "Lkotlin/jvm/functions/Function1;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends i {

    @NotNull
    private final Function1<Integer, Boolean> checkDividerPresentOrNot;
    private final int paddingLeftOrTop;
    private final int paddingRightOrBottom;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull Context context, int i, int i2, boolean z, @NotNull Function1<? super Integer, Boolean> function1) {
        super(context, i, i2, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "checkDividerPresentOrNot");
        this.paddingLeftOrTop = i;
        this.paddingRightOrBottom = i2;
        this.checkDividerPresentOrNot = function1;
    }

    public void drawHorizontalDivider(@NotNull Canvas c, @NotNull RecyclerView parent) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.paddingRightOrBottom;
        int childCount = parent.getChildCount() - ((i) this).avoidLastDividerItem;
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if (((Boolean) this.checkDividerPresentOrNot.invoke(Integer.valueOf(parent.getChildAdapterPosition(childAt)))).booleanValue()) {
                int paddingLeft = parent.getPaddingLeft() + this.paddingLeftOrTop;
                RecyclerView.r layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + MathKt.roundToInt(childAt.getTranslationY());
                getDivider().setBounds(paddingLeft, bottom, width, getDivider().getIntrinsicHeight() + bottom);
                getDivider().draw(c);
            } else {
                getDivider().setBounds(0, 0, 0, 0);
                getDivider().draw(c);
            }
        }
    }
}
