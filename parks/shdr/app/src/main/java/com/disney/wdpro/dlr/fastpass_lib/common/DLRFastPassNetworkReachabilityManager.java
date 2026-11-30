package com.disney.wdpro.dlr.fastpass_lib.common;

import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassNetworkReachabilityManager {
    private static final int BANNER_ANIMATION_DELAY_MILLIS = 500;
    private static final String INTERNET_CONNECTION_BANNER_TAG = "NO_INTERNET_CONNECTION";
    private AppCompatActivity activity;
    private MulanBannerFragment banner;
    private ReachabilityMonitor monitor;

    public DLRFastPassNetworkReachabilityManager(Bus bus, ReachabilityMonitor reachabilityMonitor) {
        this.monitor = reachabilityMonitor;
        bus.register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doNetworkBanner() {
        try {
            AppCompatActivity appCompatActivity = this.activity;
            if (appCompatActivity != null) {
                MulanBanner.Builder builderCancelable = MulanBanner.fromNetworkError(appCompatActivity).cancelable();
                builderCancelable.show();
                this.banner = builderCancelable.build();
            }
        } catch (IllegalStateException e) {
            e.toString();
        }
    }

    private void hideNetworkBanner() {
        this.banner.dismissAllowingStateLoss();
    }

    private boolean isNetworkBannerVisible() {
        Fragment fragmentFindFragmentByTag;
        AppCompatActivity appCompatActivity = this.activity;
        return (appCompatActivity == null || (fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag(INTERNET_CONNECTION_BANNER_TAG)) == null || !fragmentFindFragmentByTag.isVisible()) ? false : true;
    }

    private void showNetworkBanner(ReachabilityMonitor.NetworkReachabilityEvent networkReachabilityEvent) {
        if (this.activity == null || networkReachabilityEvent == null || networkReachabilityEvent.isReachable() || isNetworkBannerVisible()) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.DLRFastPassNetworkReachabilityManager.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DLRFastPassNetworkReachabilityManager.this.doNetworkBanner();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 500L);
    }

    public boolean hasConnection() {
        ReachabilityMonitor reachabilityMonitor = this.monitor;
        if (reachabilityMonitor == null || this.activity == null) {
            return false;
        }
        return reachabilityMonitor.getPreviousEvent() == null || this.monitor.getPreviousEvent().isReachable();
    }

    public void setActivity(AppCompatActivity appCompatActivity) {
        this.activity = appCompatActivity;
    }

    public void showNetworkBanner() {
        if (this.activity == null || isNetworkBannerVisible()) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.DLRFastPassNetworkReachabilityManager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DLRFastPassNetworkReachabilityManager.this.doNetworkBanner();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 500L);
    }
}
