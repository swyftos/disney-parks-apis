package com.disney.wdpro.park.deeplink;

import com.adobe.marketing.mobile.Assurance;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/park/deeplink/j;", "Lcom/disney/wdpro/park/deeplink/i;", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "<init>", "(Lcom/disney/wdpro/park/settings/u;)V", "Lcom/disney/wdpro/commons/deeplink/i;", "deepLinkData", "", "a", "(Lcom/disney/wdpro/commons/deeplink/i;)Z", "Lcom/disney/wdpro/park/settings/u;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements i {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.settings.u parkLibSecretConfig;

    @Inject
    public j(@NotNull com.disney.wdpro.park.settings.u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        this.parkLibSecretConfig = uVar;
    }

    @Override // com.disney.wdpro.park.deeplink.i
    public boolean a(@NotNull com.disney.wdpro.commons.deeplink.i deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!this.parkLibSecretConfig.getAdobeAssuranceEnabled() || deepLinkData.b().getQueryParameter("adb_validation_sessionid") == null) {
            return false;
        }
        Assurance.b(deepLinkData.b().toString());
        return true;
    }
}
