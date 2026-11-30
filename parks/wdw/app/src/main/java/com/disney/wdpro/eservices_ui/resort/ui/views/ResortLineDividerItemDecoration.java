package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortOlciAdapter;
import com.disney.wdpro.support.widget.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortLineDividerItemDecoration;", "Lcom/disney/wdpro/support/widget/i;", "Landroid/content/Context;", "context", "", "paddingLeftOrTop", "paddingRightOrBottom", "<init>", "(Landroid/content/Context;II)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "", "drawHorizontalDivider", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortLineDividerItemDecoration extends i {

    @NotNull
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResortLineDividerItemDecoration(@NotNull Context context, int i, int i2) {
        super(context, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public void drawHorizontalDivider(@NotNull Canvas c, @NotNull RecyclerView parent) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int paddingLeft = parent.getPaddingLeft() + getExtraPaddingLeftOrTop();
        int width = (parent.getWidth() - parent.getPaddingRight()) - getExtraPaddingRightOrBottom();
        int childCount = parent.getChildCount() - 1;
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if (!(parent.getChildViewHolder(childAt) instanceof DirectToRoomAdapter.DirectToRoomAdapterViewHolder) && !(parent.getChildViewHolder(childAt) instanceof CheckoutDelegateAdapter.CheckoutViewHolder) && !(parent.getChildViewHolder(childAt) instanceof ResortOlciAdapter.FacilityOlciViewHolder)) {
                RecyclerView.r layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + MathKt.roundToInt(childAt.getTranslationY());
                getDivider().setBounds(paddingLeft, bottom, width, getDivider().getIntrinsicHeight() + bottom);
                getDivider().draw(c);
            }
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public /* synthetic */ ResortLineDividerItemDecoration(Context context, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
