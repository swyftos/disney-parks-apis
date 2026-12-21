package com.go.disney.disneycruise.onboard.folio.data;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioNewRelicHandler;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioConfigDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioContentDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenDataDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioHomeScreenOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioOrderDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPaymentListDao;
import com.go.disney.disneycruise.onboard.folio.data.local.FolioPersonDetailDao;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.settings.MoreAlertSettings;
import com.go.disney.disneycruise.util.badge.BadgeHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class FolioRepository_Factory implements Factory<FolioRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<BadgeHelper> badgeHelperProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;
    private final Provider<FolioConfigDao> folioConfigDaoProvider;
    private final Provider<FolioContentDao> folioContentDaoProvider;
    private final Provider<FolioDao> folioDaoProvider;
    private final Provider<FolioHomeScreenDataDao> folioHomeScreenDataDaoProvider;
    private final Provider<FolioHomeScreenOrderDao> folioHomeScreenOrderDaoProvider;
    private final Provider<FolioNewRelicHandler> folioNewRelicHandlerProvider;
    private final Provider<FolioOrderDao> folioOrderDaoProvider;
    private final Provider<FolioPaymentListDao> folioPaymentListDaoProvider;
    private final Provider<FolioPersonDetailDao> folioPersonDetailDaoProvider;
    private final Provider<GuestData> guestDataProvider;
    private final Provider<MoreAlertSettings> moreAlertSettingsProvider;

    private FolioRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<FolioDao> folioDaoProvider, Provider<FolioContentDao> folioContentDaoProvider, Provider<FolioConfigDao> folioConfigDaoProvider, Provider<FolioOrderDao> folioOrderDaoProvider, Provider<FolioHomeScreenOrderDao> folioHomeScreenOrderDaoProvider, Provider<FolioPersonDetailDao> folioPersonDetailDaoProvider, Provider<FolioHomeScreenDataDao> folioHomeScreenDataDaoProvider, Provider<FolioPaymentListDao> folioPaymentListDaoProvider, Provider<GuestData> guestDataProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<FolioNewRelicHandler> folioNewRelicHandlerProvider, Provider<BadgeHelper> badgeHelperProvider, Provider<MoreAlertSettings> moreAlertSettingsProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.folioDaoProvider = folioDaoProvider;
        this.folioContentDaoProvider = folioContentDaoProvider;
        this.folioConfigDaoProvider = folioConfigDaoProvider;
        this.folioOrderDaoProvider = folioOrderDaoProvider;
        this.folioHomeScreenOrderDaoProvider = folioHomeScreenOrderDaoProvider;
        this.folioPersonDetailDaoProvider = folioPersonDetailDaoProvider;
        this.folioHomeScreenDataDaoProvider = folioHomeScreenDataDaoProvider;
        this.folioPaymentListDaoProvider = folioPaymentListDaoProvider;
        this.guestDataProvider = guestDataProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
        this.folioNewRelicHandlerProvider = folioNewRelicHandlerProvider;
        this.badgeHelperProvider = badgeHelperProvider;
        this.moreAlertSettingsProvider = moreAlertSettingsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioRepository m1503get() {
        return newInstance((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get(), (FolioDao) this.folioDaoProvider.get(), (FolioContentDao) this.folioContentDaoProvider.get(), (FolioConfigDao) this.folioConfigDaoProvider.get(), (FolioOrderDao) this.folioOrderDaoProvider.get(), (FolioHomeScreenOrderDao) this.folioHomeScreenOrderDaoProvider.get(), (FolioPersonDetailDao) this.folioPersonDetailDaoProvider.get(), (FolioHomeScreenDataDao) this.folioHomeScreenDataDaoProvider.get(), (FolioPaymentListDao) this.folioPaymentListDaoProvider.get(), (GuestData) this.guestDataProvider.get(), (DclApplicationGlobalActionListener) this.dclApplicationGlobalActionListenerProvider.get(), (FolioNewRelicHandler) this.folioNewRelicHandlerProvider.get(), (BadgeHelper) this.badgeHelperProvider.get(), (MoreAlertSettings) this.moreAlertSettingsProvider.get());
    }

    public static FolioRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<FolioDao> folioDaoProvider, Provider<FolioContentDao> folioContentDaoProvider, Provider<FolioConfigDao> folioConfigDaoProvider, Provider<FolioOrderDao> folioOrderDaoProvider, Provider<FolioHomeScreenOrderDao> folioHomeScreenOrderDaoProvider, Provider<FolioPersonDetailDao> folioPersonDetailDaoProvider, Provider<FolioHomeScreenDataDao> folioHomeScreenDataDaoProvider, Provider<FolioPaymentListDao> folioPaymentListDaoProvider, Provider<GuestData> guestDataProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider, Provider<FolioNewRelicHandler> folioNewRelicHandlerProvider, Provider<BadgeHelper> badgeHelperProvider, Provider<MoreAlertSettings> moreAlertSettingsProvider) {
        return new FolioRepository_Factory(assemblyServiceApiClientProvider, folioDaoProvider, folioContentDaoProvider, folioConfigDaoProvider, folioOrderDaoProvider, folioHomeScreenOrderDaoProvider, folioPersonDetailDaoProvider, folioHomeScreenDataDaoProvider, folioPaymentListDaoProvider, guestDataProvider, dclApplicationGlobalActionListenerProvider, folioNewRelicHandlerProvider, badgeHelperProvider, moreAlertSettingsProvider);
    }

    public static FolioRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, FolioDao folioDao, FolioContentDao folioContentDao, FolioConfigDao folioConfigDao, FolioOrderDao folioOrderDao, FolioHomeScreenOrderDao folioHomeScreenOrderDao, FolioPersonDetailDao folioPersonDetailDao, FolioHomeScreenDataDao folioHomeScreenDataDao, FolioPaymentListDao folioPaymentListDao, GuestData guestData, DclApplicationGlobalActionListener dclApplicationGlobalActionListener, FolioNewRelicHandler folioNewRelicHandler, BadgeHelper badgeHelper, MoreAlertSettings moreAlertSettings) {
        return new FolioRepository(assemblyServiceApiClient, folioDao, folioContentDao, folioConfigDao, folioOrderDao, folioHomeScreenOrderDao, folioPersonDetailDao, folioHomeScreenDataDao, folioPaymentListDao, guestData, dclApplicationGlobalActionListener, folioNewRelicHandler, badgeHelper, moreAlertSettings);
    }
}
