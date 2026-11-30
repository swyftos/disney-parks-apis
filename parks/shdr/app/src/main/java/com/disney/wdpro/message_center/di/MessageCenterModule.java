package com.disney.wdpro.message_center.di;

import com.disney.wdpro.message_center.service.business.MessageApiClient;
import com.disney.wdpro.message_center.service.business.MessageApiClientImpl;
import com.disney.wdpro.message_center.service.manager.MessageCenterManager;
import com.disney.wdpro.message_center.service.manager.MessageCenterManagerImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MessageCenterModule {
    @Singleton
    protected MessageApiClient provideMessageApiClient(ProxyFactory proxyFactory, MessageApiClientImpl messageApiClientImpl) {
        return (MessageApiClient) proxyFactory.createProxy(messageApiClientImpl);
    }

    @Singleton
    protected MessageCenterManager provideMessageCenterManager(ProxyFactory proxyFactory, MessageCenterManagerImpl messageCenterManagerImpl) {
        return (MessageCenterManager) proxyFactory.createProxy(messageCenterManagerImpl);
    }
}
