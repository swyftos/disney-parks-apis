package com.disney.wdpro.ma.orion.services.ea.client.individualsv2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.IndividualOfferResponseV2;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/IndividualsV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/IndividualsV2Resource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/CreateIndividualOfferPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/IndividualOfferResponseV2;", "createIndividualOffer", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/CreateIndividualOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/CreateIndividualOfferController;", "createIndividualOfferController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/CreateIndividualOfferController;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IndividualsV2ResourceImpl implements IndividualsV2Resource {

    @NotNull
    private final CreateIndividualOfferController createIndividualOfferController;

    public IndividualsV2ResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.createIndividualOfferController = new CreateIndividualOfferController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individualsv2.IndividualsV2Resource
    @NotNull
    public f0<IndividualOfferResponseV2> createIndividualOffer(@NotNull CreateIndividualOfferPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createIndividualOfferController.execute(request);
    }
}
