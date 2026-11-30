package com.disney.wdpro.ma.das.services.client.availabilityv2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.ExperienceAvailabilityResponseV2;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV2;
import kotlin.Metadata;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv2/AvailabilityV2Resource;", "", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV2;", "getExperienceAvailabilityForPark", "(Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityResponseV2;", "getExperiencesAvailability", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload;", "getExperiencesAvailabilityForPark", "(Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload;)Lcom/disney/wdpro/httpclient/f0;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface AvailabilityV2Resource {
    @NotNull
    f0<SingleExperienceAvailabilityResponseV2> getExperienceAvailabilityForPark(@NotNull GetExperienceAvailabilityForParkPayload request);

    @NotNull
    f0<ExperienceAvailabilityResponseV2> getExperiencesAvailability();

    @NotNull
    f0<ExperienceAvailabilityResponseV2> getExperiencesAvailabilityForPark(@NotNull GetExperiencesAvailabilityForParkPayload request);
}
