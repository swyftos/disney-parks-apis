package com.disney.wdpro.ma.orion.services.environment;

import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0005"}, d2 = {"toMAServiceEnvironment", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "Lcom/disney/wdpro/ma/orion/services/environment/OrionEnvironment;", "toMATipBoardServiceEnvironment", "toMAEaServiceEnvironment", "orion-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionEnvironmentKt {
    @NotNull
    public static final MAServicesEnvironment toMAEaServiceEnvironment(@NotNull final OrionEnvironment orionEnvironment) {
        Intrinsics.checkNotNullParameter(orionEnvironment, "<this>");
        return new MAServicesEnvironment() { // from class: com.disney.wdpro.ma.orion.services.environment.OrionEnvironmentKt.toMAEaServiceEnvironment.1
            public String getMAServicesBaseUrl() {
                return orionEnvironment.getOrionVASBaseUrl();
            }
        };
    }

    @NotNull
    public static final MAServicesEnvironment toMAServiceEnvironment(@NotNull final OrionEnvironment orionEnvironment) {
        Intrinsics.checkNotNullParameter(orionEnvironment, "<this>");
        return new MAServicesEnvironment() { // from class: com.disney.wdpro.ma.orion.services.environment.OrionEnvironmentKt.toMAServiceEnvironment.1
            public String getMAServicesBaseUrl() {
                return orionEnvironment.getOrionVASBaseUrl();
            }
        };
    }

    @NotNull
    public static final MAServicesEnvironment toMATipBoardServiceEnvironment(@NotNull final OrionEnvironment orionEnvironment) {
        Intrinsics.checkNotNullParameter(orionEnvironment, "<this>");
        return new MAServicesEnvironment() { // from class: com.disney.wdpro.ma.orion.services.environment.OrionEnvironmentKt.toMATipBoardServiceEnvironment.1
            public String getMAServicesBaseUrl() {
                return orionEnvironment.getOrionVASTipBoardBaseUrl();
            }
        };
    }
}
