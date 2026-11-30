package com.disney.wdpro.ma.das.ui.cancel.party_cancel.factory;

import android.content.Context;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility.DasCancelPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyViewTypeFactory_Factory implements e<DasCancelPartyViewTypeFactory> {
    private final j<DasCancelPartyAccessibilityMessageHelper> accessibilityMessageHelperProvider;
    private final j<MAContainerConfigFactory> containerConfigFactoryProvider;
    private final j<Context> contextProvider;
    private final j<MADisplayMessageViewTypeFactory> displayMessageFactoryProvider;
    private final j<DasCancelPartyScreenConfig> screenConfigProvider;
    private final j<MAStickySectionTitleViewTypeFactory> stickyTitleFactoryProvider;
    private final j<DasUIComponentConfigProvider> uiComponentConfigProvider;

    private DasCancelPartyViewTypeFactory_Factory(j<Context> jVar, j<DasCancelPartyScreenConfig> jVar2, j<MAStickySectionTitleViewTypeFactory> jVar3, j<MADisplayMessageViewTypeFactory> jVar4, j<MAContainerConfigFactory> jVar5, j<DasCancelPartyAccessibilityMessageHelper> jVar6, j<DasUIComponentConfigProvider> jVar7) {
        this.contextProvider = jVar;
        this.screenConfigProvider = jVar2;
        this.stickyTitleFactoryProvider = jVar3;
        this.displayMessageFactoryProvider = jVar4;
        this.containerConfigFactoryProvider = jVar5;
        this.accessibilityMessageHelperProvider = jVar6;
        this.uiComponentConfigProvider = jVar7;
    }

    public static DasCancelPartyViewTypeFactory_Factory create(j<Context> jVar, j<DasCancelPartyScreenConfig> jVar2, j<MAStickySectionTitleViewTypeFactory> jVar3, j<MADisplayMessageViewTypeFactory> jVar4, j<MAContainerConfigFactory> jVar5, j<DasCancelPartyAccessibilityMessageHelper> jVar6, j<DasUIComponentConfigProvider> jVar7) {
        return new DasCancelPartyViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DasCancelPartyViewTypeFactory newInstance(Context context, DasCancelPartyScreenConfig dasCancelPartyScreenConfig, MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory, MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, MAContainerConfigFactory mAContainerConfigFactory, DasCancelPartyAccessibilityMessageHelper dasCancelPartyAccessibilityMessageHelper, DasUIComponentConfigProvider dasUIComponentConfigProvider) {
        return new DasCancelPartyViewTypeFactory(context, dasCancelPartyScreenConfig, mAStickySectionTitleViewTypeFactory, mADisplayMessageViewTypeFactory, mAContainerConfigFactory, dasCancelPartyAccessibilityMessageHelper, dasUIComponentConfigProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyViewTypeFactory m150get() {
        return newInstance((Context) this.contextProvider.get(), (DasCancelPartyScreenConfig) this.screenConfigProvider.get(), (MAStickySectionTitleViewTypeFactory) this.stickyTitleFactoryProvider.get(), (MADisplayMessageViewTypeFactory) this.displayMessageFactoryProvider.get(), (MAContainerConfigFactory) this.containerConfigFactoryProvider.get(), (DasCancelPartyAccessibilityMessageHelper) this.accessibilityMessageHelperProvider.get(), (DasUIComponentConfigProvider) this.uiComponentConfigProvider.get());
    }
}
