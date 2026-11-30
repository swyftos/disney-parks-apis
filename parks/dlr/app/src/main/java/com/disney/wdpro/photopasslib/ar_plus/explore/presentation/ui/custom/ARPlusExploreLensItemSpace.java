package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.custom;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.model.ARPlusExploreLensViewHolderViewType;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/custom/ARPlusExploreLensItemSpace;", "Landroidx/recyclerview/widget/RecyclerView$p;", "<init>", "()V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusExploreLensItemSpace extends RecyclerView.p {
    private static final int AR_PLUS_EXPLORE_LENS_BORDER_ITEM_SPACE = 20;
    private static final int AR_PLUS_EXPLORE_LENS_BOTTOM_ITEM_SPACE = 20;
    private static final int AR_PLUS_EXPLORE_LENS_CENTER_ITEM_SPACE = 10;
    public static final int $stable = 8;

    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.h adapter = parent.getAdapter();
        Integer numValueOf = adapter != null ? Integer.valueOf(adapter.getItemViewType(childAdapterPosition)) : null;
        int iOrdinal = ARPlusExploreLensViewHolderViewType.EXPLORE_LENSES_VIEW_TYPE.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            if (childAdapterPosition % 2 == 0) {
                outRect.left = PhotoPassExtensionsUtils.toPx(20);
                outRect.right = PhotoPassExtensionsUtils.toPx(10);
            } else {
                outRect.left = PhotoPassExtensionsUtils.toPx(10);
                outRect.right = PhotoPassExtensionsUtils.toPx(20);
            }
            outRect.bottom = PhotoPassExtensionsUtils.toPx(20);
        }
    }
}
