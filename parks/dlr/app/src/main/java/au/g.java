package au;

import com.disney.wdpro.ma.services.commons.StringExtensionsKt;
import com.disney.wdpro.ma.services.controllers.BaseController;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import fu.MediaAssetPackageEligibility;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lau/g;", "Lcom/disney/wdpro/ma/services/controllers/BaseController;", "Lau/h;", "Lfu/w;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "parameters", StringUtils.EMPTY, "a", "(Lau/h;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Get;", "getRestRequestType", "()Lcom/disney/wdpro/ma/services/controllers/BaseController$RestRequestType$Get;", StringUtils.EMPTY, "b", "(Lau/h;)Ljava/util/Map;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g extends BaseController<GetMagicbandPlusAssetsV1Payload, MediaAssetPackageEligibility> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull ControllerConfiguration controllerConfiguration) {
        super(controllerConfiguration);
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String endpoint(@NotNull GetMagicbandPlusAssetsV1Payload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        GetMagicbandPlusAssetsV1Payload.PathParameters pathParameters = parameters.getPathParameters();
        return "guests/" + StringExtensionsKt.httpEncode(pathParameters.getGuestId()) + "/products/" + StringExtensionsKt.httpEncode(pathParameters.getPublicId()) + "/assets";
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map<String, String> getQueryParametersMap(@NotNull GetMagicbandPlusAssetsV1Payload parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean skipImdmCache = parameters.getQueryParameters().getSkipImdmCache();
        if (skipImdmCache != null) {
            linkedHashMap.put("skipImdmCache", String.valueOf(skipImdmCache.booleanValue()));
        }
        return linkedHashMap;
    }

    @NotNull
    /* JADX INFO: renamed from: getRestRequestType, reason: merged with bridge method [inline-methods] */
    public BaseController.RestRequestType.Get<MediaAssetPackageEligibility> m3getRestRequestType() {
        return new BaseController.RestRequestType.Get<>(MediaAssetPackageEligibility.class);
    }
}
