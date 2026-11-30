package com.disney.wdpro.eservices_ui.dine_plans.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepository;
import com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepositoryImpl;
import com.disney.wdpro.eservices_ui.dine_plans.data.service.DinePlansApiClient;
import com.disney.wdpro.eservices_ui.dine_plans.data.service.DinePlansApiClientImpl;
import com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansViewModel;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningAnalyticsUtils;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/component/ResortDinePlansModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepositoryImpl;", "dinePlansRepository", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;", "provideDinePlansUIManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepositoryImpl;)Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClientImpl;", "dinePlansApiClient", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClient;", "provideDinePlansApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClientImpl;)Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClient;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;", "diningAnalyticsUtils", "Landroidx/lifecycle/r1;", "provideDinePlansViewModel", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;)Landroidx/lifecycle/r1;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortDinePlansModule {
    @NotNull
    public final DinePlansApiClient provideDinePlansApiClient(@NotNull ProxyFactory proxyFactory, @NotNull DinePlansApiClientImpl dinePlansApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(dinePlansApiClient, "dinePlansApiClient");
        Object objCreateProxy = proxyFactory.createProxy(dinePlansApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (DinePlansApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final DinePlansRepository provideDinePlansUIManager(@NotNull ProxyFactory proxyFactory, @NotNull DinePlansRepositoryImpl dinePlansRepository) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(dinePlansRepository, "dinePlansRepository");
        Object objCreateProxy = proxyFactory.createProxy(dinePlansRepository);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (DinePlansRepository) objCreateProxy;
    }

    @Named("view_models")
    @NotNull
    public final r1 provideDinePlansViewModel(@NotNull DinePlansRepository dinePlansRepository, @NotNull AccessManager accessManager, @NotNull DateTimeUtils dateTimeUtils, @NotNull v reachabilityMonitor, @NotNull DiningAnalyticsUtils diningAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(dinePlansRepository, "dinePlansRepository");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(diningAnalyticsUtils, "diningAnalyticsUtils");
        return new DinePlansViewModel(dinePlansRepository, accessManager, dateTimeUtils, reachabilityMonitor, diningAnalyticsUtils);
    }
}
