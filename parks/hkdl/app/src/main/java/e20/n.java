package e20;

import android.content.Context;
import android.content.Intent;
import bp.x;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.google.gson.JsonSyntaxException;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import y80.a0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(¨\u0006)"}, d2 = {"Le20/n;", "Ly80/a0;", "Lqm/j;", "analyticsHelper", "Lqm/n;", "crashHelper", "Lo20/j;", "networkSpeedMonitor", "Landroid/content/Context;", "context", "<init>", "(Lqm/j;Lqm/n;Lo20/j;Landroid/content/Context;)V", "Landroid/content/Intent;", "intent", "Ly80/b;", "e", "(Landroid/content/Intent;)Ly80/b;", "", "f", "()Z", "enable", "", "a", "(Z)V", "", "trackAction", "", "analyticsContext", "b", "(Ljava/lang/String;Ljava/util/Map;)V", "trackState", "simpleName", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "c", "()V", "g", "Lqm/j;", "Lqm/n;", "Lo20/j;", "Landroid/content/Context;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class n implements a0 {
    private final qm.j analyticsHelper;
    private final Context context;
    private final qm.n crashHelper;
    private final o20.j networkSpeedMonitor;

    @Inject
    public n(qm.j jVar, qm.n nVar, o20.j jVar2, Context context) {
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(jVar2, "networkSpeedMonitor");
        Intrinsics.checkNotNullParameter(context, "context");
        this.analyticsHelper = jVar;
        this.crashHelper = nVar;
        this.networkSpeedMonitor = jVar2;
        this.context = context;
    }

    public void a(boolean enable) {
        x.n(this.context, "PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY", enable);
    }

    public void b(String trackAction, Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        this.analyticsHelper.b(trackAction, analyticsContext);
    }

    public void c() {
        this.networkSpeedMonitor.i(o20.d.VIDEO);
    }

    public void d(String trackState, String simpleName, Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackState, "trackState");
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        this.analyticsHelper.d(trackState, simpleName, analyticsContext);
    }

    public y80.b e(Intent intent) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object objA = null;
        if (intent.getBooleanExtra("is_deep_link_flag", false) || intent.hasExtra("actionContentKey")) {
            s60.b serializableExtra = intent.getSerializableExtra("push_notification_data");
            s60.b bVar = serializableExtra instanceof s60.b ? serializableExtra : null;
            if (bVar == null || (stringExtra = bVar.d()) == null) {
                stringExtra = intent.getStringExtra("actionContentKey");
            }
            if (stringExtra != null) {
                try {
                    objA = v80.q.a(stringExtra, y80.b.class);
                } catch (JsonSyntaxException e) {
                    e.getMessage();
                    this.crashHelper.recordHandledException(e);
                }
            }
        }
        return (y80.b) objA;
    }

    public boolean f() {
        return x.c(this.context, "PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY", false);
    }

    public void g() {
        this.networkSpeedMonitor.j();
    }
}
