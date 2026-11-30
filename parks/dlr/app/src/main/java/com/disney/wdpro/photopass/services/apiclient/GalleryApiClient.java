package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.model.GalleryModel;
import com.google.ar.core.ImageMetadata;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH'J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "fetchDashboardMedia", "Lcom/disney/wdpro/photopass/services/model/GalleryModel;", "pageSize", "", "encounterPageSize", "filterOptions", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "fetchGuestMedia", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface GalleryApiClient extends CacheContextModifier<GalleryApiClient> {
    @Cacheable(region = PhotoPassCacheRegions.PHOTO_PASS_DASHBOARD_CACHE)
    @NotNull
    GalleryModel fetchDashboardMedia(int pageSize, int encounterPageSize, @NotNull PhotoPassFilterOptions filterOptions) throws IOException;

    @Cacheable(region = PhotoPassCacheRegions.PHOTO_PASS_GALLERY_CACHE)
    @NotNull
    GalleryModel fetchGuestMedia(int pageSize, int encounterPageSize, @NotNull PhotoPassFilterOptions filterOptions) throws IOException;
}
