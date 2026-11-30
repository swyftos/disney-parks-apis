package com.disney.wdpro.ma.orion.services.tipboard.client.availability;

import com.disney.wdpro.ma.orion.services.tipboard.models.response.ParksResponse;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksController;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/GetParksPayload;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ParksResponse;", "config", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "endpoint", "", "parameters", "getRestRequestType", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Get;", "getQueryParametersMap", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetParksController extends BaseController<GetParksPayload, ParksResponse> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetParksController(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    public String endpoint(@NotNull GetParksPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return "api/v1/parks";
    }

    @NotNull
    public Map<String, String> getQueryParametersMap(@NotNull GetParksPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String userId = parameters.getQueryParameters().getUserId();
        if (userId != null) {
            linkedHashMap.put("userId", userId);
        }
        String lastSelectedParkId = parameters.getQueryParameters().getLastSelectedParkId();
        if (lastSelectedParkId != null) {
            linkedHashMap.put("lastSelectedParkId", lastSelectedParkId);
        }
        String lastSelectedParkDateTime = parameters.getQueryParameters().getLastSelectedParkDateTime();
        if (lastSelectedParkDateTime != null) {
            linkedHashMap.put("lastSelectedParkDateTime", lastSelectedParkDateTime.toString());
        }
        LocalDate date = parameters.getQueryParameters().getDate();
        if (date != null) {
            linkedHashMap.put("date", date.toString());
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: getRestRequestType, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Get<ParksResponse> m70getRestRequestType() {
        return new BaseController.RestRequestType.Get<>(ParksResponse.class);
    }
}
