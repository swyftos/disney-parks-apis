package com.go.disney.disneycruise.athome.messaging;

import android.content.Context;
import com.go.disney.disneycruise.athome.um.DclSubscriptionListsListener;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclGuestManager_Factory implements Factory<DclGuestManager> {
    private final Provider<Context> contextProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<DclSubscriptionListsListener> subscriptionListsListenerProvider;

    private DclGuestManager_Factory(Provider<Context> contextProvider, Provider<DclSubscriptionListsListener> subscriptionListsListenerProvider, Provider<FcmTokenData> fcmTokenDataProvider) {
        this.contextProvider = contextProvider;
        this.subscriptionListsListenerProvider = subscriptionListsListenerProvider;
        this.fcmTokenDataProvider = fcmTokenDataProvider;
    }

    @Override // javax.inject.Provider
    public DclGuestManager get() {
        return newInstance(this.contextProvider.get(), this.subscriptionListsListenerProvider.get(), this.fcmTokenDataProvider.get());
    }

    public static DclGuestManager_Factory create(Provider<Context> contextProvider, Provider<DclSubscriptionListsListener> subscriptionListsListenerProvider, Provider<FcmTokenData> fcmTokenDataProvider) {
        return new DclGuestManager_Factory(contextProvider, subscriptionListsListenerProvider, fcmTokenDataProvider);
    }

    public static DclGuestManager newInstance(Context context, DclSubscriptionListsListener subscriptionListsListener, FcmTokenData fcmTokenData) {
        return new DclGuestManager(context, subscriptionListsListener, fcmTokenData);
    }
}
