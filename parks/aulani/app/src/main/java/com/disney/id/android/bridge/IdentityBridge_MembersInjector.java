package com.disney.id.android.bridge;

import android.content.Context;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.storage.SharedStorage;
import com.disney.id.android.telemetry.Telemetry;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class IdentityBridge_MembersInjector implements MembersInjector<IdentityBridge> {
    private final Provider<Context> contextProvider;
    private final Provider<CoroutineScope> defaultScopeProvider;
    private final Provider<GuestHolder> guestHolderProvider;
    private final Provider<IdentityConfig> identityConfigProvider;
    private final Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final Provider<LocalStorage> secureStorageProvider;
    private final Provider<Session> sessionProvider;
    private final Provider<SharedStorage> sharedStorageProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Telemetry> telemetryProvider;

    private IdentityBridge_MembersInjector(Provider<LocalStorage> secureStorageProvider, Provider<Context> contextProvider, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider, Provider<GuestHolder> guestHolderProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider, Provider<IdentityConfig> identityConfigProvider, Provider<Telemetry> telemetryProvider, Provider<Session> sessionProvider, Provider<SWID> swidProvider, Provider<SharedStorage> sharedStorageProvider) {
        this.secureStorageProvider = secureStorageProvider;
        this.contextProvider = contextProvider;
        this.stumperProvider = stumperProvider;
        this.defaultScopeProvider = defaultScopeProvider;
        this.guestHolderProvider = guestHolderProvider;
        this.registeredDeviceHolderProvider = registeredDeviceHolderProvider;
        this.identityConfigProvider = identityConfigProvider;
        this.telemetryProvider = telemetryProvider;
        this.sessionProvider = sessionProvider;
        this.swidProvider = swidProvider;
        this.sharedStorageProvider = sharedStorageProvider;
    }

    public static MembersInjector<IdentityBridge> create(Provider<LocalStorage> secureStorageProvider, Provider<Context> contextProvider, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider, Provider<GuestHolder> guestHolderProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider, Provider<IdentityConfig> identityConfigProvider, Provider<Telemetry> telemetryProvider, Provider<Session> sessionProvider, Provider<SWID> swidProvider, Provider<SharedStorage> sharedStorageProvider) {
        return new IdentityBridge_MembersInjector(secureStorageProvider, contextProvider, stumperProvider, defaultScopeProvider, guestHolderProvider, registeredDeviceHolderProvider, identityConfigProvider, telemetryProvider, sessionProvider, swidProvider, sharedStorageProvider);
    }

    public void injectMembers(IdentityBridge instance) {
        injectSecureStorage(instance, (LocalStorage) this.secureStorageProvider.get());
        injectContext(instance, (Context) this.contextProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
        injectDefaultScope(instance, (CoroutineScope) this.defaultScopeProvider.get());
        injectGuestHolder(instance, (GuestHolder) this.guestHolderProvider.get());
        injectRegisteredDeviceHolder(instance, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
        injectIdentityConfig(instance, (IdentityConfig) this.identityConfigProvider.get());
        injectTelemetry(instance, (Telemetry) this.telemetryProvider.get());
        injectSession(instance, (Session) this.sessionProvider.get());
        injectSwid(instance, (SWID) this.swidProvider.get());
        injectSharedStorage(instance, (SharedStorage) this.sharedStorageProvider.get());
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(IdentityBridge instance, LocalStorage secureStorage) {
        instance.secureStorage = secureStorage;
    }

    public static void injectContext(IdentityBridge instance, Context context) {
        instance.context = context;
    }

    public static void injectStumper(IdentityBridge instance, Stumper stumper) {
        instance.stumper = stumper;
    }

    public static void injectDefaultScope(IdentityBridge instance, CoroutineScope defaultScope) {
        instance.defaultScope = defaultScope;
    }

    public static void injectGuestHolder(IdentityBridge instance, GuestHolder guestHolder) {
        instance.guestHolder = guestHolder;
    }

    public static void injectRegisteredDeviceHolder(IdentityBridge instance, RegisteredDeviceHolder registeredDeviceHolder) {
        instance.registeredDeviceHolder = registeredDeviceHolder;
    }

    public static void injectIdentityConfig(IdentityBridge instance, IdentityConfig identityConfig) {
        instance.identityConfig = identityConfig;
    }

    public static void injectTelemetry(IdentityBridge instance, Telemetry telemetry) {
        instance.telemetry = telemetry;
    }

    public static void injectSession(IdentityBridge instance, Session session) {
        instance.session = session;
    }

    public static void injectSwid(IdentityBridge instance, SWID swid) {
        instance.swid = swid;
    }

    public static void injectSharedStorage(IdentityBridge instance, SharedStorage sharedStorage) {
        instance.sharedStorage = sharedStorage;
    }
}
