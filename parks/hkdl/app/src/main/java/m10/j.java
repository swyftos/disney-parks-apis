package m10;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.mediareadiness.MediaReadinessConstants;
import com.disney.wdpro.support.dashboard.Constraints;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*R \u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lm10/j;", "Lm10/i;", "Landroid/content/Context;", "context", "Lm10/k;", "sources", "Luo/a;", "localeMgr", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/k;", "mapConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authMgr", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lbp/e;", "commonsLocationUtils", "<init>", "(Landroid/content/Context;Lm10/k;Luo/a;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/commons/k;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lkotlinx/coroutines/l0;Lbp/e;)V", "", "isFromBackground", "", "b", "(Z)V", "c", "()V", "a", "isOnProperty", "()Z", "Landroid/content/Context;", "Lm10/k;", "getSources", "()Lm10/k;", "Luo/a;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/k;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lkotlinx/coroutines/l0;", "Lbp/e;", "Landroidx/lifecycle/m0;", "Lm10/p0;", MediaReadinessConstants.LOAD_STATE_METHOD, "Landroidx/lifecycle/m0;", "d", "()Landroidx/lifecycle/m0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class j implements i {
    private final AuthenticationManager authMgr;
    private final bp.e commonsLocationUtils;
    private final Context context;
    private final kotlinx.coroutines.l0 ioDispatcher;
    private final LiveConfigurations liveConfigurations;
    private final androidx.lifecycle.m0<p0> loadState;
    private final uo.a localeMgr;
    private final com.disney.wdpro.commons.monitor.l locationMonitor;
    private final com.disney.wdpro.commons.k mapConfiguration;
    private final k sources;

    public j(Context context, k kVar, uo.a aVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar2, AuthenticationManager authenticationManager, LiveConfigurations liveConfigurations, kotlinx.coroutines.l0 l0Var, bp.e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "sources");
        Intrinsics.checkNotNullParameter(aVar, "localeMgr");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(kVar2, "mapConfiguration");
        Intrinsics.checkNotNullParameter(authenticationManager, "authMgr");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(eVar, "commonsLocationUtils");
        this.context = context;
        this.sources = kVar;
        this.localeMgr = aVar;
        this.locationMonitor = lVar;
        this.mapConfiguration = kVar2;
        this.authMgr = authenticationManager;
        this.liveConfigurations = liveConfigurations;
        this.ioDispatcher = l0Var;
        this.commonsLocationUtils = eVar;
        this.loadState = kVar.d();
    }

    @Override // m10.i
    public void a() {
        this.sources.b();
    }

    @Override // m10.i
    public void b(boolean isFromBackground) {
        k kVar = this.sources;
        Constraints.Builder builderIsAuthenticated = new Constraints.Builder().isAuthenticated(this.authMgr.isUserAuthenticated());
        Locale locale = (Locale) this.localeMgr.locale().getValue();
        if (locale == null) {
            locale = Locale.US;
        }
        Intrinsics.checkNotNull(locale);
        kVar.a(builderIsAuthenticated.withLocale(locale).onProperty(isOnProperty()).isFromBackground(isFromBackground).build());
    }

    @Override // m10.i
    public void c() {
        this.sources.c();
    }

    @Override // m10.i
    public androidx.lifecycle.m0<p0> d() {
        return this.loadState;
    }

    @Override // m10.i
    public boolean isOnProperty() {
        bp.e eVar = this.commonsLocationUtils;
        Boolean boolIsOnPropertyByDefault = this.liveConfigurations.isOnPropertyByDefault();
        return eVar.a(boolIsOnPropertyByDefault != null ? boolIsOnPropertyByDefault.booleanValue() : true, true);
    }
}
