package com.disney.wdpro.ma.orion.services.tipboard.client;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.orion.services.tipboard.client.availability.AvailabilityResourceImpl;
import com.disney.wdpro.ma.orion.services.tipboard.client.availabilityv2.AvailabilityV2ResourceImpl;
import com.disney.wdpro.ma.orion.services.tipboard.client.planningavailability.PlanningAvailabilityResourceImpl;
import com.disney.wdpro.ma.services.commons.DeviceTime;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClientImpl;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "environment", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "interceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "maHeaderProvider", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/AvailabilityResourceImpl;", "availabilityResource", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/AvailabilityResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/AvailabilityV2ResourceImpl;", "availabilityV2Resource", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/AvailabilityV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/planningavailability/PlanningAvailabilityResourceImpl;", "planningAvailabilityResource", "()Lcom/disney/wdpro/ma/orion/services/tipboard/client/planningavailability/PlanningAvailabilityResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/AvailabilityResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/AvailabilityV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/planningavailability/PlanningAvailabilityResourceImpl;", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionVASTipBoardApiClientImpl implements OrionVASTipBoardApiClient {

    @NotNull
    private final AvailabilityResourceImpl availabilityResource;

    @NotNull
    private final AvailabilityV2ResourceImpl availabilityV2Resource;

    @NotNull
    private final PlanningAvailabilityResourceImpl planningAvailabilityResource;

    @Inject
    public OrionVASTipBoardApiClientImpl(@NotNull l lVar, @NotNull MAServicesEnvironment mAServicesEnvironment, @NotNull h hVar, @NotNull j jVar, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider authInterceptorProvider, @NotNull MAHeaderProvider mAHeaderProvider, @NotNull ControllerConfiguration controllerConfiguration) {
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
        this.planningAvailabilityResource = new PlanningAvailabilityResourceImpl(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient
    @NotNull
    /* JADX INFO: renamed from: availabilityResource, reason: from getter */
    public AvailabilityResourceImpl getAvailabilityResource() {
        return this.availabilityResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient
    @NotNull
    /* JADX INFO: renamed from: availabilityV2Resource, reason: from getter */
    public AvailabilityV2ResourceImpl getAvailabilityV2Resource() {
        return this.availabilityV2Resource;
    }

    @Override // com.disney.wdpro.ma.orion.services.tipboard.client.OrionVASTipBoardApiClient
    @NotNull
    /* JADX INFO: renamed from: planningAvailabilityResource, reason: from getter */
    public PlanningAvailabilityResourceImpl getPlanningAvailabilityResource() {
        return this.planningAvailabilityResource;
    }

    public /* synthetic */ OrionVASTipBoardApiClientImpl(l lVar, MAServicesEnvironment mAServicesEnvironment, h hVar, j jVar, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider, ControllerConfiguration controllerConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, mAServicesEnvironment, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, (i & 128) != 0 ? new ControllerConfiguration(mAServicesEnvironment, lVar, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, false, 128, (DefaultConstructorMarker) null) : controllerConfiguration);
    }
}
