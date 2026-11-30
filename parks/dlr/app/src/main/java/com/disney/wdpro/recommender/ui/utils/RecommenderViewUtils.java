package com.disney.wdpro.recommender.ui.utils;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.squareup.picasso.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/utils/RecommenderViewUtils;", "", "<init>", "()V", "ALPHA_70_PERCENTAGE", "", "DP_TO_PX_ROUND_UP_VALUE", "MAX_CART_ICON_COUNTER", "", "getAsCartCount", "cartCount", "isLastItemDisplaying", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dpToPx", "resource", "Landroid/content/res/Resources;", "dp", "loadImage", "", "imageView", "Landroid/widget/ImageView;", "imageUrl", "", "separatorViewAfterImage", "Landroid/view/View;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderViewUtils {
    public static final int $stable = 0;
    public static final float ALPHA_70_PERCENTAGE = 0.7f;
    private static final float DP_TO_PX_ROUND_UP_VALUE = 0.5f;

    @NotNull
    public static final RecommenderViewUtils INSTANCE = new RecommenderViewUtils();
    private static final int MAX_CART_ICON_COUNTER = 99;

    private RecommenderViewUtils() {
    }

    public final int dpToPx(@NotNull Resources resource, int dp) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return (int) ((dp * resource.getDisplayMetrics().density) + DP_TO_PX_ROUND_UP_VALUE);
    }

    public final int getAsCartCount(int cartCount) {
        return cartCount > MAX_CART_ICON_COUNTER ? MAX_CART_ICON_COUNTER : cartCount;
    }

    public final boolean isLastItemDisplaying(@NotNull RecyclerView recyclerView) {
        int itemCount;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter == null || (itemCount = adapter.getItemCount()) == 0) {
            return false;
        }
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastCompletelyVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
        return iFindLastCompletelyVisibleItemPosition != -1 && iFindLastCompletelyVisibleItemPosition == itemCount - 1;
    }

    public final void loadImage(@NotNull final ImageView imageView, @Nullable String imageUrl, @Nullable final View separatorViewAfterImage) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (imageUrl == null) {
            return;
        }
        if (separatorViewAfterImage != null) {
            separatorViewAfterImage.setVisibility(0);
        }
        v.h().l(imageUrl).s(Resources.getSystem().getDisplayMetrics().widthPixels, 0).q(R.drawable.recommender_menu_product_img_placeholder).d(R.drawable.recommender_menu_product_img_placeholder).n().k(imageView, new com.squareup.picasso.e() { // from class: com.disney.wdpro.recommender.ui.utils.RecommenderViewUtils.loadImage.1
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                View view = separatorViewAfterImage;
                if (view != null) {
                    view.setVisibility(0);
                }
            }

            public void onSuccess() {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                View view = separatorViewAfterImage;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        });
        imageView.setVisibility(0);
    }
}
