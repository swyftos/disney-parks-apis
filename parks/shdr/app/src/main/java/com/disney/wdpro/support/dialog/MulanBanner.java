package com.disney.wdpro.support.dialog;

import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class MulanBanner {
    private static final long NEW_BANNER_DELAY = 500;
    private static MulanBannerFragment currentBanner;

    public enum BannerType {
        SUCCESS("success"),
        WARNING("warning"),
        ERROR("error"),
        NONE_ICON("none icon");

        private final String name;

        BannerType(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }
    }

    public static class Builder {
        private FragmentActivity activity;
        private int animationStyle;
        private BannerType bannerType;
        private String confirmContent;
        private MulanBannerFragment.ConfirmListener confirmListener;
        private MulanBannerFragment.DismissListener dismissListener;
        private Hierarchy hierarchy;
        private List<MulanBannerFragment.ErrorBannerListener> listeners;
        private String message;
        private int positionY;
        private String tag;
        private String title;
        private boolean isSingleLayout = false;
        private boolean isTitleMultiLine = false;
        private boolean isMessageMultiLine = false;
        private boolean isTransactional = false;
        private boolean isCancelable = false;
        private boolean modal = false;
        private int autoCancelTime = -1;
        private int autoCancelTimeWithCloseButton = -1;
        private boolean withNetworkError = false;

        public Builder(String str, String str2, FragmentActivity fragmentActivity) {
            Preconditions.checkArgument(!TextUtils.isEmpty(str), "Banner must have a message");
            this.message = str;
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            this.listeners = arrayListNewArrayList;
            arrayListNewArrayList.add(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.support.dialog.MulanBanner.Builder.1
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
                public void onErrorBannerDismiss(String str3) {
                    MulanBanner.clearBanner(str3);
                }
            });
            this.activity = fragmentActivity;
            this.tag = str2;
            this.hierarchy = Hierarchy.SERVICE_ERROR;
        }

        public Builder addConfirmListener(MulanBannerFragment.ConfirmListener confirmListener) {
            this.confirmListener = confirmListener;
            return this;
        }

        public Builder addDismissListener(MulanBannerFragment.DismissListener dismissListener) {
            this.dismissListener = dismissListener;
            return this;
        }

        public Builder addListener(MulanBannerFragment.ErrorBannerListener errorBannerListener) {
            this.listeners.add(errorBannerListener);
            return this;
        }

        public MulanBannerFragment build() {
            return MulanBannerFragment.getInstance(this);
        }

        public Builder cancelable() {
            this.isCancelable = true;
            return this;
        }

        public int getAutoCancelTime() {
            return this.autoCancelTime;
        }

        public int getAutoCancelTimeWithCloseButton() {
            return this.autoCancelTimeWithCloseButton;
        }

        public int getBannerAnimation() {
            return this.animationStyle;
        }

        public int getBannerPositionY() {
            return this.positionY;
        }

        public BannerType getBannerType() {
            return this.bannerType;
        }

        public String getConfirmContent() {
            return this.confirmContent;
        }

        public MulanBannerFragment.ConfirmListener getConfirmListener() {
            return this.confirmListener;
        }

        public MulanBannerFragment.DismissListener getDismissListener() {
            return this.dismissListener;
        }

        public Hierarchy getHierarchy() {
            return this.hierarchy;
        }

        public List<MulanBannerFragment.ErrorBannerListener> getListeners() {
            return this.listeners;
        }

        public String getMessage() {
            return this.message;
        }

        public String getTitle() {
            return this.title;
        }

        public boolean isCancelable() {
            return this.isCancelable;
        }

        public boolean isMessageMultiLine() {
            return this.isMessageMultiLine;
        }

        public boolean isModal() {
            return this.modal;
        }

        public boolean isSingleLayout() {
            return this.isSingleLayout;
        }

        public boolean isTitleMultiLine() {
            return this.isTitleMultiLine;
        }

        public boolean isTransactional() {
            return this.isTransactional;
        }

        public boolean isWithNetworkError() {
            return this.withNetworkError;
        }

        public Builder modal() {
            this.modal = true;
            return this;
        }

        public Builder setAutoCancelTime(int i) {
            this.autoCancelTime = i;
            return this;
        }

        public Builder setAutoCancelTimeWithCloseButton(int i) {
            this.autoCancelTimeWithCloseButton = i;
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

        public void show() {
            FragmentActivity fragmentActivity = this.activity;
            if (fragmentActivity == null) {
                throw new IllegalArgumentException("Activity is null. Use build() with Aligator instead, or provide an activity.");
            }
            MulanBanner.showBanner(this, fragmentActivity.getSupportFragmentManager(), this.tag);
        }

        public Builder transactional() {
            this.isTransactional = true;
            this.hierarchy = Hierarchy.TRANSACTIONAL;
            return this;
        }

        public Builder withBannerAnimation(int i) {
            this.animationStyle = i;
            return this;
        }

        public Builder withBannerPositionY(int i) {
            this.positionY = i;
            return this;
        }

        public Builder withConfirmContent(String str) {
            this.confirmContent = str;
            return this;
        }

        public Builder withMessageMultiLine() {
            this.isMessageMultiLine = true;
            return this;
        }

        public Builder withNetworkError() {
            this.withNetworkError = true;
            return this;
        }

        public Builder withSingleLayout() {
            this.isSingleLayout = true;
            return this;
        }

        public Builder withTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder withTitleMultiLine() {
            this.isTitleMultiLine = true;
            return this;
        }
    }

    public enum Hierarchy {
        PROMOTIONAL_ALERT,
        POSITIVE_ALERT,
        VALIDATION_ALERT,
        NETWORK_ERROR,
        SERVICE_ERROR,
        TRANSACTIONAL
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearBanner(String str) {
        MulanBannerFragment mulanBannerFragment = currentBanner;
        if (mulanBannerFragment == null || !Objects.equal(str, mulanBannerFragment.getTag())) {
            return;
        }
        currentBanner = null;
    }

    public static void dismissBanner(String str) {
        MulanBannerFragment mulanBannerFragment = currentBanner;
        if (mulanBannerFragment == null || !Objects.equal(str, mulanBannerFragment.getTag())) {
            return;
        }
        currentBanner.dismissAllowingStateLossSilently();
        currentBanner = null;
    }

    public static void dismissCurrentBanner() {
        MulanBannerFragment mulanBannerFragment = currentBanner;
        if (mulanBannerFragment != null && mulanBannerFragment.isAdded() && currentBanner.isResumed()) {
            currentBanner.dismissAllowingStateLoss();
        }
    }

    public static void dismissCurrentBannerSilently() {
        MulanBannerFragment mulanBannerFragment = currentBanner;
        if (mulanBannerFragment != null && mulanBannerFragment.isAdded() && currentBanner.isResumed()) {
            currentBanner.dismissAllowingStateLossSilently();
            currentBanner = null;
        }
    }

    public static Builder from(String str, FragmentActivity fragmentActivity) {
        return new Builder(str, MulanBanner.class.getName() + new Random().nextInt(), fragmentActivity);
    }

    public static Builder from(String str, String str2) {
        return from(str, str2, null);
    }

    public static Builder from(String str, String str2, FragmentActivity fragmentActivity) {
        return new Builder(str, str2, fragmentActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Builder fromNetworkError(FragmentActivity fragmentActivity) {
        return from(fragmentActivity.getString(R.string.common_no_internet_connection), fragmentActivity).setHierarchy(Hierarchy.NETWORK_ERROR).setBannerType(BannerType.NONE_ICON);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isNetworkError(FragmentActivity fragmentActivity) {
        ReachabilityMonitor reachabilityMonitor = ((CommonsComponentProvider) fragmentActivity.getApplication()).getCommonsComponent().getReachabilityMonitor();
        return (reachabilityMonitor.getPreviousEvent() == null || reachabilityMonitor.getPreviousEvent().isReachable()) ? false : true;
    }

    public static void showBanner(Builder builder, final FragmentManager fragmentManager, final String str) {
        if (Hierarchy.SERVICE_ERROR.equals(builder.hierarchy) && builder.isWithNetworkError() && isNetworkError(builder.activity)) {
            builder = fromNetworkError(builder.activity);
        }
        if (currentBanner == null || builder.hierarchy.ordinal() > currentBanner.getHierarchy().ordinal()) {
            dismissCurrentBanner();
            if (currentBanner != null) {
                currentBanner = builder.build();
                new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.support.dialog.MulanBanner.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        MulanBanner.currentBanner.showAllowingStateLoss(fragmentManager, str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, 500L);
            } else {
                currentBanner = builder.build();
                new Handler().post(new Runnable() { // from class: com.disney.wdpro.support.dialog.MulanBanner.2
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        MulanBanner.currentBanner.showAllowingStateLoss(fragmentManager, str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    public static Builder showBannerWithAutoClose(String str, FragmentActivity fragmentActivity, int i) {
        return from(str, fragmentActivity).setAutoCancelTime(i).setBannerType(BannerType.ERROR);
    }
}
