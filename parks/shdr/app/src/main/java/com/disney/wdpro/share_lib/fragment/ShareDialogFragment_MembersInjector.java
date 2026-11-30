package com.disney.wdpro.share_lib.fragment;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.manager.ShareServiceManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ShareDialogFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<ShareEnvironment> environmentProvider;
    private final Provider<StickyEventBus> eventBusProvider;
    private final Provider<ShareServiceManager> shareServiceManagerProvider;

    public ShareDialogFragment_MembersInjector(Provider<ShareServiceManager> provider, Provider<StickyEventBus> provider2, Provider<ShareEnvironment> provider3, Provider<AnalyticsHelper> provider4, Provider<ACPUtils> provider5) {
        this.shareServiceManagerProvider = provider;
        this.eventBusProvider = provider2;
        this.environmentProvider = provider3;
        this.analyticsHelperProvider = provider4;
        this.acpUtilsProvider = provider5;
    }

    public static MembersInjector create(Provider<ShareServiceManager> provider, Provider<StickyEventBus> provider2, Provider<ShareEnvironment> provider3, Provider<AnalyticsHelper> provider4, Provider<ACPUtils> provider5) {
        return new ShareDialogFragment_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectAcpUtils(ShareDialogFragment shareDialogFragment, ACPUtils aCPUtils) {
        shareDialogFragment.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(ShareDialogFragment shareDialogFragment, AnalyticsHelper analyticsHelper) {
        shareDialogFragment.analyticsHelper = analyticsHelper;
    }

    public static void injectEnvironment(ShareDialogFragment shareDialogFragment, ShareEnvironment shareEnvironment) {
        shareDialogFragment.environment = shareEnvironment;
    }

    public static void injectEventBus(ShareDialogFragment shareDialogFragment, StickyEventBus stickyEventBus) {
        shareDialogFragment.eventBus = stickyEventBus;
    }

    public static void injectShareServiceManager(ShareDialogFragment shareDialogFragment, ShareServiceManager shareServiceManager) {
        shareDialogFragment.shareServiceManager = shareServiceManager;
    }

    public void injectMembers(ShareDialogFragment shareDialogFragment) {
        injectShareServiceManager(shareDialogFragment, this.shareServiceManagerProvider.get());
        injectEventBus(shareDialogFragment, this.eventBusProvider.get());
        injectEnvironment(shareDialogFragment, this.environmentProvider.get());
        injectAnalyticsHelper(shareDialogFragment, this.analyticsHelperProvider.get());
        injectAcpUtils(shareDialogFragment, this.acpUtilsProvider.get());
    }
}
