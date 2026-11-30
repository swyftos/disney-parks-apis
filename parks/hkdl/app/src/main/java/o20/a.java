package o20;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.analytics.AnalyticsUserSettings;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo20/a;", "", "<init>", "()V", "Lcom/disney/wdpro/park/analytics/b;", "analyticsUserSettings", "Lcom/disney/wdpro/park/analytics/b;", "a", "()Lcom/disney/wdpro/park/analytics/b;", "b", "(Lcom/disney/wdpro/park/analytics/b;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a {
    private AnalyticsUserSettings analyticsUserSettings;

    @Inject
    public a() {
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnalyticsUserSettings getAnalyticsUserSettings() {
        return this.analyticsUserSettings;
    }

    public final void b(AnalyticsUserSettings analyticsUserSettings) {
        this.analyticsUserSettings = analyticsUserSettings;
    }
}
