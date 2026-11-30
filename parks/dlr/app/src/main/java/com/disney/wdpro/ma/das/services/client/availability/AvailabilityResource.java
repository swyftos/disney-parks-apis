package com.disney.wdpro.ma.das.services.client.availability;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.ExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponse;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00042\u0006\u0010\u0003\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availability/AvailabilityResource;", "", "Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityResponse;", "getExperienceAvailability", "(Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "getExperienceAvailabilityV1", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/availability/GetSingleExperienceAvailabilityPayload;", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponse;", "getSingleExperienceAvailability", "(Lcom/disney/wdpro/ma/das/services/client/availability/GetSingleExperienceAvailabilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface AvailabilityResource {
    @NotNull
    f0<ExperienceAvailabilityResponse> getExperienceAvailability(@NotNull GetExperienceAvailabilityPayload request);

    @NotNull
    f0<ExperienceAvailabilityResponse> getExperienceAvailabilityV1();

    @NotNull
    f0<SingleExperienceAvailabilityResponse> getSingleExperienceAvailability(@NotNull GetSingleExperienceAvailabilityPayload request);
}
