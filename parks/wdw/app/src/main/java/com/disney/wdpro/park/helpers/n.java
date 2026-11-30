package com.disney.wdpro.park.helpers;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.park.deeplink.b0;
import com.disney.wdpro.park.deeplink.s;
import com.disney.wdpro.support.util.t;
import com.disney.wdpro.support.video.a0;
import com.google.gson.JsonSyntaxException;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/park/helpers/n;", "Lcom/disney/wdpro/support/video/a0;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/park/monitor/j;", "networkSpeedMonitor", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/park/monitor/j;Landroid/content/Context;)V", "Landroid/content/Intent;", "intent", "Lcom/disney/wdpro/support/video/b;", "e", "(Landroid/content/Intent;)Lcom/disney/wdpro/support/video/b;", "", "f", "()Z", "enable", "", "a", "(Z)V", "", "trackAction", "", "analyticsContext", "b", "(Ljava/lang/String;Ljava/util/Map;)V", "trackState", "simpleName", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "c", "()V", "g", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/park/monitor/j;", "Landroid/content/Context;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n implements a0 {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.park.monitor.j networkSpeedMonitor;

    @Inject
    public n(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.park.monitor.j jVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(jVar, "networkSpeedMonitor");
        Intrinsics.checkNotNullParameter(context, "context");
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
        this.networkSpeedMonitor = jVar;
        this.context = context;
    }

    public void a(boolean enable) {
        x.n(this.context, "PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY", enable);
    }

    public void b(@NotNull String trackAction, @NotNull Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        this.analyticsHelper.b(trackAction, analyticsContext);
    }

    public void c() {
        this.networkSpeedMonitor.i(com.disney.wdpro.park.monitor.d.VIDEO);
    }

    public void d(@NotNull String trackState, @NotNull String simpleName, @NotNull Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackState, "trackState");
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        this.analyticsHelper.d(trackState, simpleName, analyticsContext);
    }

    @Nullable
    public com.disney.wdpro.support.video.b e(@NotNull Intent intent) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object objA = null;
        if (intent.getBooleanExtra(b0.IS_DEEP_LINK, false) || intent.hasExtra(s.ACTION_CONTENT_KEY)) {
            com.disney.wdpro.ref_unify_messaging.model.b serializableExtra = intent.getSerializableExtra(b0.PUSH_NOTIFICATION_DATA);
            com.disney.wdpro.ref_unify_messaging.model.b bVar = serializableExtra instanceof com.disney.wdpro.ref_unify_messaging.model.b ? serializableExtra : null;
            if (bVar == null || (stringExtra = bVar.d()) == null) {
                stringExtra = intent.getStringExtra(s.ACTION_CONTENT_KEY);
            }
            if (stringExtra != null) {
                try {
                    objA = t.a(stringExtra, com.disney.wdpro.support.video.b.class);
                } catch (JsonSyntaxException e) {
                    e.getMessage();
                    this.crashHelper.recordHandledException(e);
                }
            }
        }
        return (com.disney.wdpro.support.video.b) objA;
    }

    public boolean f() {
        return x.c(this.context, "PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY", false);
    }

    public void g() {
        this.networkSpeedMonitor.j();
    }
}
