package com.disney.wdpro.shdr.push_lib.di;

import android.content.Context;
import com.disney.wdpro.commons.push.model.PushEnvironment;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.shdr.push_lib.manager.PushManager;
import com.disney.wdpro.shdr.push_lib.manager.PushManagerImpl;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PushModule {
    @Singleton
    protected PushManager providePushManager(Context context, OAuthApiClient oAuthApiClient, PushEnvironment pushEnvironment) {
        return new PushManagerImpl(context, oAuthApiClient, pushEnvironment);
    }
}
