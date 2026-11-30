package com.newrelic.agent.android.instrumentation;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.container.NalUnitUtil;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.sessionReplay.SessionReplay;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeNavigationInstrumentation.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/newrelic/agent/android/instrumentation/MeasureNavigationObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "navController", "Landroidx/navigation/NavController;", "(Landroidx/navigation/NavController;)V", "destinationChangedListener", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "dispose", "", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
final class MeasureNavigationObserver implements LifecycleEventObserver {
    private final NavController.OnDestinationChangedListener destinationChangedListener;
    private final NavController navController;

    public MeasureNavigationObserver(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.navController = navController;
        this.destinationChangedListener = new NavController.OnDestinationChangedListener() { // from class: com.newrelic.agent.android.instrumentation.MeasureNavigationObserver$destinationChangedListener$1
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void onDestinationChanged(NavController navController2, NavDestination navDestination, Bundle bundle) {
                String route;
                Intrinsics.checkNotNullParameter(navController2, "controller");
                Intrinsics.checkNotNullParameter(navDestination, "<anonymous parameter 1>");
                NavDestination currentDestination = navController2.getCurrentDestination();
                if (currentDestination == null || (route = currentDestination.getRoute()) == null) {
                    return;
                }
                SessionReplay.setTakeFullSnapshot(true);
                AnalyticsControllerImpl.getInstance().recordBreadcrumb("screen_name: " + route, MapsKt.mapOf(TuplesKt.to("event_type", "navigation")));
            }
        };
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            this.navController.addOnDestinationChangedListener(this.destinationChangedListener);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            this.navController.removeOnDestinationChangedListener(this.destinationChangedListener);
        }
    }

    public final void dispose() {
        this.navController.removeOnDestinationChangedListener(this.destinationChangedListener);
    }
}
