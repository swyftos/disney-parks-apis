package com.disney.wdpro.eservices_ui.folio.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepository;
import com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepositoryImpl;
import com.disney.wdpro.eservices_ui.folio.data.service.FolioApiClient;
import com.disney.wdpro.eservices_ui.folio.data.service.FolioApiClientImpl;
import com.disney.wdpro.eservices_ui.folio.detail.FolioDetailsViewModel;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAnalyticsUtils;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/component/ResortFolioModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepositoryImpl;", "folioRepositoryImpl", "Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepository;", "provideFolioUIManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepositoryImpl;)Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepository;", "Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClientImpl;", "folioApiClient", "Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClient;", "provideFolioApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClientImpl;)Lcom/disney/wdpro/eservices_ui/folio/data/service/FolioApiClient;", "folioRepository", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;", "folioAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Landroidx/lifecycle/r1;", "provideFolioDetailsViewModel", "(Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepository;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)Landroidx/lifecycle/r1;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortFolioModule {
    @NotNull
    public final FolioApiClient provideFolioApiClient(@NotNull ProxyFactory proxyFactory, @NotNull FolioApiClientImpl folioApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(folioApiClient, "folioApiClient");
        Object objCreateProxy = proxyFactory.createProxy(folioApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (FolioApiClient) objCreateProxy;
    }

    @Named("view_models")
    @NotNull
    public final r1 provideFolioDetailsViewModel(@NotNull FolioRepository folioRepository, @NotNull DateTimeUtils dateTimeUtils, @NotNull v reachabilityMonitor, @NotNull FolioAnalyticsUtils folioAnalyticsUtils, @NotNull AccessManager accessManager) {
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(folioAnalyticsUtils, "folioAnalyticsUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        return new FolioDetailsViewModel(folioRepository, dateTimeUtils, reachabilityMonitor, folioAnalyticsUtils, accessManager);
    }

    @Singleton
    @NotNull
    public final FolioRepository provideFolioUIManager(@NotNull ProxyFactory proxyFactory, @NotNull FolioRepositoryImpl folioRepositoryImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(folioRepositoryImpl, "folioRepositoryImpl");
        Object objCreateProxy = proxyFactory.createProxy(folioRepositoryImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (FolioRepository) objCreateProxy;
    }
}
