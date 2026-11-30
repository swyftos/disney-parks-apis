package com.disney.wdpro.ma.orion.services.ea.environment;

import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toMAEaServiceEnvironment", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "Lcom/disney/wdpro/ma/orion/services/ea/environment/OrionEaEnvironment;", "orion-ea-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionEaEnvironmentKt {
    @NotNull
    public static final MAServicesEnvironment toMAEaServiceEnvironment(@NotNull final OrionEaEnvironment orionEaEnvironment) {
        Intrinsics.checkNotNullParameter(orionEaEnvironment, "<this>");
        return new MAServicesEnvironment() { // from class: com.disney.wdpro.ma.orion.services.ea.environment.OrionEaEnvironmentKt.toMAEaServiceEnvironment.1
            public String getMAServicesBaseUrl() {
                return orionEaEnvironment.getOrionVASBaseUrl();
            }
        };
    }
}
