package com.disney.wdpro.park.dashboard;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.dashboard.Constraints;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010*R \u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/park/dashboard/j;", "Lcom/disney/wdpro/park/dashboard/i;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/dashboard/k;", "sources", "Lan/a;", "localeMgr", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/k;", "mapConfiguration", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authMgr", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lcom/disney/wdpro/commons/utils/e;", "commonsLocationUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/dashboard/k;Lan/a;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/commons/k;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/commons/utils/e;)V", "", "isFromBackground", "", "b", "(Z)V", "c", "()V", "a", "isOnProperty", "()Z", "Landroid/content/Context;", "Lcom/disney/wdpro/park/dashboard/k;", "getSources", "()Lcom/disney/wdpro/park/dashboard/k;", "Lan/a;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/k;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/commons/utils/e;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/park/dashboard/p0;", "loadState", "Landroidx/lifecycle/m0;", "d", "()Landroidx/lifecycle/m0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements i {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authMgr;

    @NotNull
    private final com.disney.wdpro.commons.utils.e commonsLocationUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final kotlinx.coroutines.l0 ioDispatcher;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final androidx.lifecycle.m0<p0> loadState;

    @NotNull
    private final an.a localeMgr;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @NotNull
    private final com.disney.wdpro.commons.k mapConfiguration;

    @NotNull
    private final k sources;

    public j(@NotNull Context context, @NotNull k kVar, @NotNull an.a aVar, @NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull com.disney.wdpro.commons.k kVar2, @NotNull AuthenticationManager authenticationManager, @NotNull LiveConfigurations liveConfigurations, @NotNull kotlinx.coroutines.l0 l0Var, @NotNull com.disney.wdpro.commons.utils.e eVar) {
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

    @Override // com.disney.wdpro.park.dashboard.i
    public void a() {
        this.sources.b();
    }

    @Override // com.disney.wdpro.park.dashboard.i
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

    @Override // com.disney.wdpro.park.dashboard.i
    public void c() {
        this.sources.c();
    }

    @Override // com.disney.wdpro.park.dashboard.i
    @NotNull
    public androidx.lifecycle.m0<p0> d() {
        return this.loadState;
    }

    @Override // com.disney.wdpro.park.dashboard.i
    public boolean isOnProperty() {
        com.disney.wdpro.commons.utils.e eVar = this.commonsLocationUtils;
        Boolean boolIsOnPropertyByDefault = this.liveConfigurations.isOnPropertyByDefault();
        return eVar.a(boolIsOnPropertyByDefault != null ? boolIsOnPropertyByDefault.booleanValue() : true, true);
    }
}
