package com.disney.wdpro.ma.das.services.client.availabilityv2;

import com.disney.wdpro.ma.das.services.models.response.SingleExperienceAvailabilityResponseV2;
import com.disney.wdpro.ma.services.commons.StringExtensionsKt;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkController;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lcom/disney/wdpro/ma/das/services/client/availabilityv2/GetExperienceAvailabilityForParkPayload;", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV2;", "config", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "endpoint", "", "parameters", "getRestRequestType", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Get;", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class GetExperienceAvailabilityForParkController extends BaseController<GetExperienceAvailabilityForParkPayload, SingleExperienceAvailabilityResponseV2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetExperienceAvailabilityForParkController(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    public String endpoint(@NotNull GetExperienceAvailabilityForParkPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        GetExperienceAvailabilityForParkPayload.PathParameters pathParameters = parameters.getPathParameters();
        return "api/v2/availability/parks/" + StringExtensionsKt.httpEncode(pathParameters.getParkId()) + "/experiences/" + StringExtensionsKt.httpEncode(pathParameters.getExperienceId());
    }

    @NotNull
    /* JADX INFO: renamed from: getRestRequestType, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Get<SingleExperienceAvailabilityResponseV2> m8getRestRequestType() {
        return new BaseController.RestRequestType.Get<>(SingleExperienceAvailabilityResponseV2.class);
    }
}
