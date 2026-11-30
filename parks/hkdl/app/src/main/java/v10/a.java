package v10;

import android.app.Application;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lv10/a;", "Lv10/w;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lv10/h;", "branchIoEnvironment", "Ly20/u;", "parkLibSecretConfig", "<init>", "(Lcom/disney/wdpro/commons/n;Lv10/h;Ly20/u;)V", "Landroid/app/Application;", "application", "", "a", "(Landroid/app/Application;)V", "Lcom/disney/wdpro/commons/n;", "Lv10/h;", "Ly20/u;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a implements w {
    private final h branchIoEnvironment;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final y20.u parkLibSecretConfig;

    @Inject
    public a(com.disney.wdpro.commons.n nVar, h hVar, y20.u uVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(hVar, "branchIoEnvironment");
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        this.parkAppConfiguration = nVar;
        this.branchIoEnvironment = hVar;
        this.parkLibSecretConfig = uVar;
    }

    @Override // v10.w
    public void a(Application application) {
        String strD;
        Intrinsics.checkNotNullParameter(application, "application");
        if (!this.parkAppConfiguration.j()) {
            ql0.c.u();
        }
        if (this.parkLibSecretConfig.getBranchIoTestEnabled()) {
            ql0.c.w();
            strD = this.branchIoEnvironment.j();
        } else {
            strD = this.branchIoEnvironment.d();
        }
        if (strD != null) {
            ql0.c.G(application, strD);
        }
    }
}
