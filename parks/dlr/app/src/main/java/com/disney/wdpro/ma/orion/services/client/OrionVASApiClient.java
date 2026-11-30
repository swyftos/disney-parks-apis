package com.disney.wdpro.ma.orion.services.client;

import com.disney.wdpro.ma.orion.services.client.availability.AvailabilityResource;
import com.disney.wdpro.ma.orion.services.client.eligibility.EligibilityResource;
import com.disney.wdpro.ma.orion.services.client.guest.GuestResource;
import com.disney.wdpro.ma.orion.services.client.offer.OfferResource;
import com.disney.wdpro.ma.orion.services.client.plan.PlanResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/OrionVASApiClient;", "", "availabilityResource", "Lcom/disney/wdpro/ma/orion/services/client/availability/AvailabilityResource;", "eligibilityResource", "Lcom/disney/wdpro/ma/orion/services/client/eligibility/EligibilityResource;", "guestResource", "Lcom/disney/wdpro/ma/orion/services/client/guest/GuestResource;", "offerResource", "Lcom/disney/wdpro/ma/orion/services/client/offer/OfferResource;", "planResource", "Lcom/disney/wdpro/ma/orion/services/client/plan/PlanResource;", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionVASApiClient {
    @NotNull
    /* JADX INFO: renamed from: availabilityResource */
    AvailabilityResource getAvailabilityResource();

    @NotNull
    /* JADX INFO: renamed from: eligibilityResource */
    EligibilityResource getEligibilityResource();

    @NotNull
    /* JADX INFO: renamed from: guestResource */
    GuestResource getGuestResource();

    @NotNull
    /* JADX INFO: renamed from: offerResource */
    OfferResource getOfferResource();

    @NotNull
    /* JADX INFO: renamed from: planResource */
    PlanResource getPlanResource();
}
