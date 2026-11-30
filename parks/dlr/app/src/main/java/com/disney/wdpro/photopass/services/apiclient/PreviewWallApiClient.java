package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.photopass.services.model.PreviewWall;
import com.google.ar.core.ImageMetadata;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H'¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "fetchPreviewWall", "", "Lcom/disney/wdpro/photopass/services/model/PreviewWall;", "submitGuestPhotoSelectionsPreviewWall", "", "guestPhotoSelections", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface PreviewWallApiClient extends CacheContextModifier<PreviewWallApiClient> {
    @Cacheable(region = PhotoPassCacheRegions.PHOTO_PASS_PREVIEW_WALL_CACHE)
    @NotNull
    List<PreviewWall> fetchPreviewWall() throws IOException;

    @CacheEvict(regions = {PhotoPassCacheRegions.PHOTO_PASS_PREVIEW_WALL_CACHE, PhotoPassCacheRegions.PHOTO_PASS_DASHBOARD_CACHE, PhotoPassCacheRegions.PHOTO_PASS_GALLERY_CACHE})
    boolean submitGuestPhotoSelectionsPreviewWall(@NotNull PreviewWall guestPhotoSelections) throws IOException;
}
