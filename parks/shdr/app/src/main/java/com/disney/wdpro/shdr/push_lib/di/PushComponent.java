package com.disney.wdpro.shdr.push_lib.di;

import com.disney.wdpro.shdr.push_lib.manager.PushManager;
import com.disney.wdpro.shdr.push_lib.receiver.DisneyPushReceiver;
import com.disney.wdpro.shdr.push_lib.service.PushIntentService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface PushComponent {
    PushManager getPushManager();

    void inject(DisneyPushReceiver disneyPushReceiver);

    void inject(PushIntentService pushIntentService);
}
