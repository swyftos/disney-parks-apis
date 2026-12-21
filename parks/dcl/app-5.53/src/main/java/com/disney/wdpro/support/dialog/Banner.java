package com.disney.wdpro.support.dialog;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.braze.models.inappmessage.InAppMessageBase;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$string;
import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Banner {
    private static WeakReference<ErrorBannerFragment> currentBannerReference;
    private static final Random random = new Random();

    public enum Hierarchy {
        LEGACY_ALERT,
        PROMOTIONAL_ALERT,
        POSITIVE_ALERT,
        VALIDATION_ALERT,
        NETWORK_ERROR,
        SERVICE_ERROR,
        SERVICE_ERROR_RETRY,
        TRANSACTIONAL
    }

    public static void showBanner(final Builder bannerBuilder, final FragmentManager fragmentManager, final String tag) {
        if (Hierarchy.SERVICE_ERROR.equals(bannerBuilder.hierarchy) && bannerBuilder.isWithNetworkError() && isNetworkError(bannerBuilder.activity)) {
            bannerBuilder = fromNetworkError(bannerBuilder.activity);
        }
        ErrorBannerFragment currentBanner = getCurrentBanner();
        if (currentBanner == null || (!currentBanner.getHierarchy().equals(bannerBuilder.hierarchy) && bannerBuilder.hierarchy.ordinal() > currentBanner.getHierarchy().ordinal())) {
            dismissCurrentBanner();
            if (currentBanner != null) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.Banner$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Banner.showAllowingStateLoss(bannerBuilder, fragmentManager, tag);
                    }
                }, 500L);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.support.dialog.Banner$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Banner.showAllowingStateLoss(bannerBuilder, fragmentManager, tag);
                    }
                });
            }
        }
    }

    public static void dismissCurrentBanner() {
        ErrorBannerFragment currentBanner = getCurrentBanner();
        if (currentBanner != null && currentBanner.isAdded() && currentBanner.isResumed()) {
            currentBanner.dismissAllowingStateLoss();
        }
    }

    private static boolean isNetworkError(FragmentActivity activity) {
        ReachabilityMonitor reachabilityMonitor = ((CommonsComponentProvider) activity.getApplication()).getCommonsComponent().getReachabilityMonitor();
        return (reachabilityMonitor.getPreviousEvent() == null || reachabilityMonitor.getPreviousEvent().isReachable()) ? false : true;
    }

    private static ErrorBannerFragment getCurrentBanner() {
        WeakReference<ErrorBannerFragment> weakReference = currentBannerReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearBanner(String tag) {
        ErrorBannerFragment currentBanner = getCurrentBanner();
        if (currentBanner == null || !Objects.equal(tag, currentBanner.getTag())) {
            return;
        }
        currentBannerReference = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showAllowingStateLoss(final Builder builder, final FragmentManager fragmentManager, final String tag) {
        currentBannerReference = new WeakReference<>(builder.build());
        ErrorBannerFragment currentBanner = getCurrentBanner();
        if (currentBanner == null || currentBanner.showAllowingStateLoss(fragmentManager, tag)) {
            return;
        }
        clearBanner(tag);
    }

    public static Builder from(String message, String tag, FragmentActivity activity) {
        return new Builder(message, tag, activity);
    }

    public static Builder from(String message, FragmentActivity activity) {
        return new Builder(message, Banner.class.getName() + random.nextInt(), activity);
    }

    public static Builder fromNetworkError(FragmentActivity activity) {
        return from(GlueTextUtilKt.asGlueText(activity.getString(R$string.common_no_internet_connection)), activity).setHierarchy(Hierarchy.NETWORK_ERROR).setBannerType(BannerType.ERROR);
    }

    public static class Builder {
        private FragmentActivity activity;
        private boolean autoDismissEnabled;
        private BannerType bannerType;
        private Hierarchy hierarchy;
        private List<ErrorBannerFragment.ErrorBannerListener> listeners;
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

        public Builder(String message, String tag, FragmentActivity activity) {
            this.message = message == null ? "" : message;
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            this.listeners = arrayListNewArrayList;
            arrayListNewArrayList.add(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.support.dialog.Banner.Builder.1
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                public void onErrorBannerRetry(String tag2) {
                    Banner.clearBanner(tag2);
                }

                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                public void onErrorBannerDismiss(String tag2) {
                    Banner.clearBanner(tag2);
                }
            });
            this.activity = activity;
            this.tag = tag;
            this.hierarchy = Hierarchy.SERVICE_ERROR;
        }

        public Builder withTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder cancelable() {
            this.isCancelable = true;
            return this;
        }

        public Builder withRetry() {
            this.withRetry = true;
            this.hierarchy = Hierarchy.SERVICE_ERROR_RETRY;
            return this;
        }

        public Builder withNetworkError() {
            this.withNetworkError = true;
            return this;
        }

        public Builder addListener(ErrorBannerFragment.ErrorBannerListener listener) {
            this.listeners.add(listener);
            return this;
        }

        public Builder setBannerType(BannerType bannerType) {
            this.bannerType = bannerType;
            return this;
        }

        public Builder setHierarchy(Hierarchy hierarchy) {
            this.hierarchy = hierarchy;
            return this;
        }

        public Builder autoDismissEnabled() {
            this.autoDismissEnabled = true;
            return this;
        }

        public String getTitle() {
            return this.title;
        }

        public CharSequence getMessage() {
            return this.message;
        }

        public BannerType getBannerType() {
            return this.bannerType;
        }

        public boolean isTransactional() {
            return this.isTransactional;
        }

        public boolean isCancelable() {
            return this.isCancelable;
        }

        public boolean isWithRetry() {
            return this.withRetry;
        }

        public boolean isWithNetworkError() {
            return this.withNetworkError;
        }

        public boolean isDisableAutoLink() {
            return this.disableAutoLink;
        }

        public boolean isModal() {
            return this.modal;
        }

        public Hierarchy getHierarchy() {
            return this.hierarchy;
        }

        public List<ErrorBannerFragment.ErrorBannerListener> getListeners() {
            return this.listeners;
        }

        public boolean isAutoDismissEnabled() {
            return this.autoDismissEnabled;
        }

        public int getAutoDismissDelayTime() {
            return this.autoDismissDelayTime;
        }

        public ErrorBannerFragment build() {
            return ErrorBannerFragment.getInstance(this);
        }

        public void show() {
            FragmentActivity fragmentActivity = this.activity;
            if (fragmentActivity == null) {
                throw new IllegalArgumentException("Activity is null. Use build() with Aligator instead, or provide an activity.");
            }
            Banner.showBanner(this, fragmentActivity.getSupportFragmentManager(), this.tag);
        }
    }

    public enum BannerType {
        MESSAGE(InAppMessageBase.MESSAGE),
        WARNING("warning"),
        ERROR("error"),
        IF_APPLICABLE("if applicable");

        private final String name;

        BannerType(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }
    }
}
