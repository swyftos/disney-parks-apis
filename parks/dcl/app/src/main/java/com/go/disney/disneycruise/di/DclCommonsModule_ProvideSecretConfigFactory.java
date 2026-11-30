package com.go.disney.disneycruise.di;

import android.content.Context;
import com.disney.wdpro.commons.settings.SecretConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideSecretConfigFactory implements Factory<SecretConfig> {
    public static SecretConfig provideSecretConfig(DclCommonsModule dclCommonsModule, Context context) {
        return (SecretConfig) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideSecretConfig(context));
    }
}
