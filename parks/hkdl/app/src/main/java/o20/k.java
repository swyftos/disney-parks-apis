package o20;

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

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
public class k {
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
            k.this.bannerIsVisible = false;
        }

        public void onErrorBannerRetry(String str) {
        }
    }

    @Inject
    public k(Bus bus, v vVar, com.disney.wdpro.commons.monitor.a aVar, Set<Class<? extends com.disney.wdpro.commons.d>> set) {
        this.reachabilityMonitor = vVar;
        this.bus = bus;
        this.reachabilityTracker = aVar;
        this.excludedClassSet = set;
    }

    private boolean d(int i) {
        return (this.reachabilityMonitor.s() == null || this.reachabilityMonitor.s().b() || this.bannerIsVisible || i != 1) ? false : true;
    }

    private void e(Activity activity) {
        com.disney.wdpro.commons.d dVar = activity instanceof com.disney.wdpro.commons.d ? (com.disney.wdpro.commons.d) activity : null;
        if ((dVar == null || dVar.displayNetworkErrorBanners()) && activity != null && (activity instanceof r)) {
            com.disney.wdpro.support.dialog.c.i((r) activity).c(new a()).t(com.disney.wdpro.support.dialog.c.a.WARNING).f().v();
            this.bannerIsVisible = true;
        }
    }

    public void b(Activity activity, int i) {
        if (d(i)) {
            e(this.currentActivity);
        }
        if (this.isTracking.getAndSet(true)) {
            return;
        }
        this.currentActivity = activity;
        if (this.excludedClassSet.contains(activity.getClass())) {
            return;
        }
        this.reachabilityTracker.g();
        this.bus.register(this);
    }

    public void c() {
        if (!this.isTracking.getAndSet(false) || this.excludedClassSet.contains(this.currentActivity.getClass())) {
            return;
        }
        this.reachabilityTracker.h();
        this.bus.unregister(this);
    }

    public void f(boolean z) {
        this.reachabilityTracker.i(z);
    }

    @Subscribe
    public void onNetworkReachabilityEvent(v.c cVar) {
        if (!cVar.b() && !this.bannerIsVisible) {
            e(this.currentActivity);
        } else if (cVar.b() && this.bannerIsVisible) {
            com.disney.wdpro.support.dialog.c.e();
        }
    }
}
