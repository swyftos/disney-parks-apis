package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.UserMinimumProfile;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class x4 {
    @Singleton
    FriendEnvironment b(com.disney.wdpro.android.mdx.application.settings.e eVar, Context context) {
        return new com.disney.wdpro.android.mdx.application.settings.a(eVar, context);
    }

    @Singleton
    XIdProvider c(final AuthenticationManager authenticationManager) {
        return new XIdProvider() { // from class: com.disney.wdpro.android.mdx.application.di.w4
            public final String getXid() {
                return ((UserMinimumProfile) authenticationManager.getUserData()).getXid();
            }
        };
    }
}
