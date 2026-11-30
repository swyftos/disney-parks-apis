package com.disney.wdpro.ma.detail.services.client.resources.entitlement;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.detail.services.models.EntitlementsResponse;
import com.disney.wdpro.ma.detail.services.models.SingleEntitlementResponse;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.CancelEntitlementsPayload;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.GetEntitlementsPayload;
import com.disney.wdpro.ma.detail.services.models.input.entitlement.GetSingleEntitlementPayload;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/client/resources/entitlement/EntitlementResource;", "", "Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetEntitlementsPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/EntitlementsResponse;", "getEntitlements", "(Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetEntitlementsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetSingleEntitlementPayload;", "Lcom/disney/wdpro/ma/detail/services/models/SingleEntitlementResponse;", "getSingleEntitlement", "(Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/GetSingleEntitlementPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload;", "", "cancelEntitlements", "(Lcom/disney/wdpro/ma/detail/services/models/input/entitlement/CancelEntitlementsPayload;)Lcom/disney/wdpro/httpclient/f0;", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface EntitlementResource {
    @NotNull
    f0<Unit> cancelEntitlements(@NotNull CancelEntitlementsPayload request);

    @NotNull
    f0<EntitlementsResponse> getEntitlements(@NotNull GetEntitlementsPayload request);

    @NotNull
    f0<SingleEntitlementResponse> getSingleEntitlement(@NotNull GetSingleEntitlementPayload request);
}
