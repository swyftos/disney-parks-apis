package nu;

import com.disney.wdpro.ma.services.commons.StringExtensionsKt;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.Product;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnu/q;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lnu/r;", "Lsu/x;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "parameters", "", "a", "(Lnu/r;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Put;", "c", "()Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Put;", "", "b", "(Lnu/r;)Ljava/lang/Object;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q extends BaseController<UpdateProductStateV1Payload, Product> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String endpoint(@NotNull UpdateProductStateV1Payload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        UpdateProductStateV1Payload.PathParameters pathParameters = parameters.getPathParameters();
        return "guests/" + StringExtensionsKt.httpEncode(pathParameters.getGuestId()) + "/products/" + StringExtensionsKt.httpEncode(pathParameters.getXbandId()) + "/state/update";
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object getRequestBody(@NotNull UpdateProductStateV1Payload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return parameters.getRequestBody();
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Put<Product> getRestRequestType() {
        return new BaseController.RestRequestType.Put<>(Product.class);
    }
}
