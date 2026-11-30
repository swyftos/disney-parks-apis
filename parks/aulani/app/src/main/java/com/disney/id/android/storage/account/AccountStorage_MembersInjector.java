package com.disney.id.android.storage.account;

import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.telemetry.Telemetry;
import com.google.gson.Gson;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AccountStorage_MembersInjector implements MembersInjector<AccountStorage> {
    private final Provider<AccountAccess> accountAccessProvider;
    private final Provider<Gson> gsonProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<Telemetry> telemetryProvider;

    private AccountStorage_MembersInjector(Provider<AccountAccess> accountAccessProvider, Provider<Gson> gsonProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider) {
        this.accountAccessProvider = accountAccessProvider;
        this.gsonProvider = gsonProvider;
        this.telemetryProvider = telemetryProvider;
        this.stumperProvider = stumperProvider;
    }

    public static MembersInjector<AccountStorage> create(Provider<AccountAccess> accountAccessProvider, Provider<Gson> gsonProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider) {
        return new AccountStorage_MembersInjector(accountAccessProvider, gsonProvider, telemetryProvider, stumperProvider);
    }

    public void injectMembers(AccountStorage instance) {
        injectAccountAccess(instance, (AccountAccess) this.accountAccessProvider.get());
        injectGson(instance, (Gson) this.gsonProvider.get());
        injectTelemetry(instance, (Telemetry) this.telemetryProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
    }

    public static void injectAccountAccess(AccountStorage instance, AccountAccess accountAccess) {
        instance.accountAccess = accountAccess;
    }

    public static void injectGson(AccountStorage instance, Gson gson) {
        instance.gson = gson;
    }

    public static void injectTelemetry(AccountStorage instance, Telemetry telemetry) {
        instance.telemetry = telemetry;
    }

    public static void injectStumper(AccountStorage instance, Stumper stumper) {
        instance.stumper = stumper;
    }
}
