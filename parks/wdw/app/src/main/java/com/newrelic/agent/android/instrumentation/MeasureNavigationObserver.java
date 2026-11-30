package com.newrelic.agent.android.instrumentation;

import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.sessionReplay.SessionReplay;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.k1;
import u8.n0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/newrelic/agent/android/instrumentation/MeasureNavigationObserver;", "Landroidx/lifecycle/b0;", "Lu8/n0;", "navController", "<init>", "(Lu8/n0;)V", "Landroidx/lifecycle/e0;", "source", "Landroidx/lifecycle/u$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$a;)V", "dispose", "()V", "Lu8/n0;", "Lu8/n0$c;", "destinationChangedListener", "Lu8/n0$c;", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
final class MeasureNavigationObserver implements b0 {

    @NotNull
    private final n0.c destinationChangedListener;

    @NotNull
    private final n0 navController;

    public MeasureNavigationObserver(@NotNull n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "navController");
        this.navController = n0Var;
        this.destinationChangedListener = new n0.c() { // from class: com.newrelic.agent.android.instrumentation.MeasureNavigationObserver$destinationChangedListener$1
            public final void onDestinationChanged(@NotNull n0 n0Var2, @NotNull k1 k1Var, @Nullable Bundle bundle) {
                String strT;
                Intrinsics.checkNotNullParameter(n0Var2, "controller");
                Intrinsics.checkNotNullParameter(k1Var, "<anonymous parameter 1>");
                k1 k1VarT = n0Var2.t();
                if (k1VarT == null || (strT = k1VarT.t()) == null) {
                    return;
                }
                SessionReplay.setTakeFullSnapshot(true);
                Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("event_type", "navigation"));
                AnalyticsControllerImpl.getInstance().recordBreadcrumb("screen_name: " + strT, mapMapOf);
            }
        };
    }

    public final void dispose() {
        this.navController.Y(this.destinationChangedListener);
    }

    public void onStateChanged(@NotNull e0 source, @NotNull u.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == u.a.ON_RESUME) {
            this.navController.i(this.destinationChangedListener);
        } else if (event == u.a.ON_PAUSE) {
            this.navController.Y(this.destinationChangedListener);
        }
    }
}
