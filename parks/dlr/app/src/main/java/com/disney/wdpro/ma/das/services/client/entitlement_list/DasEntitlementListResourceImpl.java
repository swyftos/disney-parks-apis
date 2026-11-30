package com.disney.wdpro.ma.das.services.client.entitlement_list;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.DasBookedEntitlementsResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/entitlement_list/DasEntitlementListResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/entitlement_list/DasEntitlementListResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/DasBookedEntitlementsResponse;", "getActiveDasEntitlements", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/entitlement_list/GetActiveDasEntitlementsController;", "getActiveDasEntitlementsController", "Lcom/disney/wdpro/ma/das/services/client/entitlement_list/GetActiveDasEntitlementsController;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasEntitlementListResourceImpl implements DasEntitlementListResource {

    @NotNull
    private final GetActiveDasEntitlementsController getActiveDasEntitlementsController;

    public DasEntitlementListResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.getActiveDasEntitlementsController = new GetActiveDasEntitlementsController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.das.services.client.entitlement_list.DasEntitlementListResource
    @NotNull
    public f0<DasBookedEntitlementsResponse> getActiveDasEntitlements() {
        return this.getActiveDasEntitlementsController.execute(Unit.INSTANCE);
    }
}
