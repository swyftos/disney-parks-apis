package com.disney.wdpro.photopasslib.ui.dashboard;

import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassDashboardCard;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassVPWBadge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "", "fetchPhotoPassVPWBadge", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassVPWBadge;", "fetchPhotoPassDashboardCard", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassDashboardCard;", "fetchCroppedPhotoPassDashboardImage", "", "cardUrlImage", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassDashboardManager {
    @NotNull
    String fetchCroppedPhotoPassDashboardImage(@NotNull String cardUrlImage);

    @NotNull
    PhotoPassDashboardCard fetchPhotoPassDashboardCard() throws Exception;

    @NotNull
    PhotoPassVPWBadge fetchPhotoPassVPWBadge() throws Exception;
}
