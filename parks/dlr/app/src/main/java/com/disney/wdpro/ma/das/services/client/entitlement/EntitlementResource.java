package com.disney.wdpro.ma.das.services.client.entitlement;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.BookingResponse;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/entitlement/EntitlementResource;", "", "Lcom/disney/wdpro/ma/das/services/client/entitlement/CreateBookingV1Payload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/BookingResponse;", "createBookingV1", "(Lcom/disney/wdpro/ma/das/services/client/entitlement/CreateBookingV1Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/entitlement/DeleteEntitlementsPayload;", "", "deleteEntitlements", "(Lcom/disney/wdpro/ma/das/services/client/entitlement/DeleteEntitlementsPayload;)Lcom/disney/wdpro/httpclient/f0;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface EntitlementResource {
    @NotNull
    f0<BookingResponse> createBookingV1(@NotNull CreateBookingV1Payload request);

    @NotNull
    f0<Unit> deleteEntitlements(@NotNull DeleteEntitlementsPayload request);
}
