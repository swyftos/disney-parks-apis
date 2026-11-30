package com.disney.wdpro.message_center.service.manager;

import com.disney.wdpro.message_center.service.business.MessageApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MessageCenterManagerImpl_Factory implements Factory {
    private final Provider<MessageApiClient> apiClientProvider;

    public MessageCenterManagerImpl_Factory(Provider<MessageApiClient> provider) {
        this.apiClientProvider = provider;
    }

    public static MessageCenterManagerImpl_Factory create(Provider<MessageApiClient> provider) {
        return new MessageCenterManagerImpl_Factory(provider);
    }

    public static MessageCenterManagerImpl newMessageCenterManagerImpl(MessageApiClient messageApiClient) {
        return new MessageCenterManagerImpl(messageApiClient);
    }

    public static MessageCenterManagerImpl provideInstance(Provider<MessageApiClient> provider) {
        return new MessageCenterManagerImpl(provider.get());
    }

    @Override // javax.inject.Provider
    public MessageCenterManagerImpl get() {
        return provideInstance(this.apiClientProvider);
    }
}
