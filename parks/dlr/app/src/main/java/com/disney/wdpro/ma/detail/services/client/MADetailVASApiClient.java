package com.disney.wdpro.ma.detail.services.client;

import com.disney.wdpro.ma.detail.services.client.resources.entitlement.EntitlementResource;
import com.disney.wdpro.ma.detail.services.client.resources.guest.GuestResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/client/MADetailVASApiClient;", "", "entitlementResource", "Lcom/disney/wdpro/ma/detail/services/client/resources/entitlement/EntitlementResource;", "guestResource", "Lcom/disney/wdpro/ma/detail/services/client/resources/guest/GuestResource;", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface MADetailVASApiClient {
    @NotNull
    /* JADX INFO: renamed from: entitlementResource */
    EntitlementResource getEntitlementResource();

    @NotNull
    /* JADX INFO: renamed from: guestResource */
    GuestResource getGuestResource();
}
