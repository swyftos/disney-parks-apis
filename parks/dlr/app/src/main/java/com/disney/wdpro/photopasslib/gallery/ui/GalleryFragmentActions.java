package com.disney.wdpro.photopasslib.gallery.ui;

import com.disney.wdpro.photopasslib.ui.pushNotification.PushPhotoPassContent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0014\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\u0014\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\tH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragmentActions;", "", "scrollToPosition", "", "processLinkedPhotos", "processPurchasedPhotos", "processVirtualPreviewWall", "processLinkedTicketsPasses", "ticketsPassesSuccessMessage", "", "showPushContent", "pushPhotoPassContent", "Lcom/disney/wdpro/photopasslib/ui/pushNotification/PushPhotoPassContent;", "processPaywallActions", "processExpirationExtension", "extensionSuccessMessage", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GalleryFragmentActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void processExpirationExtension$default(GalleryFragmentActions galleryFragmentActions, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processExpirationExtension");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        galleryFragmentActions.processExpirationExtension(str);
    }

    static /* synthetic */ void processLinkedTicketsPasses$default(GalleryFragmentActions galleryFragmentActions, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processLinkedTicketsPasses");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        galleryFragmentActions.processLinkedTicketsPasses(str);
    }

    void processExpirationExtension(@Nullable String extensionSuccessMessage);

    void processLinkedPhotos();

    void processLinkedTicketsPasses(@Nullable String ticketsPassesSuccessMessage);

    void processPaywallActions();

    void processPurchasedPhotos();

    void processVirtualPreviewWall();

    void scrollToPosition();

    void showPushContent(@NotNull PushPhotoPassContent pushPhotoPassContent);
}
