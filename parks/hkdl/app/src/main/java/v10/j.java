package v10;

import com.adobe.marketing.mobile.Assurance;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lv10/j;", "Lv10/i;", "Ly20/u;", "parkLibSecretConfig", "<init>", "(Ly20/u;)V", "Lcom/disney/wdpro/commons/deeplink/i;", "deepLinkData", "", "a", "(Lcom/disney/wdpro/commons/deeplink/i;)Z", "Ly20/u;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class j implements i {
    private final y20.u parkLibSecretConfig;

    @Inject
    public j(y20.u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        this.parkLibSecretConfig = uVar;
    }

    @Override // v10.i
    public boolean a(com.disney.wdpro.commons.deeplink.i deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!this.parkLibSecretConfig.getAdobeAssuranceEnabled() || deepLinkData.b().getQueryParameter("adb_validation_sessionid") == null) {
            return false;
        }
        Assurance.b(deepLinkData.b().toString());
        return true;
    }
}
