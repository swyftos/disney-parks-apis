package com.go.disney.disneycruise.util;

import android.app.Application;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AdobeNotificationsManager_Factory implements Factory<AdobeNotificationsManager> {
    private final Provider<Application> applicationProvider;

    private AdobeNotificationsManager_Factory(Provider<Application> provider) {
        this.applicationProvider = provider;
    }

    @Override // javax.inject.Provider
    public AdobeNotificationsManager get() {
        return newInstance(this.applicationProvider.get());
    }

    public static AdobeNotificationsManager_Factory create(Provider<Application> provider) {
        return new AdobeNotificationsManager_Factory(provider);
    }

    public static AdobeNotificationsManager newInstance(Application application) {
        return new AdobeNotificationsManager(application);
    }
}
