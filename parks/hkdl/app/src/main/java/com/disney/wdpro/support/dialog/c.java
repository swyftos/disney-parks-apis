package com.disney.wdpro.support.dialog;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.monitor.v;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.common.collect.u0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class c {
    private static WeakReference<ErrorBannerFragment> currentBannerReference;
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
        private int autoDismissDelayTime = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;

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
            ArrayList arrayListH = u0.h();
            this.listeners = arrayListH;
            arrayListH.add(new a());
            this.activity = rVar;
            this.tag = str2;
            this.hierarchy = EnumC0012c.SERVICE_ERROR;
        }

        public b c(ErrorBannerFragment.d dVar) {
            this.listeners.add(dVar);
            return this;
        }

        public b d() {
            this.autoDismissEnabled = true;
            return this;
        }

        public ErrorBannerFragment e() {
            return ErrorBannerFragment.getInstance(this);
        }

        public b f() {
            this.isCancelable = true;
            return this;
        }

        public int g() {
            return this.autoDismissDelayTime;
        }

        public a h() {
            return this.bannerType;
        }

        public EnumC0012c i() {
            return this.hierarchy;
        }

        public List<ErrorBannerFragment.d> j() {
            return this.listeners;
        }

        public CharSequence k() {
            return this.message;
        }

        public String l() {
            return this.title;
        }

        public boolean m() {
            return this.autoDismissEnabled;
        }

        public boolean n() {
            return this.isCancelable;
        }

        public boolean o() {
            return this.disableAutoLink;
        }

        public boolean p() {
            return this.modal;
        }

        public boolean q() {
            return this.isTransactional;
        }

        public boolean r() {
            return this.withNetworkError;
        }

        public boolean s() {
            return this.withRetry;
        }

        public b t(a aVar) {
            this.bannerType = aVar;
            return this;
        }

        public b u(EnumC0012c enumC0012c) {
            this.hierarchy = enumC0012c;
            return this;
        }

        public void v() {
            r rVar = this.activity;
            if (rVar == null) {
                throw new IllegalArgumentException("Activity is null. Use build() with Aligator instead, or provide an activity.");
            }
            c.m(this, rVar.getSupportFragmentManager(), this.tag);
        }

        public b w() {
            this.isTransactional = true;
            this.hierarchy = EnumC0012c.TRANSACTIONAL;
            return this;
        }

        public b x() {
            this.withNetworkError = true;
            return this;
        }

        public b y() {
            this.withRetry = true;
            this.hierarchy = EnumC0012c.SERVICE_ERROR_RETRY;
            return this;
        }

        public b z(String str) {
            this.title = str;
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
        ErrorBannerFragment errorBannerFragmentJ = j();
        if (errorBannerFragmentJ == null || !com.google.common.base.l.a(str, errorBannerFragmentJ.getTag())) {
            return;
        }
        currentBannerReference = new WeakReference<>(null);
    }

    public static void e() {
        ErrorBannerFragment errorBannerFragmentJ = j();
        if (errorBannerFragmentJ != null && errorBannerFragmentJ.isAdded() && errorBannerFragmentJ.isResumed()) {
            errorBannerFragmentJ.dismissAllowingStateLoss();
        }
    }

    public static b f(String str, r rVar) {
        return new b(str, c.class.getName() + random.nextInt(), rVar);
    }

    public static b g(String str, String str2) {
        return h(str, str2, null);
    }

    public static b h(String str, String str2, r rVar) {
        return new b(str, str2, rVar);
    }

    public static b i(r rVar) {
        return f(bp.m.a(rVar.getString(j70.l.common_no_internet_connection)), rVar).u(EnumC0012c.NETWORK_ERROR).t(a.ERROR);
    }

    private static ErrorBannerFragment j() {
        WeakReference<ErrorBannerFragment> weakReference = currentBannerReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private static boolean k(r rVar) {
        v vVarB = rVar.getApplication().s().b();
        return (vVarB.s() == null || vVarB.s().b()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(b bVar, FragmentManager fragmentManager, String str) {
        currentBannerReference = new WeakReference<>(bVar.e());
        ErrorBannerFragment errorBannerFragmentJ = j();
        if (errorBannerFragmentJ == null || errorBannerFragmentJ.showAllowingStateLoss(fragmentManager, str)) {
            return;
        }
        d(str);
    }

    public static void m(final b bVar, final FragmentManager fragmentManager, final String str) {
        if (EnumC0012c.SERVICE_ERROR.equals(bVar.hierarchy) && bVar.r() && k(bVar.activity)) {
            bVar = i(bVar.activity);
        }
        ErrorBannerFragment errorBannerFragmentJ = j();
        if (errorBannerFragmentJ == null || (!errorBannerFragmentJ.getHierarchy().equals(bVar.hierarchy) && bVar.hierarchy.ordinal() > errorBannerFragmentJ.getHierarchy().ordinal())) {
            e();
            if (errorBannerFragmentJ != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.l(bVar, fragmentManager, str);
                    }
                }, 500L);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.support.dialog.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.l(bVar, fragmentManager, str);
                    }
                });
            }
        }
    }
}
