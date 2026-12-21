package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatModule_ProvideLongFactory implements Factory<Long> {
    private final ChatModule module;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;

    private ChatModule_ProvideLongFactory(ChatModule module, Provider<SmackConfigValues> smackConfigValuesProvider) {
        this.module = module;
        this.smackConfigValuesProvider = smackConfigValuesProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Long m704get() {
        return provideLong(this.module, (SmackConfigValues) this.smackConfigValuesProvider.get());
    }

    public static ChatModule_ProvideLongFactory create(ChatModule module, Provider<SmackConfigValues> smackConfigValuesProvider) {
        return new ChatModule_ProvideLongFactory(module, smackConfigValuesProvider);
    }

    public static Long provideLong(ChatModule instance, SmackConfigValues smackConfigValues) {
        return (Long) Preconditions.checkNotNullFromProvides(instance.provideLong(smackConfigValues));
    }
}
