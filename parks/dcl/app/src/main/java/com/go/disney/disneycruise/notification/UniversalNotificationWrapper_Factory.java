package com.go.disney.disneycruise.notification;

import android.app.Application;
import com.go.disney.disneycruise.braze.BrazeManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class UniversalNotificationWrapper_Factory implements Factory<UniversalNotificationWrapper> {
    private final Provider<AdobeNotificationHelper> adobeNotificationHelperProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<BrazeManager> brazeManagerProvider;

    private UniversalNotificationWrapper_Factory(Provider<Application> provider, Provider<BrazeManager> provider2, Provider<AdobeNotificationHelper> provider3) {
        this.applicationProvider = provider;
        this.brazeManagerProvider = provider2;
        this.adobeNotificationHelperProvider = provider3;
    }

    @Override // javax.inject.Provider
    public UniversalNotificationWrapper get() {
        return newInstance(this.applicationProvider.get(), this.brazeManagerProvider.get(), this.adobeNotificationHelperProvider.get());
    }

    public static UniversalNotificationWrapper_Factory create(Provider<Application> provider, Provider<BrazeManager> provider2, Provider<AdobeNotificationHelper> provider3) {
        return new UniversalNotificationWrapper_Factory(provider, provider2, provider3);
    }

    public static UniversalNotificationWrapper newInstance(Application application, BrazeManager brazeManager, AdobeNotificationHelper adobeNotificationHelper) {
        return new UniversalNotificationWrapper(application, brazeManager, adobeNotificationHelper);
    }
}
