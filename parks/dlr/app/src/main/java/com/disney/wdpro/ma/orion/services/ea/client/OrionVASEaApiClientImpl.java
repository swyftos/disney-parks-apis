package com.disney.wdpro.ma.orion.services.ea.client;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.ma.orion.services.ea.client.flex.FlexResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.flexv2.FlexV2ResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.geniev2.GenieV2ResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.individualsv2.IndividualsV2ResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.ordersv2.OrdersV2ResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationgll.PlanningPurchaseModificationGLLResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationill.PlanningPurchaseModificationILLResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder.PlanningPurchaseModificationPremierOrderResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseorder.PlanningPurchaseOrderResourceImpl;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseultimateorder.PlanningPurchaseUltimateOrderResourceImpl;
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
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010;R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010<R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010=R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010>R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010?R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010@R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010AR\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010BR\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010CR\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010DR\u0014\u0010E\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010GR\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010H¨\u0006I"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClientImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "environment", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "Lcom/disney/wdpro/ma/services/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "interceptorProvider", "Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;", "maHeaderProvider", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/ma/services/commons/DeviceTime;Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;Lcom/disney/wdpro/ma/services/di/MAHeaderProvider;Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/flex/FlexResourceImpl;", "flexResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/flex/FlexResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/FlexV2ResourceImpl;", "flexV2Resource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/FlexV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GeneralResourceImpl;", "generalResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/general/GeneralResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResourceImpl;", "genieResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/GenieV2ResourceImpl;", "genieV2Resource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/GenieV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResourceImpl;", "individualsResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/IndividualsV2ResourceImpl;", "individualsV2Resource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/IndividualsV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/OrdersV2ResourceImpl;", "ordersV2Resource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/OrdersV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationgll/PlanningPurchaseModificationGLLResourceImpl;", "planningPurchaseModificationGLLResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationgll/PlanningPurchaseModificationGLLResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationill/PlanningPurchaseModificationILLResourceImpl;", "planningPurchaseModificationILLResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationill/PlanningPurchaseModificationILLResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/PlanningPurchaseModificationPremierOrderResourceImpl;", "planningPurchaseModificationPremierOrderResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/PlanningPurchaseModificationPremierOrderResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseorder/PlanningPurchaseOrderResourceImpl;", "planningPurchaseOrderResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseorder/PlanningPurchaseOrderResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningPurchaseUltimateOrderResourceImpl;", "planningPurchaseUltimateOrderResource", "()Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningPurchaseUltimateOrderResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flex/FlexResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/FlexV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GeneralResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/GenieV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/IndividualsV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/OrdersV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationgll/PlanningPurchaseModificationGLLResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationill/PlanningPurchaseModificationILLResourceImpl;", "planningPurchaseModificationUltimateOrderResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/PlanningPurchaseModificationPremierOrderResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseorder/PlanningPurchaseOrderResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningPurchaseUltimateOrderResourceImpl;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionVASEaApiClientImpl implements OrionVASEaApiClient {

    @NotNull
    private final FlexResourceImpl flexResource;

    @NotNull
    private final FlexV2ResourceImpl flexV2Resource;

    @NotNull
    private final GeneralResourceImpl generalResource;

    @NotNull
    private final GenieResourceImpl genieResource;

    @NotNull
    private final GenieV2ResourceImpl genieV2Resource;

    @NotNull
    private final IndividualsResourceImpl individualsResource;

    @NotNull
    private final IndividualsV2ResourceImpl individualsV2Resource;

    @NotNull
    private final OrdersV2ResourceImpl ordersV2Resource;

    @NotNull
    private final PlanningPurchaseModificationGLLResourceImpl planningPurchaseModificationGLLResource;

    @NotNull
    private final PlanningPurchaseModificationILLResourceImpl planningPurchaseModificationILLResource;

    @NotNull
    private final PlanningPurchaseModificationPremierOrderResourceImpl planningPurchaseModificationUltimateOrderResource;

    @NotNull
    private final PlanningPurchaseOrderResourceImpl planningPurchaseOrderResource;

    @NotNull
    private final PlanningPurchaseUltimateOrderResourceImpl planningPurchaseUltimateOrderResource;

    @Inject
    public OrionVASEaApiClientImpl(@NotNull l lVar, @NotNull MAServicesEnvironment mAServicesEnvironment, @NotNull h hVar, @NotNull j jVar, @NotNull DeviceTime deviceTime, @NotNull AuthInterceptorProvider authInterceptorProvider, @NotNull MAHeaderProvider mAHeaderProvider, @NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(mAServicesEnvironment, "environment");
        Intrinsics.checkNotNullParameter(hVar, "decoder");
        Intrinsics.checkNotNullParameter(jVar, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(authInterceptorProvider, "interceptorProvider");
        Intrinsics.checkNotNullParameter(mAHeaderProvider, "maHeaderProvider");
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.flexResource = new FlexResourceImpl(controllerConfiguration);
        this.flexV2Resource = new FlexV2ResourceImpl(controllerConfiguration);
        this.generalResource = new GeneralResourceImpl(controllerConfiguration);
        this.genieResource = new GenieResourceImpl(controllerConfiguration);
        this.genieV2Resource = new GenieV2ResourceImpl(controllerConfiguration);
        this.individualsResource = new IndividualsResourceImpl(controllerConfiguration);
        this.individualsV2Resource = new IndividualsV2ResourceImpl(controllerConfiguration);
        this.ordersV2Resource = new OrdersV2ResourceImpl(controllerConfiguration);
        this.planningPurchaseModificationGLLResource = new PlanningPurchaseModificationGLLResourceImpl(controllerConfiguration);
        this.planningPurchaseModificationILLResource = new PlanningPurchaseModificationILLResourceImpl(controllerConfiguration);
        this.planningPurchaseModificationUltimateOrderResource = new PlanningPurchaseModificationPremierOrderResourceImpl(controllerConfiguration);
        this.planningPurchaseOrderResource = new PlanningPurchaseOrderResourceImpl(controllerConfiguration);
        this.planningPurchaseUltimateOrderResource = new PlanningPurchaseUltimateOrderResourceImpl(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: flexResource, reason: from getter */
    public FlexResourceImpl getFlexResource() {
        return this.flexResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: flexV2Resource, reason: from getter */
    public FlexV2ResourceImpl getFlexV2Resource() {
        return this.flexV2Resource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: generalResource, reason: from getter */
    public GeneralResourceImpl getGeneralResource() {
        return this.generalResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: genieResource, reason: from getter */
    public GenieResourceImpl getGenieResource() {
        return this.genieResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: genieV2Resource, reason: from getter */
    public GenieV2ResourceImpl getGenieV2Resource() {
        return this.genieV2Resource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: individualsResource, reason: from getter */
    public IndividualsResourceImpl getIndividualsResource() {
        return this.individualsResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: individualsV2Resource, reason: from getter */
    public IndividualsV2ResourceImpl getIndividualsV2Resource() {
        return this.individualsV2Resource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: ordersV2Resource, reason: from getter */
    public OrdersV2ResourceImpl getOrdersV2Resource() {
        return this.ordersV2Resource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: planningPurchaseModificationGLLResource, reason: from getter */
    public PlanningPurchaseModificationGLLResourceImpl getPlanningPurchaseModificationGLLResource() {
        return this.planningPurchaseModificationGLLResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: planningPurchaseModificationILLResource, reason: from getter */
    public PlanningPurchaseModificationILLResourceImpl getPlanningPurchaseModificationILLResource() {
        return this.planningPurchaseModificationILLResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: planningPurchaseModificationPremierOrderResource, reason: from getter */
    public PlanningPurchaseModificationPremierOrderResourceImpl getPlanningPurchaseModificationUltimateOrderResource() {
        return this.planningPurchaseModificationUltimateOrderResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: planningPurchaseOrderResource, reason: from getter */
    public PlanningPurchaseOrderResourceImpl getPlanningPurchaseOrderResource() {
        return this.planningPurchaseOrderResource;
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient
    @NotNull
    /* JADX INFO: renamed from: planningPurchaseUltimateOrderResource, reason: from getter */
    public PlanningPurchaseUltimateOrderResourceImpl getPlanningPurchaseUltimateOrderResource() {
        return this.planningPurchaseUltimateOrderResource;
    }

    public /* synthetic */ OrionVASEaApiClientImpl(l lVar, MAServicesEnvironment mAServicesEnvironment, h hVar, j jVar, DeviceTime deviceTime, AuthInterceptorProvider authInterceptorProvider, MAHeaderProvider mAHeaderProvider, ControllerConfiguration controllerConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, mAServicesEnvironment, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, (i & 128) != 0 ? new ControllerConfiguration(mAServicesEnvironment, lVar, hVar, jVar, deviceTime, authInterceptorProvider, mAHeaderProvider, false, 128, (DefaultConstructorMarker) null) : controllerConfiguration);
    }
}
