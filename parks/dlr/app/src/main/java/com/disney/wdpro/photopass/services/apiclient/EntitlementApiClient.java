package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.photopass.services.model.Activation;
import com.disney.wdpro.photopass.services.model.Entitlement;
import com.google.ar.core.ImageMetadata;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH'J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH'¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "fetchEntitlements", "", "Lcom/disney/wdpro/photopass/services/model/Entitlement;", "activateEntitlement", "Lcom/disney/wdpro/photopass/services/model/Activation;", "entitlementId", "", "startDate", "Ljava/util/Date;", "mediaId", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface EntitlementApiClient extends CacheContextModifier<EntitlementApiClient> {
    @CacheEvict(regions = {PhotoPassCacheRegions.PHOTO_PASS_ENTITLEMENTS_CACHE, PhotoPassCacheRegions.PHOTO_PASS_DASHBOARD_CACHE, PhotoPassCacheRegions.PHOTO_PASS_GALLERY_CACHE})
    @NotNull
    Activation activateEntitlement(@NotNull String mediaId) throws IOException;

    @CacheEvict(regions = {PhotoPassCacheRegions.PHOTO_PASS_ENTITLEMENTS_CACHE, PhotoPassCacheRegions.PHOTO_PASS_DASHBOARD_CACHE, PhotoPassCacheRegions.PHOTO_PASS_GALLERY_CACHE})
    @NotNull
    Activation activateEntitlement(@NotNull String entitlementId, @Nullable Date startDate) throws IOException;

    @Cacheable(region = PhotoPassCacheRegions.PHOTO_PASS_ENTITLEMENTS_CACHE)
    @NotNull
    List<Entitlement> fetchEntitlements() throws IOException;
}
