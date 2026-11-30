package p10;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.module.onboarding.ClientCardSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import q80.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lp10/g;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "Lq80/n;", "notificationsSettingsHelper", "<init>", "(Lq80/n;)V", "", "onProperty", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "fetchStatus", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq80/n;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class g implements ClientCardSource {
    public static final int $stable = n.$stable;
    private final n notificationsSettingsHelper;

    @Inject
    public g(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "notificationsSettingsHelper");
        this.notificationsSettingsHelper = nVar;
    }

    public Object fetchStatus(boolean z, Continuation<? super ClientCardSource.EnrollmentStatus> continuation) {
        if (n.Companion.a()) {
            return this.notificationsSettingsHelper.a() == null ? ClientCardSource.EnrollmentStatus.COMPLETED : ClientCardSource.EnrollmentStatus.INCOMPLETE;
        }
        return ClientCardSource.EnrollmentStatus.DISABLED;
    }
}
