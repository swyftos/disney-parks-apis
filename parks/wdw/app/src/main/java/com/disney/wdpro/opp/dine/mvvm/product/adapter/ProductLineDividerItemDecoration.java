package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductLineDividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "Landroid/content/Context;", "context", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "horizontalPadding", "<init>", "(Landroid/content/Context;I)V", "Landroid/graphics/Canvas;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "parent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "drawHorizontalDivider", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "skipViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;)Z", "isInlineDisclaimerViewHolder", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Landroid/graphics/drawable/Drawable;", "dividerDrawable", "Landroid/graphics/drawable/Drawable;", "I", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductLineDividerItemDecoration extends RecyclerView.p {
    public static final int $stable = 8;

    @NotNull
    private final Drawable dividerDrawable;
    private final int horizontalPadding;

    public ProductLineDividerItemDecoration(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = context.getResources().getDrawable(R.drawable.line_divider);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        this.dividerDrawable = drawable;
        this.horizontalPadding = OppDineViewUtils.dpToPx(context.getResources(), i);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0043  */
    private final void drawHorizontalDivider(Canvas c, RecyclerView parent) {
        boolean z;
        int paddingLeft = parent.getPaddingLeft() + this.horizontalPadding;
        int width = (parent.getWidth() - parent.getPaddingRight()) - this.horizontalPadding;
        int childCount = parent.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = parent.getChildAt(i);
            RecyclerView.g0 childViewHolder = parent.getChildViewHolder(childAt);
            Intrinsics.checkNotNullExpressionValue(childViewHolder, "getChildViewHolder(...)");
            boolean zSkipViewHolder = skipViewHolder(childViewHolder);
            i++;
            if (i < childCount) {
                RecyclerView.g0 childViewHolder2 = parent.getChildViewHolder(parent.getChildAt(i));
                Intrinsics.checkNotNullExpressionValue(childViewHolder2, "getChildViewHolder(...)");
                if (skipViewHolder(childViewHolder2)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!zSkipViewHolder && !z) {
                RecyclerView.g0 childViewHolder3 = parent.getChildViewHolder(childAt);
                Intrinsics.checkNotNullExpressionValue(childViewHolder3, "getChildViewHolder(...)");
                if (isInlineDisclaimerViewHolder(childViewHolder3)) {
                    paddingLeft = parent.getPaddingLeft();
                    width = parent.getWidth() - parent.getPaddingRight();
                }
                RecyclerView.r layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + Math.round(r0.K(childAt));
                this.dividerDrawable.setBounds(paddingLeft, bottom, width, this.dividerDrawable.getIntrinsicHeight() + bottom);
                this.dividerDrawable.draw(c);
            }
        }
    }

    private final boolean isInlineDisclaimerViewHolder(RecyclerView.g0 holder) {
        return holder instanceof ProductInlineDisclaimerDA.ProductInlineDisclaimerViewHolder;
    }

    private final boolean skipViewHolder(RecyclerView.g0 holder) {
        return (holder instanceof ProductCustomizationsHeaderDA.ViewHolder) || (holder instanceof OptionalModifiersDA.ViewHolder);
    }

    public void onDrawOver(@NotNull Canvas c, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        drawHorizontalDivider(c, parent);
    }
}
