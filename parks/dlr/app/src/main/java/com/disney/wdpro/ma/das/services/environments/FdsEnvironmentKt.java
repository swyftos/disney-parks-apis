package com.disney.wdpro.ma.das.services.environments;

import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toMAServiceEnvironment", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "Lcom/disney/wdpro/ma/das/services/environments/FdsEnvironment;", "ma-das-services_release"}, k = BERTags.INTEGER, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class FdsEnvironmentKt {
    @NotNull
    public static final MAServicesEnvironment toMAServiceEnvironment(@NotNull final FdsEnvironment fdsEnvironment) {
        Intrinsics.checkNotNullParameter(fdsEnvironment, "<this>");
        return new MAServicesEnvironment() { // from class: com.disney.wdpro.ma.das.services.environments.FdsEnvironmentKt.toMAServiceEnvironment.1
            public String getMAServicesBaseUrl() {
                return fdsEnvironment.getFdsVasBaseUrl();
            }
        };
    }
}
