package o10;

import android.content.Context;
import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lo10/e;", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "initialize", "()V", "Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatusRequest;", "request", "Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;", "getEnrollmentStatus", "(Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatusRequest;)Lcom/disney/wdpro/mmdp/api/DigitalPass$EnrollmentStatus;", "Landroid/content/Context;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class e implements DigitalPass {
    private Context context;

    @Inject
    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.mmdp.api.DigitalPass
    public DigitalPass.EnrollmentStatus getEnrollmentStatus(DigitalPass.EnrollmentStatusRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return DigitalPass.EnrollmentStatus.DISABLED;
    }

    @Override // com.disney.wdpro.mmdp.api.DigitalPass
    public void initialize() {
    }
}
