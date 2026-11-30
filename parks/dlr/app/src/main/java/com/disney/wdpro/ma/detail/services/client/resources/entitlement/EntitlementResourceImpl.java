package com.disney.wdpro.ma.detail.services.client.resources.entitlement;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.detail.services.controllers.entitlement.CancelEntitlementsController;
import com.disney.wdpro.ma.detail.services.controllers.entitlement.GetEntitlementsController;
import com.disney.wdpro.ma.detail.services.controllers.entitlement.GetSingleEntitlementController;
import com.disney.wdpro.ma.detail.services.models.EntitlementsResponse;
import com.disney.wdpro.ma.detail.services.models.SingleEntitlementResponse;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.CancelEntitlementsPayload;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.GetEntitlementsPayload;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.GetSingleEntitlementPayload;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/client/resources/entitlement/EntitlementResourceImpl;", "Lcom/disney/wdpro/ma/detail/services/client/resources/entitlement/EntitlementResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetEntitlementsPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/EntitlementsResponse;", "getEntitlements", "(Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetEntitlementsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetSingleEntitlementPayload;", "Lcom/disney/wdpro/ma/detail/services/models/SingleEntitlementResponse;", "getSingleEntitlement", "(Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetSingleEntitlementPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload;", "", "cancelEntitlements", "(Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/controllers/entitlement/GetEntitlementsController;", "getEntitlementsController", "Lcom/disney/wdpro/ma/detail/services/controllers/entitlement/GetEntitlementsController;", "Lcom/disney/wdpro/ma/detail/services/controllers/entitlement/GetSingleEntitlementController;", "getSingleEntitlementController", "Lcom/disney/wdpro/ma/detail/services/controllers/entitlement/GetSingleEntitlementController;", "Lcom/disney/wdpro/ma/detail/services/controllers/entitlement/CancelEntitlementsController;", "cancelEntitlementsController", "Lcom/disney/wdpro/ma/detail/services/controllers/entitlement/CancelEntitlementsController;", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class EntitlementResourceImpl implements EntitlementResource {

    @NotNull
    private final CancelEntitlementsController cancelEntitlementsController;

    @NotNull
    private final GetEntitlementsController getEntitlementsController;

    @NotNull
    private final GetSingleEntitlementController getSingleEntitlementController;

    public EntitlementResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.getEntitlementsController = new GetEntitlementsController(controllerConfiguration);
        this.getSingleEntitlementController = new GetSingleEntitlementController(controllerConfiguration);
        this.cancelEntitlementsController = new CancelEntitlementsController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.detail.services.client.resources.entitlement.EntitlementResource
    @NotNull
    public f0<Unit> cancelEntitlements(@NotNull CancelEntitlementsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.cancelEntitlementsController.execute(request);
    }

    @Override // com.disney.wdpro.ma.detail.services.client.resources.entitlement.EntitlementResource
    @NotNull
    public f0<EntitlementsResponse> getEntitlements(@NotNull GetEntitlementsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getEntitlementsController.execute(request);
    }

    @Override // com.disney.wdpro.ma.detail.services.client.resources.entitlement.EntitlementResource
    @NotNull
    public f0<SingleEntitlementResponse> getSingleEntitlement(@NotNull GetSingleEntitlementPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getSingleEntitlementController.execute(request);
    }
}
