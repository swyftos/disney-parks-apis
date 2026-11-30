package com.disney.wdpro.hawkeye.services.environment;

import com.disney.wdpro.ma.services.environment.MAServicesEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/services/environment/a;", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "a", "(Lcom/disney/wdpro/hawkeye/services/environment/a;)Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", "hawkeye-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/hawkeye/services/environment/b$a", "Lcom/disney/wdpro/ma/services/environment/MAServicesEnvironment;", StringUtils.EMPTY, "getMAServicesBaseUrl", "()Ljava/lang/String;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements MAServicesEnvironment {
        final /* synthetic */ com.disney.wdpro.hawkeye.services.environment.a $this_toMAServicesEnvironment;

        a(com.disney.wdpro.hawkeye.services.environment.a aVar) {
            this.$this_toMAServicesEnvironment = aVar;
        }

        public String getMAServicesBaseUrl() {
            return this.$this_toMAServicesEnvironment.getHawkeyeVasBaseUrl();
        }
    }

    @NotNull
    public static final MAServicesEnvironment a(@NotNull com.disney.wdpro.hawkeye.services.environment.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new a(aVar);
    }
}
