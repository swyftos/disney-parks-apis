package com.go.disney.disneycruise.notification;

import android.app.Application;
import com.go.disney.disneycruise.braze.BrazeManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class UniversalNotificationWrapper_Factory implements Factory<UniversalNotificationWrapper> {
    private final Provider<AdobeNotificationHelper> adobeNotificationHelperProvider;
    private final Provider<Application> applicationProvider;
    private final Provider<BrazeManager> brazeManagerProvider;

    private UniversalNotificationWrapper_Factory(Provider<Application> provider, Provider<BrazeManager> provider2, Provider<AdobeNotificationHelper> provider3) {
        this.applicationProvider = provider;
        this.brazeManagerProvider = provider2;
        this.adobeNotificationHelperProvider = provider3;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UniversalNotificationWrapper m1162get() {
        return newInstance((Application) this.applicationProvider.get(), (BrazeManager) this.brazeManagerProvider.get(), (AdobeNotificationHelper) this.adobeNotificationHelperProvider.get());
    }

    public static UniversalNotificationWrapper_Factory create(Provider<Application> provider, Provider<BrazeManager> provider2, Provider<AdobeNotificationHelper> provider3) {
        return new UniversalNotificationWrapper_Factory(provider, provider2, provider3);
    }

    public static UniversalNotificationWrapper newInstance(Application application, BrazeManager brazeManager, AdobeNotificationHelper adobeNotificationHelper) {
        return new UniversalNotificationWrapper(application, brazeManager, adobeNotificationHelper);
    }
}
