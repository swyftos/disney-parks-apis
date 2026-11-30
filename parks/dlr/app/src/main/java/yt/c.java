package yt;

import com.disney.wdpro.ma.services.commons.StringExtensionsKt;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import fu.GuestResponse;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lyt/c;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lyt/d;", "Lfu/q;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "parameters", StringUtils.EMPTY, "a", "(Lyt/d;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Get;", "getRestRequestType", "()Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Get;", StringUtils.EMPTY, "b", "(Lyt/d;)Ljava/util/Map;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends BaseController<GetGuestsPayload, GuestResponse> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String endpoint(@NotNull GetGuestsPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return "users/" + StringExtensionsKt.httpEncode(parameters.getPathParameters().getUserId()) + "/guests";
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<String, String> getQueryParametersMap(@NotNull GetGuestsPayload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean includeLinkedGuests = parameters.getQueryParameters().getIncludeLinkedGuests();
        if (includeLinkedGuests != null) {
            linkedHashMap.put("includeLinkedGuests", String.valueOf(includeLinkedGuests.booleanValue()));
        }
        Boolean includeProducts = parameters.getQueryParameters().getIncludeProducts();
        if (includeProducts != null) {
            linkedHashMap.put("includeProducts", String.valueOf(includeProducts.booleanValue()));
        }
        String productId = parameters.getQueryParameters().getProductId();
        if (productId != null) {
            linkedHashMap.put("productId", productId);
        }
        String productMediaCategory = parameters.getQueryParameters().getProductMediaCategory();
        if (productMediaCategory != null) {
            linkedHashMap.put("productMediaCategory", productMediaCategory);
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: getRestRequestType, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Get<GuestResponse> m9384getRestRequestType() {
        return new BaseController.RestRequestType.Get<>(GuestResponse.class);
    }
}
