package com.disney.wdpro.photopasslib;

import android.content.Intent;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/PurchaseFlowEntitlement;", "", "navigateToPurchaseEntitlement", "Lcom/disney/wdpro/aligator/NavigationEntry;", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "requestCode", "", "multiDayAlreadyPurchase", "", "getEntitlementPurchaseResult", "Lcom/disney/wdpro/photopasslib/PurchaseEntitlementResult;", "intent", "Landroid/content/Intent;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PurchaseFlowEntitlement {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ NavigationEntry navigateToPurchaseEntitlement$default(PurchaseFlowEntitlement purchaseFlowEntitlement, MediaItemUI mediaItemUI, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToPurchaseEntitlement");
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return purchaseFlowEntitlement.navigateToPurchaseEntitlement(mediaItemUI, i, z);
    }

    @NotNull
    PurchaseEntitlementResult getEntitlementPurchaseResult(@NotNull Intent intent);

    @NotNull
    NavigationEntry<?> navigateToPurchaseEntitlement(@NotNull MediaItemUI mediaItemUI, int requestCode, boolean multiDayAlreadyPurchase);
}
