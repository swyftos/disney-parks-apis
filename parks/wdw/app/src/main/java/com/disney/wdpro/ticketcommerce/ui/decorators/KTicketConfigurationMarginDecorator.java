package com.disney.wdpro.ticketcommerce.ui.decorators;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.adapters.KCalendarDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.KPricePerCountDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.adapters.NumberOfDaysDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ContinueButtonDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.DisplayAlertTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderImageDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.HeaderTitleAndDescriptionDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ImportantDetailsTitleDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.ItemPickerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.KCalendarDrawerDelegateAdapter;
import com.disney.wdpro.ticketcommerce.ui.delegates.NoMarginDividingLineDelegateAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/decorators/KTicketConfigurationMarginDecorator;", "Lcom/disney/wdpro/commercecheckout/ui/decorators/MarginDecorator;", "Landroid/content/Context;", "context", "", "marginTop", "lateralMargin", "lastItemMarginBottom", "firstItemMarginTop", "marginBottom", "calendarMarginTop", "itemPickerMargin", "<init>", "(Landroid/content/Context;IIIIIII)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTicketConfigurationMarginDecorator extends MarginDecorator {
    private final int calendarMarginTop;
    private final int itemPickerMargin;

    public KTicketConfigurationMarginDecorator(@Nullable Context context, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        Resources resources;
        Resources resources2;
        super(context, i, i2, i3, i4, i5);
        Integer numValueOf = null;
        Integer numValueOf2 = (context == null || (resources2 = context.getResources()) == null) ? null : Integer.valueOf(resources2.getDimensionPixelOffset(i6));
        Intrinsics.checkNotNull(numValueOf2);
        this.calendarMarginTop = numValueOf2.intValue();
        if (context != null && (resources = context.getResources()) != null) {
            numValueOf = Integer.valueOf(resources.getDimensionPixelOffset(i7));
        }
        Intrinsics.checkNotNull(numValueOf);
        this.itemPickerMargin = numValueOf.intValue();
    }

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        if ((parent.getChildViewHolder(view) instanceof NumberOfDaysDelegateAdapter.NumberOfDaysSelectionViewHolder) || (parent.getChildViewHolder(view) instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) || (parent.getChildViewHolder(view) instanceof ContinueButtonDelegateAdapter.ContinueButtonViewHolder) || (parent.getChildViewHolder(view) instanceof ImportantDetailsTitleDelegateAdapter.ImportantDetailsTitleViewHolder) || (parent.getChildViewHolder(view) instanceof NoMarginDividingLineDelegateAdapter.NoMarginDividingLineViewHolder) || (parent.getChildViewHolder(view) instanceof DisplayAlertTitleDelegateAdapter.DisplayAlertViewHolder)) {
            outRect.left = 0;
            outRect.right = 0;
        }
        if (parent.getChildViewHolder(view) instanceof KCalendarDelegateAdapter.KCalendarViewHolder) {
            outRect.top = this.calendarMarginTop;
            outRect.left = 0;
            outRect.right = 0;
        }
        if (parent.getChildViewHolder(view) instanceof HeaderImageDelegateAdapter.ImageViewHolder) {
            outRect.top = -10;
            outRect.left = 0;
            outRect.right = 0;
        }
        if (parent.getChildViewHolder(view) instanceof KCalendarDrawerDelegateAdapter.KCalendarDrawerViewHolder) {
            outRect.top = -10;
            outRect.left = 0;
            outRect.right = 0;
        }
        if (parent.getChildViewHolder(view) instanceof ItemPickerDelegateAdapter.ItemPickerViewHolder) {
            outRect.top = 0;
            outRect.left = this.itemPickerMargin;
            outRect.right = 0;
        }
        if (parent.getChildViewHolder(view) instanceof KPricePerCountDelegateAdapter.KPricePerCountViewHolder) {
            outRect.top = 0;
            outRect.bottom = 0;
        }
        if (parent.getChildViewHolder(view) instanceof HeaderTitleAndDescriptionDelegateAdapter.HeaderTitleAndDescriptionViewHolder) {
            outRect.bottom = this.itemPickerMargin;
        }
    }
}
