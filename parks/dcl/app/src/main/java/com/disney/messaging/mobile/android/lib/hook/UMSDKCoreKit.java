package com.disney.messaging.mobile.android.lib.hook;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.disney.messaging.mobile.android.lib.config.BeansContainer;
import com.disney.messaging.mobile.android.lib.config.UmConfiguration;
import com.disney.messaging.mobile.android.lib.location.UMLocationManager;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.manager.UmGuestManager;
import com.disney.messaging.mobile.android.lib.manager.UmManagerProvider;
import com.disney.messaging.mobile.android.lib.model.errors.UmError;
import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfileImpl;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.disney.messaging.mobile.android.lib.util.UmLog;
import com.disney.messaging.mobile.android.lib.webService.session.NoSessionException;
import com.google.android.gms.security.ProviderInstaller;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public class UMSDKCoreKit {
    private static UMSDKCoreKit INSTANCE;
    public UMHostAppProvider provider;

    private UMSDKCoreKit() {
    }

    public static synchronized UMSDKCoreKit sharedInstance() {
        try {
            if (INSTANCE == null) {
                INSTANCE = new UMSDKCoreKit();
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    protected void setUmConfiguration(UmConfiguration umConfiguration) {
        UmConfigurationHolder.setUmConfigurationProvider(umConfiguration);
    }

    public void engage(final UMHostAppProvider uMHostAppProvider) {
        this.provider = uMHostAppProvider;
        setUmConfiguration(uMHostAppProvider.umConfiguration);
        try {
            ProviderInstaller.installIfNeededAsync(uMHostAppProvider.applicationContext, new ProviderInstaller.ProviderInstallListener() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.1
                @Override // com.google.android.gms.security.ProviderInstaller.ProviderInstallListener
                public void onProviderInstalled() {
                    UmLog.status("UM Lib", "New security provider installed.");
                }

                @Override // com.google.android.gms.security.ProviderInstaller.ProviderInstallListener
                public void onProviderInstallFailed(int i, Intent intent) {
                    UmLog.status("UM Lib", "New security provider install failed.");
                }
            });
        } catch (Exception e) {
            UmLog.error("UM Lib", "Unknown issue trying to install a new security provider. %s", e.getLocalizedMessage());
        }
        UmContextHolder.setContext(uMHostAppProvider.applicationContext);
        ((Application) uMHostAppProvider.applicationContext).registerActivityLifecycleCallbacks(new UmActivityLifecycleCallbacks());
        UmNotificationFactory umNotificationFactory = uMHostAppProvider.notificationFactory;
        if (umNotificationFactory != null) {
            UmNotificationFactoryHolder.setFactory(umNotificationFactory);
        }
        UmGuestManager umGuestManager = UmManagerProvider.getUmGuestManager();
        if (uMHostAppProvider.shouldSelectSpecificGuest) {
            umGuestManager.selectGuest(uMHostAppProvider.guestExternalIdToSelect, new Callback<Guest>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.2
                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onSuccess(Guest guest) {
                    Callback<Guest> callback = uMHostAppProvider.guestCallback;
                    if (callback != null) {
                        callback.onSuccess(guest);
                    }
                }

                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onFailure(UmError umError) {
                    Callback<Guest> callback = uMHostAppProvider.guestCallback;
                    if (callback != null) {
                        callback.onFailure(umError);
                    }
                }
            });
        } else if (BeansContainer.getInstance().getSettingsProvider().isAutoGuestEnabled()) {
            String str = !TextUtils.isEmpty(uMHostAppProvider.autoGuestPreferenceKey) ? uMHostAppProvider.autoGuestPreferenceKey : "AUTOGUEST_ACCOUNT_ID_KEY";
            String accountId = getAccountId(uMHostAppProvider.applicationContext, str);
            final boolean z = str == "AUTOGUEST_ACCOUNT_ID_KEY";
            if (!TextUtils.isEmpty(accountId)) {
                umGuestManager.selectGuest(accountId, new AnonymousClass3(uMHostAppProvider, z, umGuestManager));
            } else {
                umGuestManager.registerGuest(new Callback<Guest>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.4
                    @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                    public void onSuccess(Guest guest) {
                        UmManagerProvider.getUmGuestManager().selectGuest(guest.getExternalId(), new Callback<Guest>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.4.1
                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                            public void onSuccess(Guest guest2) {
                                Context context = uMHostAppProvider.applicationContext;
                                String externalId = guest2.getExternalId();
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                UMSDKCoreKit.setAccountId(context, externalId, z ? "AUTOGUEST_ACCOUNT_ID_KEY" : uMHostAppProvider.autoGuestPreferenceKey);
                                Callback<Guest> callback = uMHostAppProvider.guestCallback;
                                if (callback != null) {
                                    callback.onSuccess(guest2);
                                }
                            }

                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                            public void onFailure(UmError umError) {
                                Callback<Guest> callback = uMHostAppProvider.guestCallback;
                                if (callback != null) {
                                    callback.onFailure(umError);
                                }
                            }
                        });
                    }

                    @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                    public void onFailure(UmError umError) {
                        UMHostAppProvider uMHostAppProvider2 = uMHostAppProvider;
                        UMSDKCoreKit.setAccountId(uMHostAppProvider2.applicationContext, "", z ? "AUTOGUEST_ACCOUNT_ID_KEY" : uMHostAppProvider2.autoGuestPreferenceKey);
                        Callback<Guest> callback = uMHostAppProvider.guestCallback;
                        if (callback != null) {
                            callback.onFailure(umError);
                        }
                    }
                });
            }
        }
        if (BeansContainer.getInstance().getSettingsProvider().isLocationServiceEnabled()) {
            UMLocationManager.sharedInstance().configure();
            UMLocationManager.sharedInstance().onScheduledLocationUpdate = new Callback<Location>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.5
                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onSuccess(final Location location) {
                    if (location != null) {
                        try {
                            UmManagerProvider.getUmGuestManager().getGuest(new Callback<Guest>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.5.1
                                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                                public void onSuccess(Guest guest) {
                                    LogInstrumentation.i("UMSDKCoreKit", "onScheduledLocationUpdate -> getGuest.onSuccess, guestId: " + guest.getExternalId());
                                    final DeliveryProfileImpl deliveryProfileImpl = (DeliveryProfileImpl) guest.getCurrentGcmProfile();
                                    if (deliveryProfileImpl != null) {
                                        UmManagerProvider.getUmGuestManager().updateDeliveryProfileLocation(deliveryProfileImpl.getId(), location, new Callback<Void>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.5.1.1
                                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                                            public void onSuccess(Void r2) {
                                                LogInstrumentation.i("UMSDKCoreKit", "onScheduledLocationUpdate -> updateDeliveryProfileLocation.onSuccess for profile: " + deliveryProfileImpl.getId() + ", deviceId: " + deliveryProfileImpl.getDeviceId());
                                            }

                                            @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                                            public void onFailure(UmError umError) {
                                                LogInstrumentation.e("UMSDKCoreKit", "onScheduledLocationUpdate -> updateDeliveryProfileLocation.onFailure. Ex: " + umError.getMessage());
                                            }
                                        });
                                    }
                                }

                                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                                public void onFailure(UmError umError) {
                                    LogInstrumentation.i("UMSDKCoreKit", "onScheduledLocationUpdate -> getGuest.onFailure. Exception: " + umError.getMessage());
                                }
                            });
                        } catch (NoSessionException e2) {
                            LogInstrumentation.e("UMSDKCoreKit", "onScheduledLocationUpdate -> onSuccess -> getGuest -> NoSessionException: " + e2.getMessage());
                        }
                    }
                }

                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onFailure(UmError umError) {
                    LogInstrumentation.e("UMSDKCoreKit", "onScheduledLocationUpdate -> onFailure: " + umError.getMessage());
                }
            };
            UMLocationManager.sharedInstance().startUpdatingLocation();
        }
    }

    /* JADX INFO: renamed from: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit$3, reason: invalid class name */
    class AnonymousClass3 implements Callback<Guest> {
        final /* synthetic */ UmGuestManager val$guestManager;
        final /* synthetic */ boolean val$isDefaultAutoGuestKey;
        final /* synthetic */ UMHostAppProvider val$provider;

        AnonymousClass3(UMHostAppProvider uMHostAppProvider, boolean z, UmGuestManager umGuestManager) {
            this.val$provider = uMHostAppProvider;
            this.val$isDefaultAutoGuestKey = z;
            this.val$guestManager = umGuestManager;
        }

        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
        public void onSuccess(Guest guest) {
            UMSDKCoreKit.setAccountId(this.val$provider.applicationContext, guest.getExternalId(), this.val$isDefaultAutoGuestKey ? "AUTOGUEST_ACCOUNT_ID_KEY" : this.val$provider.autoGuestPreferenceKey);
            Callback<Guest> callback = this.val$provider.guestCallback;
            if (callback != null) {
                callback.onSuccess(guest);
            }
        }

        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
        public void onFailure(UmError umError) {
            this.val$guestManager.registerGuest(new Callback<Guest>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.3.1
                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onSuccess(Guest guest) {
                    UmManagerProvider.getUmGuestManager().selectGuest(guest.getExternalId(), new Callback<Guest>() { // from class: com.disney.messaging.mobile.android.lib.hook.UMSDKCoreKit.3.1.1
                        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                        public void onSuccess(Guest guest2) {
                            Context context = AnonymousClass3.this.val$provider.applicationContext;
                            String externalId = guest2.getExternalId();
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            UMSDKCoreKit.setAccountId(context, externalId, anonymousClass3.val$isDefaultAutoGuestKey ? "AUTOGUEST_ACCOUNT_ID_KEY" : anonymousClass3.val$provider.autoGuestPreferenceKey);
                            Callback<Guest> callback = AnonymousClass3.this.val$provider.guestCallback;
                            if (callback != null) {
                                callback.onSuccess(guest2);
                            }
                        }

                        @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                        public void onFailure(UmError umError2) {
                            Callback<Guest> callback = AnonymousClass3.this.val$provider.guestCallback;
                            if (callback != null) {
                                callback.onFailure(umError2);
                            }
                        }
                    });
                }

                @Override // com.disney.messaging.mobile.android.lib.manager.Callback
                public void onFailure(UmError umError2) {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    UMHostAppProvider uMHostAppProvider = anonymousClass3.val$provider;
                    UMSDKCoreKit.setAccountId(uMHostAppProvider.applicationContext, "", anonymousClass3.val$isDefaultAutoGuestKey ? "AUTOGUEST_ACCOUNT_ID_KEY" : uMHostAppProvider.autoGuestPreferenceKey);
                    Callback<Guest> callback = AnonymousClass3.this.val$provider.guestCallback;
                    if (callback != null) {
                        callback.onFailure(umError2);
                    }
                }
            });
        }
    }

    public static String getAccountId(Context context, String str) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(str, null);
    }

    static void setAccountId(Context context, String str, String str2) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str2, str).apply();
    }
}
