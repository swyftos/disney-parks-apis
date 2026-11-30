package com.disney.id.android.ui;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.storage.account.AccountAccess;
import com.disney.id.android.telemetry.Telemetry;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class IdentityActivity_MembersInjector implements MembersInjector<IdentityActivity> {
    private final Provider<AccountAccess> accountAccessProvider;
    private final Provider<IdentityConfig> identityConfigProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<Telemetry> telemetryProvider;

    private IdentityActivity_MembersInjector(Provider<IdentityConfig> identityConfigProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider, Provider<AccountAccess> accountAccessProvider) {
        this.identityConfigProvider = identityConfigProvider;
        this.telemetryProvider = telemetryProvider;
        this.stumperProvider = stumperProvider;
        this.accountAccessProvider = accountAccessProvider;
    }

    public static MembersInjector<IdentityActivity> create(Provider<IdentityConfig> identityConfigProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider, Provider<AccountAccess> accountAccessProvider) {
        return new IdentityActivity_MembersInjector(identityConfigProvider, telemetryProvider, stumperProvider, accountAccessProvider);
    }

    public void injectMembers(IdentityActivity instance) {
        injectIdentityConfig(instance, (IdentityConfig) this.identityConfigProvider.get());
        injectTelemetry(instance, (Telemetry) this.telemetryProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
        injectAccountAccess(instance, (AccountAccess) this.accountAccessProvider.get());
    }

    public static void injectIdentityConfig(IdentityActivity instance, IdentityConfig identityConfig) {
        instance.identityConfig = identityConfig;
    }

    public static void injectTelemetry(IdentityActivity instance, Telemetry telemetry) {
        instance.telemetry = telemetry;
    }

    public static void injectStumper(IdentityActivity instance, Stumper stumper) {
        instance.stumper = stumper;
    }

    public static void injectAccountAccess(IdentityActivity instance, AccountAccess accountAccess) {
        instance.accountAccess = accountAccess;
    }
}
