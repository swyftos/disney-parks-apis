package com.disney.wdpro.ma.das.services.client.availabilityv3;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV3;
import kotlin.Metadata;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv3/AvailabilityV3Resource;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload;", "request", "Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3;", "getExperiencesAvailability", "(Lcom/disney/wdpro/ma/das/services/client/availabilityv3/GetExperiencesAvailabilityPayload;)Lcom/disney/wdpro/httpclient/e0;", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AvailabilityV3Resource {
    @NotNull
    e0<SingleExperienceAvailabilityResponseV3> getExperiencesAvailability(@NotNull GetExperiencesAvailabilityPayload request);
}
