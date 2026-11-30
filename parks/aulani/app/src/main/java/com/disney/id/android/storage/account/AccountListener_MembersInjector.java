package com.disney.id.android.storage.account;

import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AccountListener_MembersInjector implements MembersInjector<AccountListener> {
    private final Provider<AccountAccess> accountAccessProvider;
    private final Provider<LocalStorage> secureStorageProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<Telemetry> telemetryProvider;

    private AccountListener_MembersInjector(Provider<AccountAccess> accountAccessProvider, Provider<LocalStorage> secureStorageProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider) {
        this.accountAccessProvider = accountAccessProvider;
        this.secureStorageProvider = secureStorageProvider;
        this.telemetryProvider = telemetryProvider;
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<AccountListener> create(Provider<AccountAccess> accountAccessProvider, Provider<LocalStorage> secureStorageProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider) {
        return new AccountListener_MembersInjector(accountAccessProvider, secureStorageProvider, telemetryProvider, stumperProvider);
    }

    public void injectMembers(AccountListener instance) {
        injectAccountAccess(instance, (AccountAccess) this.accountAccessProvider.get());
        injectSecureStorage(instance, (LocalStorage) this.secureStorageProvider.get());
        injectTelemetry(instance, (Telemetry) this.telemetryProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectAccountAccess(AccountListener instance, AccountAccess accountAccess) {
        instance.accountAccess = accountAccess;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(AccountListener instance, LocalStorage secureStorage) {
        instance.secureStorage = secureStorage;
    }

    public static void injectTelemetry(AccountListener instance, Telemetry telemetry) {
        instance.telemetry = telemetry;
    }

    public static void injectStumper(AccountListener instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
