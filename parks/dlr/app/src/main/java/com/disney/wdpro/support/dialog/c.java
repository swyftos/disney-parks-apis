package com.disney.wdpro.support.dialog;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.google.common.collect.n1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class c {
    private static final long NEW_BANNER_DELAY = 500;
    private static WeakReference<ErrorBannerFragment> currentBannerReference;
    private static final Random random = new Random();

    public enum a {
        MESSAGE(CBSpecialEventsConstants.MESSAGE),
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
        private EnumC0012c hierarchy;
        private List<ErrorBannerFragment.d> listeners;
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

        class a implements ErrorBannerFragment.d {
            a() {
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerDismiss(String str) {
                c.d(str);
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
            public void onErrorBannerRetry(String str) {
                c.d(str);
            }
        }

        public b(String str, String str2, r rVar) {
            this.message = str == null ? "" : str;
            ArrayList arrayListI = n1.i();
            this.listeners = arrayListI;
            arrayListI.add(new a());
            this.activity = rVar;
            this.tag = str2;
            this.hierarchy = EnumC0012c.SERVICE_ERROR;
        }

        public b A() {
            this.withNetworkError = true;
            return this;
        }

        public b B() {
            this.withRetry = true;
            this.hierarchy = EnumC0012c.SERVICE_ERROR_RETRY;
            return this;
        }

        public b C(String str) {
            this.title = str;
            return this;
        }

        public b c(ErrorBannerFragment.d dVar) {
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

        public ErrorBannerFragment f() {
            return ErrorBannerFragment.getInstance(this);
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

        public EnumC0012c k() {
            return this.hierarchy;
        }

        public List<ErrorBannerFragment.d> l() {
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

        public b x(EnumC0012c enumC0012c) {
            this.hierarchy = enumC0012c;
            return this;
        }

        public void y() {
            r rVar = this.activity;
            if (rVar == null) {
                throw new IllegalArgumentException("Activity is null. Use build() with Aligator instead, or provide an activity.");
            }
            c.n(this, rVar.getSupportFragmentManager(), this.tag);
        }

        public b z() {
            this.isTransactional = true;
            this.hierarchy = EnumC0012c.TRANSACTIONAL;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.dialog.c$c, reason: collision with other inner class name */
    public enum EnumC0012c {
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
    public static void d(String str) {
        ErrorBannerFragment errorBannerFragmentK = k();
        if (errorBannerFragmentK == null || !com.google.common.base.o.a(str, errorBannerFragmentK.getTag())) {
            return;
        }
        currentBannerReference = new WeakReference<>(null);
    }

    public static void e() {
        ErrorBannerFragment errorBannerFragmentK = k();
        if (errorBannerFragmentK != null && errorBannerFragmentK.isAdded() && errorBannerFragmentK.isResumed()) {
            errorBannerFragmentK.dismissAllowingStateLoss();
        }
    }

    public static void f() {
        ErrorBannerFragment errorBannerFragmentK = k();
        if (errorBannerFragmentK != null && errorBannerFragmentK.isAdded() && errorBannerFragmentK.isResumed()) {
            errorBannerFragmentK.dismissAllowingStateLossSilently();
            currentBannerReference = new WeakReference<>(null);
        }
    }

    public static b g(String str, r rVar) {
        return new b(str, c.class.getName() + random.nextInt(), rVar);
    }

    public static b h(String str, String str2) {
        return i(str, str2, null);
    }

    public static b i(String str, String str2, r rVar) {
        return new b(str, str2, rVar);
    }

    public static b j(r rVar) {
        return g(com.disney.wdpro.commons.utils.m.a(rVar.getString(h70.l.common_no_internet_connection)), rVar).x(EnumC0012c.NETWORK_ERROR).w(a.ERROR);
    }

    private static ErrorBannerFragment k() {
        WeakReference<ErrorBannerFragment> weakReference = currentBannerReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private static boolean l(r rVar) {
        v reachabilityMonitor = rVar.getApplication().u().getReachabilityMonitor();
        return (reachabilityMonitor.s() == null || reachabilityMonitor.s().b()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(b bVar, FragmentManager fragmentManager, String str) {
        currentBannerReference = new WeakReference<>(bVar.f());
        ErrorBannerFragment errorBannerFragmentK = k();
        if (errorBannerFragmentK == null || errorBannerFragmentK.showAllowingStateLoss(fragmentManager, str)) {
            return;
        }
        d(str);
    }

    public static void n(final b bVar, final FragmentManager fragmentManager, final String str) {
        if (EnumC0012c.SERVICE_ERROR.equals(bVar.hierarchy) && bVar.t() && l(bVar.activity)) {
            bVar = j(bVar.activity);
        }
        ErrorBannerFragment errorBannerFragmentK = k();
        if (errorBannerFragmentK == null || (!errorBannerFragmentK.getHierarchy().equals(bVar.hierarchy) && bVar.hierarchy.ordinal() > errorBannerFragmentK.getHierarchy().ordinal())) {
            e();
            if (errorBannerFragmentK != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.m(bVar, fragmentManager, str);
                    }
                }, NEW_BANNER_DELAY);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.support.dialog.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.m(bVar, fragmentManager, str);
                    }
                });
            }
        }
    }
}
