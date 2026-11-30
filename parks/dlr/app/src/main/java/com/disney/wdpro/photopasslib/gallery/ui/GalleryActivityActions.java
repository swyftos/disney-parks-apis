package com.disney.wdpro.photopasslib.gallery.ui;

import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.ElementTransitionData;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\fJ\u001d\u0010\u0012\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH&¢\u0006\u0004\b\u0017\u0010\fJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\bH&¢\u0006\u0004\b\u001d\u0010\fJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\"¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;", "", "Lcom/disney/wdpro/commons/f;", "detailFragment", "", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/ElementTransitionData;", "elementTransitionData", "", "navigateToDetailView", "(Lcom/disney/wdpro/commons/f;Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/ElementTransitionData;)V", "showFilterAndSortModal", "()V", "navigateToLinkPhotos", "navigateToPurchaseFlowFromEmptyGallery", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractions", "navigateToVPWConfirmationDialog", "(Ljava/util/List;)V", "galleryFragment", "navigateToAttractionPreviewWall", "(Lcom/disney/wdpro/commons/f;)V", "navigateToMissingPhotosSupport", "deeplink", "navigateToDeepLinkFromActivity", "(Ljava/lang/String;)V", "url", "navigateUrlFromActivity", "navigateBack", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "trackState", "sendAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/lang/String;)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GalleryActivityActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateToDetailView$default(GalleryActivityActions galleryActivityActions, com.disney.wdpro.commons.f fVar, String str, ElementTransitionData elementTransitionData, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToDetailView");
        }
        if ((i & 4) != 0) {
            elementTransitionData = null;
        }
        galleryActivityActions.navigateToDetailView(fVar, str, elementTransitionData);
    }

    void navigateBack();

    void navigateToAttractionPreviewWall(@NotNull com.disney.wdpro.commons.f galleryFragment);

    void navigateToDeepLinkFromActivity(@NotNull String deeplink);

    void navigateToDetailView(@NotNull com.disney.wdpro.commons.f detailFragment, @NotNull String mediaItemUI, @Nullable ElementTransitionData elementTransitionData);

    void navigateToLinkPhotos();

    void navigateToMissingPhotosSupport();

    void navigateToPurchaseFlowFromEmptyGallery();

    void navigateToVPWConfirmationDialog(@NotNull List<AttractionPreviewWall> attractions);

    void navigateUrlFromActivity(@NotNull String url);

    void sendAnalytics(@NotNull CBAnalytics analytics, @NotNull String trackState);

    void showFilterAndSortModal();
}
