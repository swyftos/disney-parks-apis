package com.disney.wdpro.ma.orion.services.tipboard.environment;

import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toMATipBoardServiceEnvironment", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "Lcom/disney/wdpro/ma/orion/services/tipboard/environment/OrionTipBoardEnvironment;", "orion-tipboard-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardEnvironmentKt {
    @NotNull
    public static final MAServicesEnvironment toMATipBoardServiceEnvironment(@NotNull final OrionTipBoardEnvironment orionTipBoardEnvironment) {
        Intrinsics.checkNotNullParameter(orionTipBoardEnvironment, "<this>");
        return new MAServicesEnvironment() { // from class: com.disney.wdpro.ma.orion.services.tipboard.environment.OrionTipBoardEnvironmentKt.toMATipBoardServiceEnvironment.1
            public String getMAServicesBaseUrl() {
                return orionTipBoardEnvironment.getOrionVASTipBoardBaseUrl();
            }
        };
    }
}
