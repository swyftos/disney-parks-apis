package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionExperiencesToDiffUtilAdapterItemsMapper_Factory implements jm0.e<OrionExperiencesToDiffUtilAdapterItemsMapper> {
    private final jm0.j<OrionClosedExperienceToComposeUiModelMapper> closedExperienceToModelMapperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final jm0.j<OrionExperienceToComposeUiModelMapper> experienceToModelMapperProvider;
    private final jm0.j<OrionExperienceAnalyticsHelper> orionExperienceAnalyticsHelperProvider;
    private final jm0.j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final jm0.j<MAStickyHeaderViewTypeFactory> stickyHeaderFactoryProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private OrionExperiencesToDiffUtilAdapterItemsMapper_Factory(jm0.j<Context> jVar, jm0.j<OrionExperienceToComposeUiModelMapper> jVar2, jm0.j<OrionClosedExperienceToComposeUiModelMapper> jVar3, jm0.j<OrionExternalDeepLinkFactory> jVar4, jm0.j<ScreenNavigationHelper> jVar5, jm0.j<OrionExperienceAnalyticsHelper> jVar6, jm0.j<MAStickyHeaderViewTypeFactory> jVar7, jm0.j<com.disney.wdpro.commons.x> jVar8) {
        this.contextProvider = jVar;
        this.experienceToModelMapperProvider = jVar2;
        this.closedExperienceToModelMapperProvider = jVar3;
        this.deepLinkFactoryProvider = jVar4;
        this.screenNavigationHelperProvider = jVar5;
        this.orionExperienceAnalyticsHelperProvider = jVar6;
        this.stickyHeaderFactoryProvider = jVar7;
        this.timeProvider = jVar8;
    }

    public static OrionExperiencesToDiffUtilAdapterItemsMapper_Factory create(jm0.j<Context> jVar, jm0.j<OrionExperienceToComposeUiModelMapper> jVar2, jm0.j<OrionClosedExperienceToComposeUiModelMapper> jVar3, jm0.j<OrionExternalDeepLinkFactory> jVar4, jm0.j<ScreenNavigationHelper> jVar5, jm0.j<OrionExperienceAnalyticsHelper> jVar6, jm0.j<MAStickyHeaderViewTypeFactory> jVar7, jm0.j<com.disney.wdpro.commons.x> jVar8) {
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
