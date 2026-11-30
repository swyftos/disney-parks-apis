package com.disney.wdpro.park.monitor;

import android.app.Activity;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
public class n {
    private boolean bannerIsVisible;
    private final Bus bus;
    private Activity currentActivity;
    private final Set<Class<? extends com.disney.wdpro.commons.d>> excludedClassSet;
    private final AtomicBoolean isTracking = new AtomicBoolean(false);
    private final v reachabilityMonitor;
    private final com.disney.wdpro.commons.monitor.a reachabilityTracker;

    class a implements ErrorBannerFragment.d {
        a() {
        }

        public void onErrorBannerDismiss(String str) {
            n.this.bannerIsVisible = false;
        }

        public void onErrorBannerRetry(String str) {
        }
    }

    @Inject
    public n(Bus bus, v vVar, com.disney.wdpro.commons.monitor.a aVar, Set<Class<? extends com.disney.wdpro.commons.d>> set) {
        this.reachabilityMonitor = vVar;
        this.bus = bus;
        this.reachabilityTracker = aVar;
        this.excludedClassSet = set;
    }

    private boolean e(int i) {
        return (this.reachabilityMonitor.s() == null || this.reachabilityMonitor.s().b() || this.bannerIsVisible || i != 1) ? false : true;
    }

    private void f(Activity activity) {
        com.disney.wdpro.commons.d dVar = activity instanceof com.disney.wdpro.commons.d ? (com.disney.wdpro.commons.d) activity : null;
        if ((dVar == null || dVar.displayNetworkErrorBanners()) && activity != null && (activity instanceof r)) {
            com.disney.wdpro.support.dialog.c.j((r) activity).c(new a()).w(com.disney.wdpro.support.dialog.c.a.WARNING).g().y();
            this.bannerIsVisible = true;
        }
    }

    public void b(Activity activity, int i) {
        if (e(i)) {
            f(this.currentActivity);
        }
        if (this.isTracking.getAndSet(true)) {
            return;
        }
        this.currentActivity = activity;
        if (this.excludedClassSet.contains(activity.getClass())) {
            return;
        }
        this.reachabilityTracker.h();
        this.bus.register(this);
    }

    @Subscribe
    public void c(v.c cVar) {
        if (!cVar.b() && !this.bannerIsVisible) {
            f(this.currentActivity);
        } else if (cVar.b() && this.bannerIsVisible) {
            com.disney.wdpro.support.dialog.c.e();
        }
    }

    public void d() {
        if (!this.isTracking.getAndSet(false) || this.excludedClassSet.contains(this.currentActivity.getClass())) {
            return;
        }
        this.reachabilityTracker.i();
        this.bus.unregister(this);
    }

    public void g(boolean z) {
        this.reachabilityTracker.j(z);
    }
}
