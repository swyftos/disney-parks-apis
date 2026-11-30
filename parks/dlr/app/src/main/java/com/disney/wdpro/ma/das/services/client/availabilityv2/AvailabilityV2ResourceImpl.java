package com.disney.wdpro.ma.das.services.client.availabilityv2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.ExperienceAvailabilityResponseV2;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV2;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\u0007\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv2/AvailabilityV2ResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/AvailabilityV2Resource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV2;", "getExperienceAvailabilityForPark", "(Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityResponseV2;", "getExperiencesAvailability", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload;", "getExperiencesAvailabilityForPark", "(Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkController;", "getExperienceAvailabilityForParkController", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkController;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityController;", "getExperiencesAvailabilityController", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityController;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkController;", "getExperiencesAvailabilityForParkController", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperiencesAvailabilityForParkController;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class AvailabilityV2ResourceImpl implements AvailabilityV2Resource {

    @NotNull
    private final GetExperienceAvailabilityForParkController getExperienceAvailabilityForParkController;

    @NotNull
    private final GetExperiencesAvailabilityController getExperiencesAvailabilityController;

    @NotNull
    private final GetExperiencesAvailabilityForParkController getExperiencesAvailabilityForParkController;

    public AvailabilityV2ResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.getExperienceAvailabilityForParkController = new GetExperienceAvailabilityForParkController(controllerConfiguration);
        this.getExperiencesAvailabilityController = new GetExperiencesAvailabilityController(controllerConfiguration);
        this.getExperiencesAvailabilityForParkController = new GetExperiencesAvailabilityForParkController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.das.services.client.availabilityv2.AvailabilityV2Resource
    @NotNull
    public f0<SingleExperienceAvailabilityResponseV2> getExperienceAvailabilityForPark(@NotNull GetExperienceAvailabilityForParkPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getExperienceAvailabilityForParkController.execute(request);
    }

    @Override // com.disney.wdpro.ma.das.services.client.availabilityv2.AvailabilityV2Resource
    @NotNull
    public f0<ExperienceAvailabilityResponseV2> getExperiencesAvailability() {
        return this.getExperiencesAvailabilityController.execute(Unit.INSTANCE);
    }

    @Override // com.disney.wdpro.ma.das.services.client.availabilityv2.AvailabilityV2Resource
    @NotNull
    public f0<ExperienceAvailabilityResponseV2> getExperiencesAvailabilityForPark(@NotNull GetExperiencesAvailabilityForParkPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getExperiencesAvailabilityForParkController.execute(request);
    }
}
