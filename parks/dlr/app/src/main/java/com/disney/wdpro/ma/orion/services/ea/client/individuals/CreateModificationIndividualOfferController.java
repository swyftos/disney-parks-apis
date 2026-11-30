package com.disney.wdpro.ma.orion.services.ea.client.individuals;

import com.disney.wdpro.ma.orion.services.ea.models.response.ModificationOfferResponse;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferController;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationOfferResponse;", "config", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "endpoint", "", "parameters", "getRestRequestType", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Post;", "getRequestBody", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CreateModificationIndividualOfferController extends BaseController<CreateModificationIndividualOfferPayload, ModificationOfferResponse> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateModificationIndividualOfferController(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    public String endpoint(@NotNull CreateModificationIndividualOfferPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return "api/v1/products/modifications/individuals/offers";
    }

    @NotNull
    public Object getRequestBody(@NotNull CreateModificationIndividualOfferPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return parameters.getRequestBody();
    }

    @NotNull
    /* JADX INFO: renamed from: getRestRequestType, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Post<ModificationOfferResponse> m41getRestRequestType() {
        return new BaseController.RestRequestType.Post<>(ModificationOfferResponse.class);
    }
}
