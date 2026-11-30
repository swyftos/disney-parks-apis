package com.disney.wdpro.ma.orion.services.tipboard.client.availability;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DineResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ExperienceResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ModificationExperienceResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ParksResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/AvailabilityResource;", "", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineResponse;", "getDining", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetExperiencesPayload;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceResponse;", "getExperiences", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetExperiencesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperienceResponse;", "getFlexModificationExperiences", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParksResponse;", "getParks", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AvailabilityResource {
    @NotNull
    f0<DineResponse> getDining(@NotNull GetDiningPayload request);

    @NotNull
    f0<ExperienceResponse> getExperiences(@NotNull GetExperiencesPayload request);

    @NotNull
    f0<ModificationExperienceResponse> getFlexModificationExperiences(@NotNull GetFlexModificationExperiencesPayload request);

    @NotNull
    f0<ParksResponse> getParks(@NotNull GetParksPayload request);
}
