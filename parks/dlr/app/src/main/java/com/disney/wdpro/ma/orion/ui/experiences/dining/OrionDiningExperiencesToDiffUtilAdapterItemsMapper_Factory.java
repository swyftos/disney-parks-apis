package com.disney.wdpro.ma.orion.ui.experiences.dining;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.OrionClosedExperienceToComposeUiModelMapper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDiningExperiencesToDiffUtilAdapterItemsMapper_Factory implements tk0.e<OrionDiningExperiencesToDiffUtilAdapterItemsMapper> {
    private final j<OrionClosedExperienceToComposeUiModelMapper> closedExperienceToModelMapperProvider;
    private final j<Context> contextProvider;
    private final j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final j<OrionDiningExperienceToComposeUiModelMapper> experienceMapperProvider;
    private final j<OrionExperienceAnalyticsHelper> orionExperienceAnalyticsHelperProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<MAStickyHeaderViewTypeFactory> stickyHeaderFactoryProvider;
    private final j<x> timeProvider;

    private OrionDiningExperiencesToDiffUtilAdapterItemsMapper_Factory(j<Context> jVar, j<OrionDiningExperienceToComposeUiModelMapper> jVar2, j<OrionClosedExperienceToComposeUiModelMapper> jVar3, j<OrionExternalDeepLinkFactory> jVar4, j<ScreenNavigationHelper> jVar5, j<OrionExperienceAnalyticsHelper> jVar6, j<MAStickyHeaderViewTypeFactory> jVar7, j<x> jVar8) {
        this.contextProvider = jVar;
        this.experienceMapperProvider = jVar2;
        this.closedExperienceToModelMapperProvider = jVar3;
        this.deepLinkFactoryProvider = jVar4;
        this.screenNavigationHelperProvider = jVar5;
        this.orionExperienceAnalyticsHelperProvider = jVar6;
        this.stickyHeaderFactoryProvider = jVar7;
        this.timeProvider = jVar8;
    }

    public static OrionDiningExperiencesToDiffUtilAdapterItemsMapper_Factory create(j<Context> jVar, j<OrionDiningExperienceToComposeUiModelMapper> jVar2, j<OrionClosedExperienceToComposeUiModelMapper> jVar3, j<OrionExternalDeepLinkFactory> jVar4, j<ScreenNavigationHelper> jVar5, j<OrionExperienceAnalyticsHelper> jVar6, j<MAStickyHeaderViewTypeFactory> jVar7, j<x> jVar8) {
        return new OrionDiningExperiencesToDiffUtilAdapterItemsMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionDiningExperiencesToDiffUtilAdapterItemsMapper newInstance(Context context, OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, OrionClosedExperienceToComposeUiModelMapper orionClosedExperienceToComposeUiModelMapper, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, ScreenNavigationHelper screenNavigationHelper, OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, x xVar) {
        return new OrionDiningExperiencesToDiffUtilAdapterItemsMapper(context, orionDiningExperienceToComposeUiModelMapper, orionClosedExperienceToComposeUiModelMapper, orionExternalDeepLinkFactory, screenNavigationHelper, orionExperienceAnalyticsHelper, mAStickyHeaderViewTypeFactory, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDiningExperiencesToDiffUtilAdapterItemsMapper m290get() {
        return newInstance((Context) this.contextProvider.get(), (OrionDiningExperienceToComposeUiModelMapper) this.experienceMapperProvider.get(), (OrionClosedExperienceToComposeUiModelMapper) this.closedExperienceToModelMapperProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (OrionExperienceAnalyticsHelper) this.orionExperienceAnalyticsHelperProvider.get(), (MAStickyHeaderViewTypeFactory) this.stickyHeaderFactoryProvider.get(), (x) this.timeProvider.get());
    }
}
