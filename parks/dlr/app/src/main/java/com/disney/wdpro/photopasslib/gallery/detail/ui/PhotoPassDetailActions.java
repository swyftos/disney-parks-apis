package com.disney.wdpro.photopasslib.gallery.detail.ui;

import com.disney.wdpro.photopasslib.ActivationParams;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailActions;", "", "navigateToActivation", "", "params", "Lcom/disney/wdpro/photopasslib/ActivationParams;", "navigateToEzPrint", "navigateToPurchaseFlow", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "multiDayAlreadyPurchase", "", "openMediaMetaDataModal", "dismissMediaMetaDataModal", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassDetailActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateToPurchaseFlow$default(PhotoPassDetailActions photoPassDetailActions, MediaItemUI mediaItemUI, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToPurchaseFlow");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        photoPassDetailActions.navigateToPurchaseFlow(mediaItemUI, z);
    }

    void dismissMediaMetaDataModal();

    void navigateToActivation(@NotNull ActivationParams params);

    void navigateToEzPrint();

    void navigateToPurchaseFlow(@NotNull MediaItemUI mediaItemUI, boolean multiDayAlreadyPurchase);

    void openMediaMetaDataModal();
}
