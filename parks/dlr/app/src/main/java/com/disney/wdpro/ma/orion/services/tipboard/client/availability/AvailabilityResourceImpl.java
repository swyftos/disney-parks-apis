package com.disney.wdpro.ma.orion.services.tipboard.client.availability;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.DineResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ExperienceResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ModificationExperienceResponse;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.ParksResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\b2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/AvailabilityResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/AvailabilityResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/DineResponse;", "getDining", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetExperiencesPayload;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceResponse;", "getExperiences", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetExperiencesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ModificationExperienceResponse;", "getFlexModificationExperiences", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParksResponse;", "getParks", "(Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningController;", "getDiningController", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetDiningController;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetExperiencesController;", "getExperiencesController", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetExperiencesController;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesController;", "getFlexModificationExperiencesController", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetFlexModificationExperiencesController;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksController;", "getParksController", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksController;", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AvailabilityResourceImpl implements AvailabilityResource {

    @NotNull
    private final GetDiningController getDiningController;

    @NotNull
    private final GetExperiencesController getExperiencesController;

    @NotNull
    private final GetFlexModificationExperiencesController getFlexModificationExperiencesController;

    @NotNull
    private final GetParksController getParksController;

    public AvailabilityResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.getDiningController = new GetDiningController(controllerConfiguration);
        this.getExperiencesController = new GetExperiencesController(controllerConfiguration);
        this.getFlexModificationExperiencesController = new GetFlexModificationExperiencesController(controllerConfiguration);
        this.getParksController = new GetParksController(controllerConfiguration);
    }

    @Override // com.disney.wdpro.ma.orion.services.tipboard.client.availability.AvailabilityResource
    @NotNull
    public f0<DineResponse> getDining(@NotNull GetDiningPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getDiningController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.tipboard.client.availability.AvailabilityResource
    @NotNull
    public f0<ExperienceResponse> getExperiences(@NotNull GetExperiencesPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getExperiencesController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.tipboard.client.availability.AvailabilityResource
    @NotNull
    public f0<ModificationExperienceResponse> getFlexModificationExperiences(@NotNull GetFlexModificationExperiencesPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getFlexModificationExperiencesController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.tipboard.client.availability.AvailabilityResource
    @NotNull
    public f0<ParksResponse> getParks(@NotNull GetParksPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getParksController.execute(request);
    }
}
