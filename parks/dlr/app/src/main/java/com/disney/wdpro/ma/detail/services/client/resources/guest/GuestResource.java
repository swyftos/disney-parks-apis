package com.disney.wdpro.ma.detail.services.client.resources.guest;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.detail.services.models.GuestResponse;
import com.disney.wdpro.ma.detail.services.models.input.guest.GetGuestsPayload;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/client/resources/guest/GuestResource;", "", "Lcom/disney/wdpro/ma/detail/services/models/input/guest/GetGuestsPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/detail/services/models/GuestResponse;", "getGuests", "(Lcom/disney/wdpro/ma/detail/services/models/input/guest/GetGuestsPayload;)Lcom/disney/wdpro/httpclient/f0;", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface GuestResource {
    @NotNull
    f0<GuestResponse> getGuests(@NotNull GetGuestsPayload request);
}
