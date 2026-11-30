package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import com.disney.wdpro.commons.settings.SecretConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideSecretConfigFactory implements Factory<SecretConfig> {
    public static SecretConfig provideSecretConfig(DclVideoPlayerModule dclVideoPlayerModule, Context context) {
        return (SecretConfig) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.provideSecretConfig(context));
    }
}
