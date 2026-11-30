package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateLocalDataSource;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.globaleagle.local.GlobalEagleLocalDataSource;
import com.go.disney.disneycruise.onboard.data.globaleagle.remote.GlobalEagleRemoteDataSource;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideGlobalEagleRepositoryFactory implements Factory<GlobalEagleRepository> {
    private final Provider<GlobalEagleLocalDataSource> globalEagleLocalDataSourceProvider;
    private final Provider<GlobalEagleRemoteDataSource> globalEagleRemoteDataSourceProvider;
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<NetworkConnectionHelper> networkConnectionHelperProvider;
    private final Provider<NotificationsSettings> notificationsSettingsProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;
    private final Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider;

    private DclOnBoardCommonsModule_ProvideGlobalEagleRepositoryFactory(DclOnBoardCommonsModule module, Provider<GlobalEagleRemoteDataSource> globalEagleRemoteDataSourceProvider, Provider<GlobalEagleLocalDataSource> globalEagleLocalDataSourceProvider, Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<GuestData> guestDataProvider, Provider<NotificationsSettings> notificationsSettingsProvider) {
        this.module = module;
        this.globalEagleRemoteDataSourceProvider = globalEagleRemoteDataSourceProvider;
        this.globalEagleLocalDataSourceProvider = globalEagleLocalDataSourceProvider;
        this.voyageStateLocalDataSourceProvider = voyageStateLocalDataSourceProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
        this.networkConnectionHelperProvider = networkConnectionHelperProvider;
        this.guestDataProvider = guestDataProvider;
        this.notificationsSettingsProvider = notificationsSettingsProvider;
    }

    @Override // javax.inject.Provider
    public GlobalEagleRepository get() {
        return provideGlobalEagleRepository(this.module, this.globalEagleRemoteDataSourceProvider.get(), this.globalEagleLocalDataSourceProvider.get(), this.voyageStateLocalDataSourceProvider.get(), this.voyageShipDataProvider.get(), this.networkConnectionHelperProvider.get(), this.guestDataProvider.get(), this.notificationsSettingsProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideGlobalEagleRepositoryFactory create(DclOnBoardCommonsModule module, Provider<GlobalEagleRemoteDataSource> globalEagleRemoteDataSourceProvider, Provider<GlobalEagleLocalDataSource> globalEagleLocalDataSourceProvider, Provider<VoyageStateLocalDataSource> voyageStateLocalDataSourceProvider, Provider<VoyageShipData> voyageShipDataProvider, Provider<NetworkConnectionHelper> networkConnectionHelperProvider, Provider<GuestData> guestDataProvider, Provider<NotificationsSettings> notificationsSettingsProvider) {
        return new DclOnBoardCommonsModule_ProvideGlobalEagleRepositoryFactory(module, globalEagleRemoteDataSourceProvider, globalEagleLocalDataSourceProvider, voyageStateLocalDataSourceProvider, voyageShipDataProvider, networkConnectionHelperProvider, guestDataProvider, notificationsSettingsProvider);
    }

    public static GlobalEagleRepository provideGlobalEagleRepository(DclOnBoardCommonsModule instance, GlobalEagleRemoteDataSource globalEagleRemoteDataSource, GlobalEagleLocalDataSource globalEagleLocalDataSource, VoyageStateLocalDataSource voyageStateLocalDataSource, VoyageShipData voyageShipData, NetworkConnectionHelper networkConnectionHelper, GuestData guestData, NotificationsSettings notificationsSettings) {
        return (GlobalEagleRepository) Preconditions.checkNotNullFromProvides(instance.provideGlobalEagleRepository(globalEagleRemoteDataSource, globalEagleLocalDataSource, voyageStateLocalDataSource, voyageShipData, networkConnectionHelper, guestData, notificationsSettings));
    }
}
