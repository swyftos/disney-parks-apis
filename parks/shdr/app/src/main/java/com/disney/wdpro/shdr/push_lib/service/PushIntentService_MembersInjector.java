package com.disney.wdpro.shdr.push_lib.service;

import com.disney.wdpro.shdr.push_lib.manager.PushManager;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class PushIntentService_MembersInjector implements MembersInjector {
    private final Provider<PushManager> pushManagerProvider;

    public PushIntentService_MembersInjector(Provider<PushManager> provider) {
        this.pushManagerProvider = provider;
    }

    public static MembersInjector create(Provider<PushManager> provider) {
        return new PushIntentService_MembersInjector(provider);
    }

    public static void injectPushManager(PushIntentService pushIntentService, PushManager pushManager) {
        pushIntentService.pushManager = pushManager;
    }

    public void injectMembers(PushIntentService pushIntentService) {
        injectPushManager(pushIntentService, this.pushManagerProvider.get());
    }
}
