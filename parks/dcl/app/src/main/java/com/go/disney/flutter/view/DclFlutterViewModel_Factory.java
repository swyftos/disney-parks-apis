package com.go.disney.flutter.view;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.flutter.helpers.FlutterAppMetricsHelper;
import com.go.disney.disneycruise.flutter.helpers.FlutterSettingsHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public final class DclFlutterViewModel_Factory implements Factory<DclFlutterViewModel> {
    private final Provider<DeepLinkManager> deepLinkManagerProvider;
    private final Provider<CoroutineDispatcher> dispatcherProvider;
    private final Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider;
    private final Provider<FlutterSettingsHelper> flutterSettingsHelperProvider;
    private final Provider<GuestData> guestDataProvider;

    private DclFlutterViewModel_Factory(Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider, Provider<FlutterSettingsHelper> flutterSettingsHelperProvider, Provider<DeepLinkManager> deepLinkManagerProvider, Provider<GuestData> guestDataProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        this.flutterAppMetricsHelperProvider = flutterAppMetricsHelperProvider;
        this.flutterSettingsHelperProvider = flutterSettingsHelperProvider;
        this.deepLinkManagerProvider = deepLinkManagerProvider;
        this.guestDataProvider = guestDataProvider;
        this.dispatcherProvider = dispatcherProvider;
    }

    @Override // javax.inject.Provider
    public DclFlutterViewModel get() {
        return newInstance(this.flutterAppMetricsHelperProvider.get(), this.flutterSettingsHelperProvider.get(), this.deepLinkManagerProvider.get(), this.guestDataProvider.get(), this.dispatcherProvider.get());
    }

    public static DclFlutterViewModel_Factory create(Provider<FlutterAppMetricsHelper> flutterAppMetricsHelperProvider, Provider<FlutterSettingsHelper> flutterSettingsHelperProvider, Provider<DeepLinkManager> deepLinkManagerProvider, Provider<GuestData> guestDataProvider, Provider<CoroutineDispatcher> dispatcherProvider) {
        return new DclFlutterViewModel_Factory(flutterAppMetricsHelperProvider, flutterSettingsHelperProvider, deepLinkManagerProvider, guestDataProvider, dispatcherProvider);
    }

    public static DclFlutterViewModel newInstance(FlutterAppMetricsHelper flutterAppMetricsHelper, FlutterSettingsHelper flutterSettingsHelper, DeepLinkManager deepLinkManager, GuestData guestData, CoroutineDispatcher dispatcher) {
        return new DclFlutterViewModel(flutterAppMetricsHelper, flutterSettingsHelper, deepLinkManager, guestData, dispatcher);
    }
}
