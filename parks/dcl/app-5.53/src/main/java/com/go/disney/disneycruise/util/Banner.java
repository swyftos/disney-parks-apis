package com.go.disney.disneycruise.util;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Banner {
    private static WeakReference<ErrorBannerFragment> currentBannerReference;

    public enum Hierarchy {
        PROMOTIONAL_ALERT,
        POSITIVE_ALERT,
        VALIDATION_ALERT,
        NETWORK_ERROR,
        SERVICE_ERROR,
        SERVICE_ERROR_RETRY,
        TRANSACTIONAL
    }

    private Banner() {
    }

    private static ErrorBannerFragment getCurrentBanner() {
        WeakReference<ErrorBannerFragment> weakReference = currentBannerReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearBanner(String str) {
        ErrorBannerFragment currentBanner = getCurrentBanner();
        if (currentBanner == null || !Objects.equal(str, currentBanner.getTag())) {
            return;
        }
        currentBannerReference = new WeakReference<>(null);
    }

    public static class Builder {
        private FragmentActivity activity;
        private boolean autoDismissEnabled;
        private BannerType bannerType;
        private String contentDescriptionMessage;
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

        public Builder(CharSequence charSequence, String str, FragmentActivity fragmentActivity) {
            Preconditions.checkArgument(!TextUtils.isEmpty(charSequence), "Banner must have a message");
            this.message = charSequence;
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            this.listeners = arrayListNewArrayList;
            arrayListNewArrayList.add(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.go.disney.disneycruise.util.Banner.Builder.1
                @Override // com.go.disney.disneycruise.util.ErrorBannerFragment.ErrorBannerListener
                public void onErrorBannerRetry(String str2) {
                    Banner.clearBanner(str2);
                }

                @Override // com.go.disney.disneycruise.util.ErrorBannerFragment.ErrorBannerListener
                public void onErrorBannerDismiss(String str2) {
                    Banner.clearBanner(str2);
                }
            });
            this.activity = fragmentActivity;
            this.tag = str;
            this.hierarchy = Hierarchy.SERVICE_ERROR;
        }

        public Builder withContentDescriptionMessage(String str) {
            this.contentDescriptionMessage = str;
            return this;
        }

        public Builder withTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder modal() {
            this.modal = true;
            return this;
        }

        public Builder addListener(ErrorBannerFragment.ErrorBannerListener errorBannerListener) {
            this.listeners.add(errorBannerListener);
            return this;
        }

        public String getTitle() {
            return this.title;
        }

        public CharSequence getMessage() {
            return this.message;
        }

        public String getContentDescriptionMessage() {
            return this.contentDescriptionMessage;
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
    }

    public enum BannerType {
        MESSAGE("message"),
        WARNING("warning"),
        ERROR(AnalyticsConstants.WEB_FLOW_ERROR),
        IF_APPLICABLE("if applicable");

        private final String name;

        BannerType(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }
}
