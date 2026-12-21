package com.go.disney.disneycruise.athome.messaging;

import android.content.Context;
import com.go.disney.disneycruise.athome.um.DclSubscriptionListsListener;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclGuestManager_Factory implements Factory<DclGuestManager> {
    private final Provider<Context> contextProvider;
    private final Provider<FcmTokenData> fcmTokenDataProvider;
    private final Provider<DclSubscriptionListsListener> subscriptionListsListenerProvider;

    private DclGuestManager_Factory(Provider<Context> contextProvider, Provider<DclSubscriptionListsListener> subscriptionListsListenerProvider, Provider<FcmTokenData> fcmTokenDataProvider) {
        this.contextProvider = contextProvider;
        this.subscriptionListsListenerProvider = subscriptionListsListenerProvider;
        this.fcmTokenDataProvider = fcmTokenDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DclGuestManager m385get() {
        return newInstance((Context) this.contextProvider.get(), (DclSubscriptionListsListener) this.subscriptionListsListenerProvider.get(), (FcmTokenData) this.fcmTokenDataProvider.get());
    }

    public static DclGuestManager_Factory create(Provider<Context> contextProvider, Provider<DclSubscriptionListsListener> subscriptionListsListenerProvider, Provider<FcmTokenData> fcmTokenDataProvider) {
        return new DclGuestManager_Factory(contextProvider, subscriptionListsListenerProvider, fcmTokenDataProvider);
    }

    public static DclGuestManager newInstance(Context context, DclSubscriptionListsListener subscriptionListsListener, FcmTokenData fcmTokenData) {
        return new DclGuestManager(context, subscriptionListsListener, fcmTokenData);
    }
}
