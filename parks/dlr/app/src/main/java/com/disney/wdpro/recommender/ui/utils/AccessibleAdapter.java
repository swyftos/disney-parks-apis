package com.disney.wdpro.recommender.ui.utils;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "", "<init>", "()V", "", "contentDescription", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", ScanAndGoApiPathConstants.PATH_ITEM, "", "handleAccessibilityUpdate", "(Ljava/lang/String;Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;)V", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class AccessibleAdapter {
    public static final int $stable = 0;
    public static final long CONTENT_DESCRIPTION_DELAY = 1000;
    public static final long FOCUS_DELAY = 1000;
    public static final long NO_DELAY = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAccessibilityUpdate$lambda$0(AccessibleRecyclerViewItem accessibleRecyclerViewItem, final RecyclerView.g0 g0Var, final String str) {
        if (accessibleRecyclerViewItem.getAccessibilityCustomAnnouncement().length() > 0) {
            g0Var.itemView.setContentDescription(accessibleRecyclerViewItem.getAccessibilityCustomAnnouncement());
            g0Var.itemView.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.ui.utils.b
                @Override // java.lang.Runnable
                public final void run() {
                    AccessibleAdapter.handleAccessibilityUpdate$lambda$0$0(g0Var, str);
                }
            }, 1000L);
        } else {
            g0Var.itemView.setContentDescription(str);
        }
        if (accessibleRecyclerViewItem.getGiveAccessibilityFocus()) {
            g0Var.itemView.sendAccessibilityEvent(8);
        }
        accessibleRecyclerViewItem.clearAccessibilityFocusRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAccessibilityUpdate$lambda$0$0(RecyclerView.g0 g0Var, String str) {
        g0Var.itemView.setContentDescription(str);
    }

    public void handleAccessibilityUpdate(@NotNull final String contentDescription, @NotNull final RecyclerView.g0 holder, @NotNull final AccessibleRecyclerViewItem item) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.itemView.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.ui.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                AccessibleAdapter.handleAccessibilityUpdate$lambda$0(item, holder, contentDescription);
            }
        }, item.getGiveAccessibilityFocus() ? 1000L : 0L);
    }
}
