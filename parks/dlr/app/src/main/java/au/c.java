package au;

import com.disney.wdpro.ma.services.commons.StringExtensionsKt;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import fu.DeleteProductAssociationResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lau/c;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lau/d;", "Lfu/f;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "parameters", StringUtils.EMPTY, "a", "(Lau/d;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Delete;", "getRestRequestType", "()Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Delete;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends BaseController<DeleteGuestProductAssociationPayload, DeleteProductAssociationResponse> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String endpoint(@NotNull DeleteGuestProductAssociationPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        DeleteGuestProductAssociationPayload.PathParameters pathParameters = parameters.getPathParameters();
        return "guests/" + StringExtensionsKt.httpEncode(pathParameters.getGuestId()) + "/products/" + StringExtensionsKt.httpEncode(pathParameters.getExternalNumber()) + "/association";
    }

    @NotNull
    /* JADX INFO: renamed from: getRestRequestType, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Delete<DeleteProductAssociationResponse> m1getRestRequestType() {
        return new BaseController.RestRequestType.Delete<>(DeleteProductAssociationResponse.class);
    }
}
