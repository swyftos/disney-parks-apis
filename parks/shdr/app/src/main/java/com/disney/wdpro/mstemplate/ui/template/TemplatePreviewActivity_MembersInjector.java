package com.disney.wdpro.mstemplate.ui.template;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.mstemplate.di.VideoTemplateNavigationEntriesProvider;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplatePreviewActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<VideoTemplateNavigationEntriesProvider> navigationEntriesProvider;

    public TemplatePreviewActivity_MembersInjector(Provider<ACPUtils> provider, Provider<VideoTemplateNavigationEntriesProvider> provider2, Provider<AnalyticsHelper> provider3) {
        this.acpUtilsProvider = provider;
        this.navigationEntriesProvider = provider2;
        this.analyticsHelperProvider = provider3;
    }

    public static MembersInjector create(Provider<ACPUtils> provider, Provider<VideoTemplateNavigationEntriesProvider> provider2, Provider<AnalyticsHelper> provider3) {
        return new TemplatePreviewActivity_MembersInjector(provider, provider2, provider3);
    }

    public static void injectAcpUtils(TemplatePreviewActivity templatePreviewActivity, ACPUtils aCPUtils) {
        templatePreviewActivity.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(TemplatePreviewActivity templatePreviewActivity, AnalyticsHelper analyticsHelper) {
        templatePreviewActivity.analyticsHelper = analyticsHelper;
    }

    public static void injectNavigationEntriesProvider(TemplatePreviewActivity templatePreviewActivity, VideoTemplateNavigationEntriesProvider videoTemplateNavigationEntriesProvider) {
        templatePreviewActivity.navigationEntriesProvider = videoTemplateNavigationEntriesProvider;
    }

    public void injectMembers(TemplatePreviewActivity templatePreviewActivity) {
        injectAcpUtils(templatePreviewActivity, this.acpUtilsProvider.get());
        injectNavigationEntriesProvider(templatePreviewActivity, this.navigationEntriesProvider.get());
        injectAnalyticsHelper(templatePreviewActivity, this.analyticsHelperProvider.get());
    }
}
