package o10;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.module.onboarding.GuestStage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lo10/h;", "", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "a", "(Lcom/disney/wdpro/support/dashboard/Constraints;)Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface h {
    default GuestStage a(Constraints constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return GuestStage.GENERAL;
    }
}
