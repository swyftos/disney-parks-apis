package com.disney.wdpro.ma.das.services.client;

import com.disney.wdpro.ma.das.services.client.availability.AvailabilityResource;
import com.disney.wdpro.ma.das.services.client.availabilityv2.AvailabilityV2Resource;
import com.disney.wdpro.ma.das.services.client.availabilityv3.AvailabilityV3Resource;
import com.disney.wdpro.ma.das.services.client.eligibility.EligibilityResource;
import com.disney.wdpro.ma.das.services.client.entitlement.EntitlementResource;
import com.disney.wdpro.ma.das.services.client.entitlement_detail.DasEntitlementDetailResource;
import com.disney.wdpro.ma.das.services.client.entitlement_list.DasEntitlementListResource;
import com.disney.wdpro.ma.das.services.client.entitlementv2.EntitlementV2Resource;
import com.disney.wdpro.ma.das.services.client.party.PartyResource;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "", "availabilityResource", "Lcom/disney/wdpro/ma/das/services/client/availability/AvailabilityResource;", "availabilityV2Resource", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/AvailabilityV2Resource;", "availabilityV3Resource", "Lcom/disney/wdpro/ma/das/services/client/availabilityv3/AvailabilityV3Resource;", "eligibilityResource", "Lcom/disney/wdpro/ma/das/services/client/eligibility/EligibilityResource;", "entitlementResource", "Lcom/disney/wdpro/ma/das/services/client/entitlement/EntitlementResource;", "entitlementV2Resource", "Lcom/disney/wdpro/ma/das/services/client/entitlementv2/EntitlementV2Resource;", "entitlementDetailResource", "Lcom/disney/wdpro/ma/das/services/client/entitlement_detail/DasEntitlementDetailResource;", "entitlementListResource", "Lcom/disney/wdpro/ma/das/services/client/entitlement_list/DasEntitlementListResource;", "partyResource", "Lcom/disney/wdpro/ma/das/services/client/party/PartyResource;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface DasVasApiClient {
    @NotNull
    /* JADX INFO: renamed from: availabilityResource */
    AvailabilityResource getAvailabilityResource();

    @NotNull
    /* JADX INFO: renamed from: availabilityV2Resource */
    AvailabilityV2Resource getAvailabilityV2Resource();

    @NotNull
    /* JADX INFO: renamed from: availabilityV3Resource */
    AvailabilityV3Resource getAvailabilityV3Resource();

    @NotNull
    /* JADX INFO: renamed from: eligibilityResource */
    EligibilityResource getEligibilityResource();

    @NotNull
    /* JADX INFO: renamed from: entitlementDetailResource */
    DasEntitlementDetailResource getEntitlementDetailResource();

    @NotNull
    /* JADX INFO: renamed from: entitlementListResource */
    DasEntitlementListResource getEntitlementListResource();

    @NotNull
    /* JADX INFO: renamed from: entitlementResource */
    EntitlementResource getEntitlementResource();

    @NotNull
    /* JADX INFO: renamed from: entitlementV2Resource */
    EntitlementV2Resource getEntitlementV2Resource();

    @NotNull
    /* JADX INFO: renamed from: partyResource */
    PartyResource getPartyResource();
}
