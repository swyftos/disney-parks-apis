package com.disney.wdpro.ma.das.services.client.entitlement;

import com.disney.wdpro.ma.das.services.models.response.BookingResponse;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/das/services/client/entitlement/CreateBookingV1Controller;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lcom/disney/wdpro/ma/das/services/client/entitlement/CreateBookingV1Payload;", "Lcom/disney/wdpro/ma/das/services/models/response/BookingResponse;", "config", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "endpoint", "", "parameters", "getRestRequestType", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Post;", "getRequestBody", "", "ma-das-services_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class CreateBookingV1Controller extends BaseController<CreateBookingV1Payload, BookingResponse> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateBookingV1Controller(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    public String endpoint(@NotNull CreateBookingV1Payload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return "api/v1/bookings";
    }

    @NotNull
    public Object getRequestBody(@NotNull CreateBookingV1Payload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return parameters.getRequestBody();
    }

    @NotNull
    /* JADX INFO: renamed from: getRestRequestType, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Post<BookingResponse> m14getRestRequestType() {
        return new BaseController.RestRequestType.Post<>(BookingResponse.class);
    }
}
