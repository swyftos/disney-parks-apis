package com.disney.wdpro.ma.das.services.client;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.das.services.client.availability.AvailabilityResourceImpl;
import com.disney.wdpro.ma.das.services.client.availabilityv2.AvailabilityV2ResourceImpl;
import com.disney.wdpro.ma.das.services.client.availabilityv3.AvailabilityV3ResourceImpl;
import com.disney.wdpro.ma.das.services.client.eligibility.EligibilityResourceImpl;
import com.disney.wdpro.ma.das.services.client.entitlement.EntitlementResourceImpl;
import com.disney.wdpro.ma.das.services.client.entitlement_detail.DasEntitlementDetailResourceImpl;
import com.disney.wdpro.ma.das.services.client.entitlement_list.DasEntitlementListResourceImpl;
import com.disney.wdpro.ma.das.services.client.entitlementv2.EntitlementV2ResourceImpl;
import com.disney.wdpro.ma.das.services.client.party.PartyResourceImpl;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00100R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00101R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00102R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00103R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00104R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00105R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00106R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00107¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/DasVasApiClientImpl;", "Lcom/disney/wdpro/ma/das/services/client/DasVasApiClient;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "environment", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "interceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "maHeaderProvider", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/das/services/client/availability/AvailabilityResourceImpl;", "availabilityResource", "()Lcom/disney/wdpro/ma/das/services/client/availability/AvailabilityResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/AvailabilityV2ResourceImpl;", "availabilityV2Resource", "()Lcom/disney/wdpro/ma/das/services/client/availabilityv2/AvailabilityV2ResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv3/AvailabilityV3ResourceImpl;", "availabilityV3Resource", "()Lcom/disney/wdpro/ma/das/services/client/availabilityv3/AvailabilityV3ResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/eligibility/EligibilityResourceImpl;", "eligibilityResource", "()Lcom/disney/wdpro/ma/das/services/client/eligibility/EligibilityResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlement/EntitlementResourceImpl;", "entitlementResource", "()Lcom/disney/wdpro/ma/das/services/client/entitlement/EntitlementResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlementv2/EntitlementV2ResourceImpl;", "entitlementV2Resource", "()Lcom/disney/wdpro/ma/das/services/client/entitlementv2/EntitlementV2ResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlement_detail/DasEntitlementDetailResourceImpl;", "entitlementDetailResource", "()Lcom/disney/wdpro/ma/das/services/client/entitlement_detail/DasEntitlementDetailResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlement_list/DasEntitlementListResourceImpl;", "entitlementListResource", "()Lcom/disney/wdpro/ma/das/services/client/entitlement_list/DasEntitlementListResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/party/PartyResourceImpl;", "partyResource", "()Lcom/disney/wdpro/ma/das/services/client/party/PartyResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/availability/AvailabilityResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/AvailabilityV2ResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv3/AvailabilityV3ResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/eligibility/EligibilityResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlement/EntitlementResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlementv2/EntitlementV2ResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlement_detail/DasEntitlementDetailResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlement_list/DasEntitlementListResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/party/PartyResourceImpl;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasVasApiClientImpl implements DasVasApiClient {

    @NotNull
    private final AvailabilityResourceImpl availabilityResource;

    @NotNull
    private final AvailabilityV2ResourceImpl availabilityV2Resource;

    @NotNull
    private final AvailabilityV3ResourceImpl availabilityV3Resource;

    @NotNull
    private final EligibilityResourceImpl eligibilityResource;

    @NotNull
    private final DasEntitlementDetailResourceImpl entitlementDetailResource;

    @NotNull
    private final DasEntitlementListResourceImpl entitlementListResource;

    @NotNull
    private final EntitlementResourceImpl entitlementResource;

    @NotNull
    private final EntitlementV2ResourceImpl entitlementV2Resource;

    @NotNull
    private final PartyResourceImpl partyResource;

    @Inject
    public DasVasApiClientImpl(@NotNull l lVar, @NotNull MAServicesEnvironment mAServicesEnvironment, @NotNull h hVar, @NotNull j jVar, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider authInterceptorProvider, @NotNull MAHeaderProvider mAHeaderProvider, @NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(mAServicesEnvironment, "environment");
        Intrinsics.checkNotNullParameter(hVar, "decoder");
        Intrinsics.checkNotNullParameter(jVar, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(authInterceptorProvider, "interceptorProvider");
        Intrinsics.checkNotNullParameter(mAHeaderProvider, "maHeaderProvider");
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.availabilityResource = new AvailabilityResourceImpl(controllerConfiguration);
        this.availabilityV2Resource = new AvailabilityV2ResourceImpl(controllerConfiguration);
        this.availabilityV3Resource = new AvailabilityV3ResourceImpl(controllerConfiguration);
        this.eligibilityResource = new EligibilityResourceImpl(controllerConfiguration);
        this.entitlementResource = new EntitlementResourceImpl(controllerConfiguration);
        this.entitlementV2Resource = new EntitlementV2ResourceImpl(controllerConfiguration);
        this.entitlementDetailResource = new DasEntitlementDetailResourceImpl(controllerConfiguration);
        this.entitlementListResource = new DasEntitlementListResourceImpl(controllerConfiguration);
        this.partyResource = new PartyResourceImpl(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: availabilityResource, reason: from getter */
    public AvailabilityResourceImpl getAvailabilityResource() {
        return this.availabilityResource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: availabilityV2Resource, reason: from getter */
    public AvailabilityV2ResourceImpl getAvailabilityV2Resource() {
        return this.availabilityV2Resource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: availabilityV3Resource, reason: from getter */
    public AvailabilityV3ResourceImpl getAvailabilityV3Resource() {
        return this.availabilityV3Resource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: eligibilityResource, reason: from getter */
    public EligibilityResourceImpl getEligibilityResource() {
        return this.eligibilityResource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: entitlementDetailResource, reason: from getter */
    public DasEntitlementDetailResourceImpl getEntitlementDetailResource() {
        return this.entitlementDetailResource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: entitlementListResource, reason: from getter */
    public DasEntitlementListResourceImpl getEntitlementListResource() {
        return this.entitlementListResource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: entitlementResource, reason: from getter */
    public EntitlementResourceImpl getEntitlementResource() {
        return this.entitlementResource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: entitlementV2Resource, reason: from getter */
    public EntitlementV2ResourceImpl getEntitlementV2Resource() {
        return this.entitlementV2Resource;
    }

    @Override // com.disney.wdpro.ma.das.services.client.DasVasApiClient
    @NotNull
    /* JADX INFO: renamed from: partyResource, reason: from getter */
    public PartyResourceImpl getPartyResource() {
        return this.partyResource;
    }

    public /* synthetic */ DasVasApiClientImpl(l lVar, MAServicesEnvironment mAServicesEnvironment, h hVar, j jVar, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider, ControllerConfiguration controllerConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, mAServicesEnvironment, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, (i & 128) != 0 ? new ControllerConfiguration(mAServicesEnvironment, lVar, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, false, 128, (DefaultConstructorMarker) null) : controllerConfiguration);
    }
}
