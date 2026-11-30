package com.disney.wdpro.ma.das.services.client.availability;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.das.services.models.response.ExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availability/AvailabilityResourceImpl;", "Lcom/disney/wdpro/ma/das/services/client/availability/AvailabilityResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityResponse;", "getExperienceAvailability", "(Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "getExperienceAvailabilityV1", "()Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/availability/GetSingleExperienceAvailabilityPayload;", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponse;", "getSingleExperienceAvailability", "(Lcom/disney/wdpro/ma/das/services/client/availability/GetSingleExperienceAvailabilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityController;", "getExperienceAvailabilityController", "Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityController;", "Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityV1Controller;", "getExperienceAvailabilityV1Controller", "Lcom/disney/wdpro/ma/das/services/client/availability/GetExperienceAvailabilityV1Controller;", "Lcom/disney/wdpro/ma/das/services/client/availability/GetSingleExperienceAvailabilityController;", "getSingleExperienceAvailabilityController", "Lcom/disney/wdpro/ma/das/services/client/availability/GetSingleExperienceAvailabilityController;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class AvailabilityResourceImpl implements AvailabilityResource {

    @NotNull
    private final GetExperienceAvailabilityController getExperienceAvailabilityController;

    @NotNull
    private final GetExperienceAvailabilityV1Controller getExperienceAvailabilityV1Controller;

    @NotNull
    private final GetSingleExperienceAvailabilityController getSingleExperienceAvailabilityController;

    public AvailabilityResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.getExperienceAvailabilityController = new GetExperienceAvailabilityController(controllerConfiguration);
        this.getExperienceAvailabilityV1Controller = new GetExperienceAvailabilityV1Controller(controllerConfiguration);
        this.getSingleExperienceAvailabilityController = new GetSingleExperienceAvailabilityController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.das.services.client.availability.AvailabilityResource
    @NotNull
    public f0<ExperienceAvailabilityResponse> getExperienceAvailability(@NotNull GetExperienceAvailabilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getExperienceAvailabilityController.execute(request);
    }

    @Override // com.disney.wdpro.ma.das.services.client.availability.AvailabilityResource
    @NotNull
    public f0<ExperienceAvailabilityResponse> getExperienceAvailabilityV1() {
        return this.getExperienceAvailabilityV1Controller.execute(Unit.INSTANCE);
    }

    @Override // com.disney.wdpro.ma.das.services.client.availability.AvailabilityResource
    @NotNull
    public f0<SingleExperienceAvailabilityResponse> getSingleExperienceAvailability(@NotNull GetSingleExperienceAvailabilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getSingleExperienceAvailabilityController.execute(request);
    }
}
