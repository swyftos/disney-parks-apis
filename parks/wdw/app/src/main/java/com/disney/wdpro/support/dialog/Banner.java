package com.disney.wdpro.support.dialog;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.monitor.v;
import com.google.common.collect.q1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes12.dex */
public class Banner {
    private static final long NEW_BANNER_DELAY = 500;
    private static WeakReference<p> currentBannerReference;
    private static final Random random = new Random();

    public enum a {
        MESSAGE("message"),
        WARNING("warning"),
        ERROR("error"),
        IF_APPLICABLE("if applicable");

        private final String name;

        a(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public static class b {
        private static final int AUTO_DISMISS_DEFAULT_DELAY_TIME = 3000;
        private r activity;
        private boolean autoDismissEnabled;
        private a bannerType;
        private c hierarchy;
        private List<p.d> listeners;
        private CharSequence message;
        private String tag;
        private String title;
        private boolean isTransactional = false;
        private boolean isCancelable = false;
        private boolean withRetry = false;
        private boolean modal = false;
        private boolean withNetworkError = false;
        private boolean disableAutoLink = false;
        private int autoDismissDelayTime = 3000;

        class a implements p.d {
            a() {
            }

            @Override // com.disney.wdpro.support.dialog.p.d
            public void onErrorBannerDismiss(String str) {
                Banner.clearBanner(str);
            }

            @Override // com.disney.wdpro.support.dialog.p.d
            public void onErrorBannerRetry(String str) {
                Banner.clearBanner(str);
            }
        }

        public b(String str, String str2, r rVar) {
            this.message = str == null ? "" : str;
            ArrayList arrayListI = q1.i();
            this.listeners = arrayListI;
            arrayListI.add(new a());
            this.activity = rVar;
            this.tag = str2;
            this.hierarchy = c.SERVICE_ERROR;
        }

        public b A() {
            this.withNetworkError = true;
            return this;
        }

        public b B() {
            this.withRetry = true;
            this.hierarchy = c.SERVICE_ERROR_RETRY;
            return this;
        }

        public b C(String str) {
            this.title = str;
            return this;
        }

        public b c(p.d dVar) {
            this.listeners.add(dVar);
            return this;
        }

        public b d() {
            this.autoDismissEnabled = true;
            return this;
        }

        public b e(int i) {
            this.autoDismissEnabled = true;
            this.autoDismissDelayTime = i;
            return this;
        }

        public p f() {
            return p.w0(this);
        }

        public b g() {
            this.isCancelable = true;
            return this;
        }

        public b h() {
            this.disableAutoLink = true;
            return this;
        }

        public int i() {
            return this.autoDismissDelayTime;
        }

        public a j() {
            return this.bannerType;
        }

        public c k() {
            return this.hierarchy;
        }

        public List<p.d> l() {
            return this.listeners;
        }

        public CharSequence m() {
            return this.message;
        }

        public String n() {
            return this.title;
        }

        public boolean o() {
            return this.autoDismissEnabled;
        }

        public boolean p() {
            return this.isCancelable;
        }

        public boolean q() {
            return this.disableAutoLink;
        }

        public boolean r() {
            return this.modal;
        }

        public boolean s() {
            return this.isTransactional;
        }

        public boolean t() {
            return this.withNetworkError;
        }

        public boolean u() {
            return this.withRetry;
        }

        public b v() {
            this.modal = true;
            return this;
        }

        public b w(a aVar) {
            this.bannerType = aVar;
            return this;
        }

        public b x(c cVar) {
            this.hierarchy = cVar;
            return this;
        }

        public void y() {
            r rVar = this.activity;
            if (rVar == null) {
                throw new IllegalArgumentException("Activity is null. Use build() with Aligator instead, or provide an activity.");
            }
            Banner.showBanner(this, rVar.getSupportFragmentManager(), this.tag);
        }

        public b z() {
            this.isTransactional = true;
            this.hierarchy = c.TRANSACTIONAL;
            return this;
        }
    }

    public enum c {
        LEGACY_ALERT,
        PROMOTIONAL_ALERT,
        POSITIVE_ALERT,
        VALIDATION_ALERT,
        NETWORK_ERROR,
        SERVICE_ERROR,
        SERVICE_ERROR_RETRY,
        TRANSACTIONAL
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearBanner(String str) {
        p currentBanner = getCurrentBanner();
        if (currentBanner == null || !com.google.common.base.o.a(str, currentBanner.getTag())) {
            return;
        }
        currentBannerReference = new WeakReference<>(null);
    }

    public static void dismissCurrentBanner() {
        p currentBanner = getCurrentBanner();
        if (currentBanner != null && currentBanner.isAdded() && currentBanner.isResumed()) {
            currentBanner.dismissAllowingStateLoss();
        }
    }

    public static void dismissCurrentBannerSilently() {
        p currentBanner = getCurrentBanner();
        if (currentBanner != null && currentBanner.isAdded() && currentBanner.isResumed()) {
            currentBanner.t0();
            currentBannerReference = new WeakReference<>(null);
        }
    }

    public static b from(String str, String str2, r rVar) {
        return new b(str, str2, rVar);
    }

    public static b fromNetworkError(r rVar) {
        return from(com.disney.wdpro.commons.utils.m.a(rVar.getString(h80.l.common_no_internet_connection)), rVar).x(c.NETWORK_ERROR).w(a.ERROR);
    }

    private static p getCurrentBanner() {
        WeakReference<p> weakReference = currentBannerReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private static boolean isNetworkError(r rVar) {
        v reachabilityMonitor = rVar.getApplication().A().getReachabilityMonitor();
        return (reachabilityMonitor.s() == null || reachabilityMonitor.s().b()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showAllowingStateLoss(b bVar, FragmentManager fragmentManager, String str) {
        currentBannerReference = new WeakReference<>(bVar.f());
        p currentBanner = getCurrentBanner();
        if (currentBanner == null || currentBanner.E0(fragmentManager, str)) {
            return;
        }
        clearBanner(str);
    }

    public static void showBanner(final b bVar, final FragmentManager fragmentManager, final String str) {
        if (c.SERVICE_ERROR.equals(bVar.hierarchy) && bVar.t() && isNetworkError(bVar.activity)) {
            bVar = fromNetworkError(bVar.activity);
        }
        p currentBanner = getCurrentBanner();
        if (currentBanner == null || (!currentBanner.v0().equals(bVar.hierarchy) && bVar.hierarchy.ordinal() > currentBanner.v0().ordinal())) {
            dismissCurrentBanner();
            if (currentBanner != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        Banner.showAllowingStateLoss(bVar, fragmentManager, str);
                    }
                }, NEW_BANNER_DELAY);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.support.dialog.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        Banner.showAllowingStateLoss(bVar, fragmentManager, str);
                    }
                });
            }
        }
    }

    public static b from(String str, r rVar) {
        return new b(str, Banner.class.getName() + random.nextInt(), rVar);
    }

    public static b from(String str, String str2) {
        return from(str, str2, null);
    }
}
