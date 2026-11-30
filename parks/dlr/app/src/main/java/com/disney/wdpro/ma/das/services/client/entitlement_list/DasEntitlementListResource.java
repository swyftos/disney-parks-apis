package com.disney.wdpro.ma.das.services.client.entitlement_list;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.DasBookedEntitlementsResponse;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/entitlement_list/DasEntitlementListResource;", "", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/DasBookedEntitlementsResponse;", "getActiveDasEntitlements", "()Lcom/disney/wdpro/httpclient/f0;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface DasEntitlementListResource {
    @NotNull
    f0<DasBookedEntitlementsResponse> getActiveDasEntitlements();
}
