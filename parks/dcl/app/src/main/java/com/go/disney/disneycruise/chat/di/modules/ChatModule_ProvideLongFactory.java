package com.go.disney.disneycruise.chat.di.modules;

import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatModule_ProvideLongFactory implements Factory<Long> {
    private final ChatModule module;
    private final Provider<SmackConfigValues> smackConfigValuesProvider;

    private ChatModule_ProvideLongFactory(ChatModule module, Provider<SmackConfigValues> smackConfigValuesProvider) {
        this.module = module;
        this.smackConfigValuesProvider = smackConfigValuesProvider;
    }

    @Override // javax.inject.Provider
    public Long get() {
        return provideLong(this.module, this.smackConfigValuesProvider.get());
    }

    public static ChatModule_ProvideLongFactory create(ChatModule module, Provider<SmackConfigValues> smackConfigValuesProvider) {
        return new ChatModule_ProvideLongFactory(module, smackConfigValuesProvider);
    }

    public static Long provideLong(ChatModule instance, SmackConfigValues smackConfigValues) {
        return (Long) Preconditions.checkNotNullFromProvides(instance.provideLong(smackConfigValues));
    }
}
