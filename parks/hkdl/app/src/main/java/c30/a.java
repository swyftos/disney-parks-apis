package c30;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x10.CustomHeader;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lc30/a;", "Landroidx/lifecycle/r1;", "Ly20/u;", "parkLibSecretConfig", "<init>", "(Ly20/u;)V", "", "Lx10/a;", "customCustomHeaders", "", "H", "(Ljava/util/List;)V", "F", "()Ljava/util/List;", "Ly20/u;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/park/activities/c$b;", "navigationLiveData", "Landroidx/lifecycle/r0;", "G", "()Landroidx/lifecycle/r0;", "setNavigationLiveData", "(Landroidx/lifecycle/r0;)V", "Lcom/disney/wdpro/park/activities/c$a;", "addCustomHeaderLiveData", "E", "setAddCustomHeaderLiveData", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a extends r1 {
    private r0<com.disney.wdpro.park.activities.c.a> addCustomHeaderLiveData;
    private r0<com.disney.wdpro.park.activities.c.b> navigationLiveData;
    private final u parkLibSecretConfig;

    public a(u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        this.parkLibSecretConfig = uVar;
        this.navigationLiveData = new r0<>(com.disney.wdpro.park.activities.c.b.a.INSTANCE);
        this.addCustomHeaderLiveData = new r0<>(com.disney.wdpro.park.activities.c.a.C0020a.INSTANCE);
    }

    public final r0<com.disney.wdpro.park.activities.c.a> E() {
        return this.addCustomHeaderLiveData;
    }

    public final List<CustomHeader> F() {
        return this.parkLibSecretConfig.F();
    }

    public final r0<com.disney.wdpro.park.activities.c.b> G() {
        return this.navigationLiveData;
    }

    public final void H(List<CustomHeader> customCustomHeaders) {
        Intrinsics.checkNotNullParameter(customCustomHeaders, "customCustomHeaders");
        this.parkLibSecretConfig.h0(customCustomHeaders);
    }
}
