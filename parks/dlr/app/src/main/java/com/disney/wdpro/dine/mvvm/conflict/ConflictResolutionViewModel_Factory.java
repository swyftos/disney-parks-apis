package com.disney.wdpro.dine.mvvm.conflict;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictResolutionViewModel_Factory implements e<ConflictResolutionViewModel> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<DineDateTimeResourceWrapper> dateTimeResourceWrapperProvider;
    private final j<DineAnalyticsHelper> dineAnalyticsHelperProvider;
    private final j<ConflictResolutionNavigator> navigateActionsProvider;
    private final j<OrderCreatorOrchestrator> orderCreatorProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ConflictResolutionResourceWrapper> resourceWrapperProvider;
    private final j<x> timeProvider;

    private ConflictResolutionViewModel_Factory(j<DineAnalyticsHelper> jVar, j<ConflictResolutionResourceWrapper> jVar2, j<ConflictResolutionNavigator> jVar3, j<OrderCreatorOrchestrator> jVar4, j<DineDateTimeResourceWrapper> jVar5, j<x> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8, j<Context> jVar9) {
        this.dineAnalyticsHelperProvider = jVar;
        this.resourceWrapperProvider = jVar2;
        this.navigateActionsProvider = jVar3;
        this.orderCreatorProvider = jVar4;
        this.dateTimeResourceWrapperProvider = jVar5;
        this.timeProvider = jVar6;
        this.remoteConfigurationProvider = jVar7;
        this.appVersionUtilsProvider = jVar8;
        this.contextProvider = jVar9;
    }

    public static ConflictResolutionViewModel_Factory create(j<DineAnalyticsHelper> jVar, j<ConflictResolutionResourceWrapper> jVar2, j<ConflictResolutionNavigator> jVar3, j<OrderCreatorOrchestrator> jVar4, j<DineDateTimeResourceWrapper> jVar5, j<x> jVar6, j<RemoteConfiguration> jVar7, j<com.disney.wdpro.commons.utils.a> jVar8, j<Context> jVar9) {
        return new ConflictResolutionViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static ConflictResolutionViewModel newInstance(DineAnalyticsHelper dineAnalyticsHelper, ConflictResolutionResourceWrapper conflictResolutionResourceWrapper, ConflictResolutionNavigator conflictResolutionNavigator, OrderCreatorOrchestrator orderCreatorOrchestrator, DineDateTimeResourceWrapper dineDateTimeResourceWrapper, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, Context context) {
        return new ConflictResolutionViewModel(dineAnalyticsHelper, conflictResolutionResourceWrapper, conflictResolutionNavigator, orderCreatorOrchestrator, dineDateTimeResourceWrapper, xVar, remoteConfiguration, aVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictResolutionViewModel m269get() {
        return newInstance((DineAnalyticsHelper) this.dineAnalyticsHelperProvider.get(), (ConflictResolutionResourceWrapper) this.resourceWrapperProvider.get(), (ConflictResolutionNavigator) this.navigateActionsProvider.get(), (OrderCreatorOrchestrator) this.orderCreatorProvider.get(), (DineDateTimeResourceWrapper) this.dateTimeResourceWrapperProvider.get(), (x) this.timeProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (Context) this.contextProvider.get());
    }
}
