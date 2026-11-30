package pv;

import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019¨\u0006\u001a"}, d2 = {"Lpv/h;", "Lcom/disney/wdpro/park/analytics/q;", "Lcom/disney/wdpro/park/analytics/n;", "feedbackHandler", "Lcom/disney/wdpro/park/analytics/l;", "feedbackConfig", "La30/a;", "apptentiveSignInHandler", "Lbl0/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lrv/b;", "brazeCustomEvents", "<init>", "(Lcom/disney/wdpro/park/analytics/n;Lcom/disney/wdpro/park/analytics/l;La30/a;Lbl0/a;Lcom/disney/wdpro/commons/monitor/l;Lrv/b;)V", "", LightboxActivity.ACTION_NAME_EXTRA, "", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "a", "(Ljava/lang/String;Ljava/util/Map;)V", "Lrv/b;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h extends com.disney.wdpro.park.analytics.q {
    private final rv.b brazeCustomEvents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public h(com.disney.wdpro.park.analytics.n nVar, com.disney.wdpro.park.analytics.l lVar, a30.a aVar, bl0.a<AuthenticationManager> aVar2, com.disney.wdpro.commons.monitor.l lVar2, rv.b bVar) {
        super(nVar, lVar, aVar, aVar2, lVar2);
        Intrinsics.checkNotNullParameter(nVar, "feedbackHandler");
        Intrinsics.checkNotNullParameter(lVar, "feedbackConfig");
        Intrinsics.checkNotNullParameter(aVar, "apptentiveSignInHandler");
        Intrinsics.checkNotNullParameter(aVar2, "authenticationManager");
        Intrinsics.checkNotNullParameter(lVar2, "locationMonitor");
        Intrinsics.checkNotNullParameter(bVar, "brazeCustomEvents");
        this.brazeCustomEvents = bVar;
    }

    public void a(String actionName, Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(actionName, LightboxActivity.ACTION_NAME_EXTRA);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.a(actionName, context);
        this.brazeCustomEvents.c(actionName, context);
    }
}
