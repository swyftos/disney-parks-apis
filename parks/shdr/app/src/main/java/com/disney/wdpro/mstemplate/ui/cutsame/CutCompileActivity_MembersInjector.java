package com.disney.wdpro.mstemplate.ui.cutsame;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.mstemplate.service.VideoTemplateService;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CutCompileActivity_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final Provider<VideoTemplateService> videoTemplateServiceProvider;

    public CutCompileActivity_MembersInjector(Provider<ACPUtils> provider, Provider<VideoTemplateService> provider2, Provider<AnalyticsHelper> provider3) {
        this.acpUtilsProvider = provider;
        this.videoTemplateServiceProvider = provider2;
        this.analyticsHelperProvider = provider3;
    }

    public static MembersInjector create(Provider<ACPUtils> provider, Provider<VideoTemplateService> provider2, Provider<AnalyticsHelper> provider3) {
        return new CutCompileActivity_MembersInjector(provider, provider2, provider3);
    }

    public static void injectAcpUtils(CutCompileActivity cutCompileActivity, ACPUtils aCPUtils) {
        cutCompileActivity.acpUtils = aCPUtils;
    }

    public static void injectAnalyticsHelper(CutCompileActivity cutCompileActivity, AnalyticsHelper analyticsHelper) {
        cutCompileActivity.analyticsHelper = analyticsHelper;
    }

    public static void injectVideoTemplateService(CutCompileActivity cutCompileActivity, VideoTemplateService videoTemplateService) {
        cutCompileActivity.videoTemplateService = videoTemplateService;
    }

    public void injectMembers(CutCompileActivity cutCompileActivity) {
        injectAcpUtils(cutCompileActivity, this.acpUtilsProvider.get());
        injectVideoTemplateService(cutCompileActivity, this.videoTemplateServiceProvider.get());
        injectAnalyticsHelper(cutCompileActivity, this.analyticsHelperProvider.get());
    }
}
