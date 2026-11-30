package f00;

import android.app.Activity;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R$\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lf00/b0;", "", "Lf00/i;", "windowController", "Lkotlin/Function0;", "Landroid/app/Activity;", "activityProvider", "<init>", "(Lf00/i;Lkotlin/jvm/functions/Function0;)V", "", "c", "()V", "b", "d", "a", "Lf00/i;", "Lkotlin/jvm/functions/Function0;", "", "value", "pickupSurfaceVisible", "Z", "getPickupSurfaceVisible", "()Z", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b0 {
    private final Function0<Activity> activityProvider;
    private boolean pickupSurfaceVisible;
    private final i windowController;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(i iVar, Function0<? extends Activity> function0) {
        Intrinsics.checkNotNullParameter(iVar, "windowController");
        Intrinsics.checkNotNullParameter(function0, "activityProvider");
        this.windowController = iVar;
        this.activityProvider = function0;
    }

    public final void a() {
        if (this.pickupSurfaceVisible) {
            this.windowController.a((Activity) this.activityProvider.invoke());
            this.pickupSurfaceVisible = false;
        }
    }

    public final void b() {
        if (this.pickupSurfaceVisible) {
            this.windowController.a((Activity) this.activityProvider.invoke());
        }
    }

    public final void c() {
        this.pickupSurfaceVisible = true;
        this.windowController.b((Activity) this.activityProvider.invoke());
    }

    public final void d() {
        if (this.pickupSurfaceVisible) {
            this.windowController.b((Activity) this.activityProvider.invoke());
        }
    }
}
