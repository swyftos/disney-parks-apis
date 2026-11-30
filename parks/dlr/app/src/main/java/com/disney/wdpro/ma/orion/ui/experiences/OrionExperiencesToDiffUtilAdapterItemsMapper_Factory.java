package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperiencesToDiffUtilAdapterItemsMapper_Factory implements tk0.e<OrionExperiencesToDiffUtilAdapterItemsMapper> {
    private final tk0.j<OrionClosedExperienceToComposeUiModelMapper> closedExperienceToModelMapperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final tk0.j<OrionExperienceToComposeUiModelMapper> experienceToModelMapperProvider;
    private final tk0.j<OrionExperienceAnalyticsHelper> orionExperienceAnalyticsHelperProvider;
    private final tk0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final tk0.j<MAStickyHeaderViewTypeFactory> stickyHeaderFactoryProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private OrionExperiencesToDiffUtilAdapterItemsMapper_Factory(tk0.j<Context> jVar, tk0.j<OrionExperienceToComposeUiModelMapper> jVar2, tk0.j<OrionClosedExperienceToComposeUiModelMapper> jVar3, tk0.j<OrionExternalDeepLinkFactory> jVar4, tk0.j<ScreenNavigationHelper> jVar5, tk0.j<OrionExperienceAnalyticsHelper> jVar6, tk0.j<MAStickyHeaderViewTypeFactory> jVar7, tk0.j<com.disney.wdpro.commons.x> jVar8) {
        this.contextProvider = jVar;
        this.experienceToModelMapperProvider = jVar2;
        this.closedExperienceToModelMapperProvider = jVar3;
        this.deepLinkFactoryProvider = jVar4;
        this.screenNavigationHelperProvider = jVar5;
        this.orionExperienceAnalyticsHelperProvider = jVar6;
        this.stickyHeaderFactoryProvider = jVar7;
        this.timeProvider = jVar8;
    }

    public static OrionExperiencesToDiffUtilAdapterItemsMapper_Factory create(tk0.j<Context> jVar, tk0.j<OrionExperienceToComposeUiModelMapper> jVar2, tk0.j<OrionClosedExperienceToComposeUiModelMapper> jVar3, tk0.j<OrionExternalDeepLinkFactory> jVar4, tk0.j<ScreenNavigationHelper> jVar5, tk0.j<OrionExperienceAnalyticsHelper> jVar6, tk0.j<MAStickyHeaderViewTypeFactory> jVar7, tk0.j<com.disney.wdpro.commons.x> jVar8) {
        return new OrionExperiencesToDiffUtilAdapterItemsMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionExperiencesToDiffUtilAdapterItemsMapper newInstance(Context context, OrionExperienceToComposeUiModelMapper orionExperienceToComposeUiModelMapper, OrionClosedExperienceToComposeUiModelMapper orionClosedExperienceToComposeUiModelMapper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, ScreenNavigationHelper screenNavigationHelper, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, com.disney.wdpro.commons.x xVar) {
        return new OrionExperiencesToDiffUtilAdapterItemsMapper(context, orionExperienceToComposeUiModelMapper, orionClosedExperienceToComposeUiModelMapper, orionExternalDeepLinkFactory, screenNavigationHelper, orionExperienceAnalyticsHelper, mAStickyHeaderViewTypeFactory, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperiencesToDiffUtilAdapterItemsMapper m230get() {
        return newInstance((Context) this.contextProvider.get(), (OrionExperienceToComposeUiModelMapper) this.experienceToModelMapperProvider.get(), (OrionClosedExperienceToComposeUiModelMapper) this.closedExperienceToModelMapperProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (OrionExperienceAnalyticsHelper) this.orionExperienceAnalyticsHelperProvider.get(), (MAStickyHeaderViewTypeFactory) this.stickyHeaderFactoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
