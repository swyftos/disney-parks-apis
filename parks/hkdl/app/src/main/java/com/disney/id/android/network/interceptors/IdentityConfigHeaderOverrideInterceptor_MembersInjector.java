package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class IdentityConfigHeaderOverrideInterceptor_MembersInjector implements bl0.b<IdentityConfigHeaderOverrideInterceptor> {
    private final j<IdentityConfig> identityConfigProvider;
    private final j<Stumper> stumperProvider;

    private IdentityConfigHeaderOverrideInterceptor_MembersInjector(j<IdentityConfig> jVar, j<Stumper> jVar2) {
        this.identityConfigProvider = jVar;
        this.stumperProvider = jVar2;
    }

    public static bl0.b<IdentityConfigHeaderOverrideInterceptor> create(j<IdentityConfig> jVar, j<Stumper> jVar2) {
        return new IdentityConfigHeaderOverrideInterceptor_MembersInjector(jVar, jVar2);
    }

    public static void injectIdentityConfig(IdentityConfigHeaderOverrideInterceptor identityConfigHeaderOverrideInterceptor, IdentityConfig identityConfig) {
        identityConfigHeaderOverrideInterceptor.identityConfig = identityConfig;
    }

    public static void injectStumper(IdentityConfigHeaderOverrideInterceptor identityConfigHeaderOverrideInterceptor, Stumper stumper) {
        identityConfigHeaderOverrideInterceptor.stumper = stumper;
    }

    public void injectMembers(IdentityConfigHeaderOverrideInterceptor identityConfigHeaderOverrideInterceptor) {
        injectIdentityConfig(identityConfigHeaderOverrideInterceptor, (IdentityConfig) this.identityConfigProvider.get());
        injectStumper(identityConfigHeaderOverrideInterceptor, (Stumper) this.stumperProvider.get());
    }
}
